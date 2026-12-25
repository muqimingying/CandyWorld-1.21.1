package dev.candyworld.entity;

import dev.candyworld.enums.EnumGummy;
import dev.candyworld.registry.ModBlocks;
import dev.candyworld.registry.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.Ocelot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootTable;

import javax.annotation.Nullable;

public class GummyMouseEntity extends Animal {
	private static final EntityDataAccessor<Byte> COLOR = SynchedEntityData.defineId(GummyMouseEntity.class, EntityDataSerializers.BYTE);

	public GummyMouseEntity(EntityType<? extends GummyMouseEntity> type, Level level) {
		super(type, level);
	}

	@Override
	protected ResourceKey<LootTable> getDefaultLootTable() {
		return switch (getColor()) {
			case ORANGE -> ModLootTables.ENTITY_MOUSE_ORANGE;
			case YELLOW -> ModLootTables.ENTITY_MOUSE_YELLOW;
			case WHITE -> ModLootTables.ENTITY_MOUSE_WHITE;
			case GREEN -> ModLootTables.ENTITY_MOUSE_GREEN;
			default -> ModLootTables.ENTITY_MOUSE_RED;
		};
	}

	@Override
	protected void defineSynchedData(SynchedEntityData.Builder builder) {
		super.defineSynchedData(builder);
		builder.define(COLOR, (byte) 0);
	}

	@Override
	public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason, SpawnGroupData spawnData) {
		spawnData = super.finalizeSpawn(level, difficulty, reason, spawnData);
		BlockState state = level.getBlockState(this.blockPosition().below());
		if (state.is(ModBlocks.RED_GUMMY_BLOCK.get())) {
			this.setColor(EnumGummy.RED);
		} else if (state.is(ModBlocks.ORANGE_GUMMY_BLOCK.get())) {
			this.setColor(EnumGummy.ORANGE);
		} else if (state.is(ModBlocks.YELLOW_GUMMY_BLOCK.get())) {
			this.setColor(EnumGummy.YELLOW);
		} else if (state.is(ModBlocks.WHITE_GUMMY_BLOCK.get())) {
			this.setColor(EnumGummy.WHITE);
		} else if (state.is(ModBlocks.GREEN_GUMMY_BLOCK.get())) {
			this.setColor(EnumGummy.GREEN);
		} else {
			this.setColor(EnumGummy.random(this.random));
		}
		return spawnData;
	}

	public EnumGummy getColor() {
		return EnumGummy.byMetadata(this.entityData.get(COLOR));
	}

	public void setColor(EnumGummy color) {
		this.entityData.set(COLOR, (byte) color.getMetadata());
	}

	@Override
	@Nullable
	public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob mate) {
		return null;
	}

	@Override
	public boolean isFood(ItemStack stack) {
		return false;
	}

	@Override
	protected void registerGoals() {
		this.goalSelector.addGoal(0, new FloatGoal(this));
		this.goalSelector.addGoal(1, new PanicGoal(this, 1.2D));
		this.goalSelector.addGoal(2, new AvoidEntityGoal<>(this, Ocelot.class, 8.0F, 1.33D, 1.33D));
		this.goalSelector.addGoal(3, new AvoidEntityGoal<>(this, Player.class, 1.2F, 1.33D, 1.33D));
		this.goalSelector.addGoal(4, new WaterAvoidingRandomStrollGoal(this, 1.0D));
		this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.6D));
		this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 6.0F));
		this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
	}

	@Nullable
	@Override
	protected SoundEvent getAmbientSound() {
		return null;
	}

	@Override
	protected SoundEvent getHurtSound(DamageSource source) {
		return SoundEvents.RABBIT_HURT;
	}

	@Override
	protected SoundEvent getDeathSound() {
		return SoundEvents.RABBIT_DEATH;
	}

	public static AttributeSupplier.Builder createAttributes() {
		return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 2.0D).add(Attributes.MOVEMENT_SPEED, 0.3D);
	}

	@Override
	protected Entity.MovementEmission getMovementEmission() {
		return Entity.MovementEmission.NONE;
	}

	@Override
	public void addAdditionalSaveData(CompoundTag compound) {
		super.addAdditionalSaveData(compound);
		compound.putByte("Color", (byte) this.getColor().getMetadata());
	}

	@Override
	public void readAdditionalSaveData(CompoundTag compound) {
		super.readAdditionalSaveData(compound);
		this.setColor(EnumGummy.byMetadata(compound.getByte("Color")));
	}

	public static boolean canGummySpawn(EntityType<GummyMouseEntity> type, ServerLevelAccessor level, MobSpawnType reason, BlockPos pos, RandomSource random) {
		return level.getBlockState(pos.below()).is(ModTags.GUMMY) && level.getRawBrightness(pos, 0) > 8;
	}
}
