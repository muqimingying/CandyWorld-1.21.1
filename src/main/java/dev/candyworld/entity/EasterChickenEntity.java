package dev.candyworld.entity;

import dev.candyworld.enums.EnumChocolate;
import dev.candyworld.registry.ModBlocks;
import dev.candyworld.registry.ModEntities;
import dev.candyworld.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.PathType;
import net.minecraft.world.phys.Vec3;
import dev.candyworld.entity.ai.EasterChickenPanicGoal;

public class EasterChickenEntity extends Animal {
	public float wingRotation;
	public float destPos;
	public float oFlapSpeed;
	public float oFlap;
	/**
	 * This chicken will explode when eggComboAmount reaches 0
	 */
	public boolean explodeWhenDone;
	private float wingRotDelta = 1.0F;
	/**
	 * The time until the next egg is spawned
	 */
	public int timeUntilNextEgg = this.random.nextInt(6000) + 6000;
	/**
	 * Type for the next egg
	 */
	private int nextEggType;
	/**
	 * Amount of eggs still to be laid in quick succession
	 */
	private int eggComboAmount;

	public EasterChickenEntity(EntityType<? extends EasterChickenEntity> type, Level level) {
		super(type, level);
		this.setPathfindingMalus(PathType.WATER, 0.0F);
		this.explodeWhenDone = false;
		this.nextEggType = -1;
	}

	@Override
	protected void spawnSprintParticle() {
		this.level().addParticle(ParticleTypes.SMOKE, this.getX(), this.getY() + 0.5D, this.getZ(), 0.0D, 0.0D, 0.0D);
	}

	/** Eye height at 85 % (baby) / 92 % (adult) of the body height, matching upstream. */
	@Override
	protected EntityDimensions getDefaultDimensions(Pose pose) {
		EntityDimensions dims = super.getDefaultDimensions(pose);
		return dims.withEyeHeight(dims.height() * (this.isBaby() ? 0.85F : 0.92F));
	}

