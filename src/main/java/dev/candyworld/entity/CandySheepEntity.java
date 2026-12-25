package dev.candyworld.entity;

import dev.candyworld.registry.ModBlocks;
import dev.candyworld.registry.ModEntities;
import dev.candyworld.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.Tags;
import dev.candyworld.entity.ai.EatCandyGrassGoal;

public class CandySheepEntity extends Animal {
	private static final EntityDataAccessor<Boolean> SHEARED = SynchedEntityData.defineId(CandySheepEntity.class, EntityDataSerializers.BOOLEAN);
	private int sheepTimer;
	private EatCandyGrassGoal eatGrassGoal;

	public CandySheepEntity(EntityType<? extends CandySheepEntity> type, Level level) {
		super(type, level);
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder builder) {
		super.defineSynchedData(builder);
		builder.define(SHEARED, Boolean.FALSE);
	}

	@Override
	protected void registerGoals() {
		this.eatGrassGoal = new EatCandyGrassGoal(this);
		this.goalSelector.addGoal(0, new FloatGoal(this));
		this.goalSelector.addGoal(1, new PanicGoal(this, 1.25D));
		this.goalSelector.addGoal(2, new BreedGoal(this, 1.0D));
		this.goalSelector.addGoal(3, new TemptGoal(this, 1.1D, stack -> stack.is(Items.SUGAR), false));
		this.goalSelector.addGoal(4, new FollowParentGoal(this, 1.1D));
		this.goalSelector.addGoal(5, this.eatGrassGoal);
		this.goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 1.0D));
		this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 6.0F));
		this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
	}

	@Override
	protected void customServerAiStep() {
		this.sheepTimer = this.eatGrassGoal.getEatingGrassTimer();
		super.customServerAiStep();
	}

	@Override
	public void aiStep() {
		if (this.level().isClientSide) {
			this.sheepTimer = Math.max(0, this.sheepTimer - 1);
		}
		super.aiStep();
	}

	public static AttributeSupplier.Builder createAttributes() {
		return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 8.0D).add(Attributes.MOVEMENT_SPEED, 0.23D);
	}

	@Override
	public void handleEntityEvent(byte id) {
		if (id == 10) {
			this.sheepTimer = 40;
		} else {
			super.handleEntityEvent(id);
		}
	}

	@Override
	public InteractionResult mobInteract(Player player, InteractionHand hand) {
		ItemStack itemstack = player.getItemInHand(hand);
		if (itemstack.is(Tags.Items.RODS_WOODEN) && !this.getSheared() && !this.isBaby()) {
			// hold a stick, right click a sheep: stick turns into cotton candy
			this.setSheared(true);
			if (itemstack.getCount() == 1) {
				player.setItemInHand(hand, new ItemStack(ModItems.COTTON_CANDY.get()));
			} else {
				itemstack.shrink(1);
				if (!player.getInventory().add(new ItemStack(ModItems.COTTON_CANDY.get(), 1))) {
					player.drop(new ItemStack(ModItems.COTTON_CANDY.get()), false);
				}
			}
			return InteractionResult.SUCCESS;
		}
		return super.mobInteract(player, hand);
	}

	@Override
	public boolean isFood(ItemStack stack) {
		return stack.is(Items.SUGAR);
	}

	@Override
	public int getMaxSpawnClusterSize() {
		return 5;
	}

	public float getHeadRotationPointY(float partialTick) {
		if (this.sheepTimer <= 0) {
			return 0.0F;
		} else if (this.sheepTimer >= 4 && this.sheepTimer <= 36) {
			return 1.0F;
		} else {
			return this.sheepTimer < 4 ? ((float) this.sheepTimer - partialTick) / 4.0F : -((float) (this.sheepTimer - 40) - partialTick) / 4.0F;
		}
	}

	public float getHeadRotationAngleX(float partialTick) {
		if (this.sheepTimer > 4 && this.sheepTimer <= 36) {
			float f = ((float) (this.sheepTimer - 4) - partialTick) / 32.0F;
			return ((float) Math.PI / 5F) + 0.21991149F * Mth.sin(f * 28.7F);
		} else {
			return this.sheepTimer > 0 ? ((float) Math.PI / 5F) : this.getXRot() * ((float) Math.PI / 180F);
		}
	}

	@Override
	public void addAdditionalSaveData(CompoundTag compound) {
		super.addAdditionalSaveData(compound);
		compound.putBoolean("Sheared", this.getSheared());
	}

	@Override
	public void readAdditionalSaveData(CompoundTag compound) {
		super.readAdditionalSaveData(compound);
		this.setSheared(compound.getBoolean("Sheared"));
	}

	@Override
	protected SoundEvent getAmbientSound() {
		return SoundEvents.SHEEP_AMBIENT;
	}

	@Override
	protected SoundEvent getHurtSound(DamageSource damageSource) {
		return SoundEvents.SHEEP_HURT;
	}

	@Override
	protected SoundEvent getDeathSound() {
		return SoundEvents.SHEEP_DEATH;
	}

	@Override
	protected void playStepSound(BlockPos pos, BlockState state) {
		this.playSound(SoundEvents.SHEEP_STEP, 0.15F, 1.0F);
	}

	public boolean getSheared() {
		return this.entityData.get(SHEARED);
	}

	public void setSheared(boolean sheared) {
		this.entityData.set(SHEARED, sheared);
	}

	@Override
	public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob mate) {
		return new CandySheepEntity(ModEntities.COTTON_CANDY_SHEEP.get(), level);
	}

	/**
	 * Called by {@link dev.candyworld.entity.ai.EatCandyGrassGoal} after eating.
	 */
	/** Eye height at 95 % of the body height (upstream behaviour), for adults and babies alike. */
	@Override
	protected EntityDimensions getDefaultDimensions(Pose pose) {
		EntityDimensions dims = super.getDefaultDimensions(pose);
		return dims.withEyeHeight(dims.height() * 0.95F);
	}

	public void ate() {
		this.setSheared(false);
		if (this.isBaby()) {
			this.ageUp(60);
		}
	}

	@Override
	public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason, SpawnGroupData spawnData) {
		spawnData = super.finalizeSpawn(level, difficulty, reason, spawnData);
		this.setSheared(false);
		return spawnData;
	}


	public static boolean canSheepSpawn(EntityType<CandySheepEntity> type, ServerLevelAccessor level, MobSpawnType reason, BlockPos pos, RandomSource random) {
		return level.getBlockState(pos.below()).is(ModBlocks.CANDY_GRASS_BLOCK.get()) && level.getRawBrightness(pos, 0) > 8;
	}
}
