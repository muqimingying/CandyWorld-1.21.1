package dev.candyworld.entity;

import dev.candyworld.enums.EnumGummy;
import dev.candyworld.registry.ModEntities;
import dev.candyworld.registry.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.PolarBear;
import net.minecraft.world.level.Level;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.storage.loot.LootTable;

public class GummyBearEntity extends PolarBear {
	private static final EntityDataAccessor<Byte> COLOR = SynchedEntityData.defineId(GummyBearEntity.class, EntityDataSerializers.BYTE);

	public GummyBearEntity(EntityType<? extends GummyBearEntity> type, Level level) {
		super(type, level);
	}

	public GummyBearEntity(Level level) {
		this(level, EnumGummy.values()[level.random.nextInt(EnumGummy.values().length)]);
	}

	public GummyBearEntity(Level level, EnumGummy color) {
		this(ModEntities.GUMMY_BEAR.get(), level);
		this.setColor(color);
	}

	public EnumGummy getColor() {
		return EnumGummy.byMetadata(this.entityData.get(COLOR));
	}

	public void setColor(EnumGummy color) {
		this.entityData.set(COLOR, (byte) color.getMetadata());
	}

	public static AttributeSupplier.Builder createAttributes() {
		return PolarBear.createAttributes();
	}

	@Override
	protected ResourceKey<LootTable> getDefaultLootTable() {
		return switch (getColor()) {
			case ORANGE -> ModLootTables.ENTITY_BEAR_ORANGE;
			case YELLOW -> ModLootTables.ENTITY_BEAR_YELLOW;
			case WHITE -> ModLootTables.ENTITY_BEAR_WHITE;
			case GREEN -> ModLootTables.ENTITY_BEAR_GREEN;
			default -> ModLootTables.ENTITY_BEAR_RED;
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
		if (spawnData instanceof GroupData groupData) {
			if (groupData.madeParent) {
				if (!groupData.madeSecondParent && this.random.nextInt(3) == 0) {
					groupData.madeSecondParent = true;
				} else {
					this.setAge(-24000);
				}
			}
			if (groupData.color != null) {
				this.setColor(groupData.color);
			} else {
				this.setColor(EnumGummy.random(this.random));
			}
		} else {
			GroupData groupData = new GroupData();
			groupData.madeParent = true;
			groupData.color = EnumGummy.random(this.random);
			this.setColor(groupData.color);
			spawnData = groupData;
		}
		return spawnData;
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

	@Override
	public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob mate) {
		if (mate instanceof GummyBearEntity bear) {
			return new GummyBearEntity(level, bear.getColor());
		}
		return new GummyBearEntity(level);
	}

	static class GroupData extends AgeableMob.AgeableMobGroupData {
		GroupData() { super(false); }


		public boolean madeParent;
		public boolean madeSecondParent;
		public EnumGummy color;
	}

	public static boolean canGummySpawn(EntityType<GummyBearEntity> type, ServerLevelAccessor level, MobSpawnType reason, BlockPos pos, RandomSource random) {
		return level.getBlockState(pos.below()).is(ModTags.GUMMY) && level.getRawBrightness(pos, 0) > 8;
	}
}