	protected void registerGoals() {
		this.goalSelector.addGoal(0, new FloatGoal(this));
		this.goalSelector.addGoal(1, new EasterChickenPanicGoal(this, 1.3D));
		this.goalSelector.addGoal(2, new BreedGoal(this, 1.0D));
		this.goalSelector.addGoal(3, new TemptGoal(this, 1.0D, stack -> stack.is(ModItems.WAFER_STICK.get()) || stack.is(ModItems.MILK_CHOCOLATE_BAR.get())
				|| stack.is(ModItems.WHITE_CHOCOLATE_BAR.get()) || stack.is(ModItems.DARK_CHOCOLATE_BAR.get()), false));
		this.goalSelector.addGoal(4, new FollowParentGoal(this, 1.1D));
		this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 1.0D));
		this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 6.0F));
		this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
	}


	public static AttributeSupplier.Builder createAttributes() {
		return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 4.0D).add(Attributes.MOVEMENT_SPEED, 0.25D);
	}

	private void happyParticles() {
		this.level().addParticle(ParticleTypes.HAPPY_VILLAGER,
				this.getX() + (double) (this.random.nextFloat() * this.getBbWidth() * 2.0F) - (double) this.getBbWidth(),
				this.getY() + 0.5D + (double) (this.random.nextFloat() * this.getBbHeight()),
				this.getZ() + (double) (this.random.nextFloat() * this.getBbWidth() * 2.0F) - (double) this.getBbWidth(), 0.0D, 0.0D, 0.0D);
	}

	@Override
	public InteractionResult mobInteract(Player player, InteractionHand hand) {
		ItemStack itemStack = player.getItemInHand(hand);
		if (!this.isBaby() && this.nextEggType == -1 && !this.explodeWhenDone) {
			if (itemStack.is(Items.FIRE_CHARGE)) {
				this.firePanic();
				player.swing(hand);
				itemStack.shrink(1);
				return InteractionResult.SUCCESS;
			}
			int eggType = -1;
			if (itemStack.is(ModItems.MILK_CHOCOLATE_BAR.get())) {
				eggType = 0;
			} else if (itemStack.is(ModItems.WHITE_CHOCOLATE_BAR.get())) {
				eggType = 1;
			} else if (itemStack.is(ModItems.DARK_CHOCOLATE_BAR.get())) {
				eggType = 2;
			}
			if (eggType >= 0) {
				if (!this.level().isClientSide) {
					this.timeUntilNextEgg = 30 + this.random.nextInt(30);
					itemStack.shrink(1);
					this.nextEggType = eggType;
				}
				this.happyParticles();
				return InteractionResult.SUCCESS;
			}
		}
		return super.mobInteract(player, hand);
	}

	@Override
	public void spawnAnim() {
		super.spawnAnim();
		if (this.level().isClientSide) {
			this.level().addParticle(ParticleTypes.EXPLOSION, this.getX(), this.getY() + 0.5D, this.getZ(), 0.0D, 0.0D, 0.0D);
		} else {
			this.level().broadcastEntityEvent(this, (byte) 20);
		}
	}

	private void firePanic() {
		if (!this.level().isClientSide) {
			this.timeUntilNextEgg = 20 + this.random.nextInt(50);
			this.hurt(this.damageSources().generic(), 0.0F);
			this.explodeWhenDone = true;
			this.setSprinting(true);
			this.eggComboAmount = 25 + this.random.nextInt(20);
			this.playSound(SoundEvents.TNT_PRIMED, 1.0F, 1.0F);
		}
	}

	private void scatter(ItemEntity entityitem) {
		if (entityitem != null) {
			entityitem.setDeltaMovement(this.random.nextFloat() * 0.4F, (this.random.nextFloat() - this.random.nextFloat()) * 0.3F + 0.1D, (this.random.nextFloat() - this.random.nextFloat()) * 0.3F);
		}
	}

	private void explode() {
		this.spawnAnim();
		this.playSound(SoundEvents.GENERIC_EXPLODE.value(), 1.0F, 1.0F);
		for (int i = 0; i <= this.random.nextInt(5) + 3; i++) {
			this.scatter(this.spawnAtLocation(new ItemStack(Items.FEATHER), 0));
		}
		for (int i = 0; i <= this.random.nextInt(3) + 3; i++) {
			this.scatter(this.spawnAtLocation(new ItemStack(switch (this.random.nextInt(3)) {
					case 1 -> ModItems.WHITE_CHOCOLATE_EGG.get();
					case 2 -> ModItems.DARK_CHOCOLATE_EGG.get();
					default -> ModItems.MILK_CHOCOLATE_EGG.get();
			}), 0));
		}
		this.discard();
	}

	private void dropEgg(int meta) {
		ItemStack stack = switch (meta) {
			case 1 -> new ItemStack(ModItems.WHITE_CHOCOLATE_EGG.get());
			case 2 -> new ItemStack(ModItems.DARK_CHOCOLATE_EGG.get());
			default -> new ItemStack(ModItems.MILK_CHOCOLATE_EGG.get());
		};
		Vec3 motion = this.getDeltaMovement();
		ItemEntity entityitem = new ItemEntity(this.level(), this.getX() - motion.x * 5, this.getY(), this.getZ() - motion.z * 5, stack);
		entityitem.setDefaultPickUpDelay();
		this.level().addFreshEntity(entityitem);
	}

	@Override
	public void aiStep() {
		super.aiStep();
		this.oFlap = this.wingRotation;
		this.oFlapSpeed = this.destPos;
		this.destPos = (float) ((double) this.destPos + (double) (this.onGround() ? -1 : 4) * 0.3D);
		this.destPos = Mth.clamp(this.destPos, 0.0F, 1.0F);

		if (!this.onGround() && this.wingRotDelta < 1.0F) {
			this.wingRotDelta = 1.0F;
		}
		this.wingRotDelta = (float) ((double) this.wingRotDelta * 0.9D);

		Vec3 motion = this.getDeltaMovement();
		if (!this.onGround() && motion.y < 0.0D) {
			this.setDeltaMovement(motion.multiply(1.0D, 0.6D, 1.0D));
		}
		this.wingRotation += this.wingRotDelta * 2.0F;

		// lay an egg
		if (!this.level().isClientSide && !this.isBaby() && --this.timeUntilNextEgg <= 0) {
			boolean fedChocolate = false;
			this.playSound(SoundEvents.CHICKEN_EGG, 1.0F, (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);

			int meta = this.random.nextInt(EnumChocolate.META_LOOKUP.length);
			if (this.nextEggType != -1) {
				meta = this.nextEggType;
				fedChocolate = true;
				this.nextEggType = -1;
			}
			this.dropEgg(meta);

			// small chance to start an egg combo, never right after a chocolate-fed egg
			if (this.eggComboAmount <= 0 && this.random.nextInt(100) == 0 && !fedChocolate) {
				this.eggComboAmount = this.random.nextInt(30) + 30;
				this.hurt(this.damageSources().generic(), 0.0F);
			}

			if (this.eggComboAmount-- > 0) {
				this.timeUntilNextEgg = 1;
			} else {
				this.timeUntilNextEgg = this.random.nextInt(6000) + 10000;
			}

			if (this.eggComboAmount == 0 && this.explodeWhenDone) {
				this.explode();
			}
		}
	}

	@Override
	public boolean causeFallDamage(float fallDistance, float multiplier, DamageSource source) {
		return false;
	}

	@Override
	protected SoundEvent getAmbientSound() {
		return SoundEvents.CHICKEN_AMBIENT;
	}

	@Override
	protected SoundEvent getHurtSound(DamageSource damageSource) {
		return SoundEvents.CHICKEN_HURT;
	}

	@Override
	protected SoundEvent getDeathSound() {
		return SoundEvents.CHICKEN_DEATH;
	}

	@Override
	protected void playStepSound(BlockPos pos, BlockState state) {
		this.playSound(SoundEvents.CHICKEN_STEP, 0.15F, 1.0F);
	}

	@Override
	public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob mate) {
		return new EasterChickenEntity(ModEntities.EASTER_CHICKEN.get(), level);
	}

	@Override
	public boolean isFood(ItemStack stack) {
		return stack.is(ModItems.WAFER_STICK.get());
	}

	@Override
	public void readAdditionalSaveData(CompoundTag compound) {
		super.readAdditionalSaveData(compound);
		if (compound.contains("EggLayTime")) {
			this.timeUntilNextEgg = compound.getInt("EggLayTime");
		}
	}

	@Override
	public void addAdditionalSaveData(CompoundTag compound) {
		super.addAdditionalSaveData(compound);
		compound.putInt("EggLayTime", this.timeUntilNextEgg);
	}

	public static boolean canChickenSpawn(EntityType<EasterChickenEntity> chicken, ServerLevelAccessor level, MobSpawnType reason, BlockPos pos, RandomSource random) {
		return level.getBlockState(pos.below()).is(ModBlocks.CANDY_GRASS_BLOCK.get()) && level.getRawBrightness(pos, 0) > 8;
	}
}
