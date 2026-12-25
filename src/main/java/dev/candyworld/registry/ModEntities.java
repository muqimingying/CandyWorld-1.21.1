package dev.candyworld.registry;

import dev.candyworld.CandyWorld;
import dev.candyworld.entity.CandySheepEntity;
import dev.candyworld.entity.EasterChickenEntity;
import dev.candyworld.entity.GummyBearEntity;
import dev.candyworld.entity.GummyMouseEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModEntities {
	public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(Registries.ENTITY_TYPE, CandyWorld.MODID);

	public static final DeferredHolder<EntityType<?>, EntityType<CandySheepEntity>> COTTON_CANDY_SHEEP = register("cotton_candy_sheep",
			EntityType.Builder.of(CandySheepEntity::new, MobCategory.CREATURE).sized(0.9F, 1.3F).clientTrackingRange(10));
	public static final DeferredHolder<EntityType<?>, EntityType<EasterChickenEntity>> EASTER_CHICKEN = register("easter_chicken",
			EntityType.Builder.of(EasterChickenEntity::new, MobCategory.CREATURE).sized(0.4F, 0.7F).clientTrackingRange(10));
	public static final DeferredHolder<EntityType<?>, EntityType<GummyMouseEntity>> GUMMY_MOUSE = register("gummy_mouse",
			EntityType.Builder.of(GummyMouseEntity::new, MobCategory.CREATURE).sized(0.5F, 0.4F).clientTrackingRange(10));
	public static final DeferredHolder<EntityType<?>, EntityType<GummyBearEntity>> GUMMY_BEAR = register("gummy_bear",
			EntityType.Builder.<GummyBearEntity>of(GummyBearEntity::new, MobCategory.CREATURE).sized(1.4F, 1.4F).clientTrackingRange(10));

	private static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> register(String name, EntityType.Builder<T> builder) {
		return ENTITIES.register(name, () -> builder.build(name));
	}

	public static void registerSpawnPlacements(RegisterSpawnPlacementsEvent event) {
		event.register(COTTON_CANDY_SHEEP.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
				CandySheepEntity::canSheepSpawn, RegisterSpawnPlacementsEvent.Operation.REPLACE);
		event.register(EASTER_CHICKEN.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
				EasterChickenEntity::canChickenSpawn, RegisterSpawnPlacementsEvent.Operation.REPLACE);
		event.register(GUMMY_MOUSE.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
				GummyMouseEntity::canGummySpawn, RegisterSpawnPlacementsEvent.Operation.REPLACE);
		event.register(GUMMY_BEAR.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
				GummyBearEntity::canGummySpawn, RegisterSpawnPlacementsEvent.Operation.REPLACE);
	}

	public static void registerAttributes(EntityAttributeCreationEvent event) {
		event.put(COTTON_CANDY_SHEEP.get(), CandySheepEntity.createAttributes().build());
		event.put(EASTER_CHICKEN.get(), EasterChickenEntity.createAttributes().build());
		event.put(GUMMY_MOUSE.get(), GummyMouseEntity.createAttributes().build());
		event.put(GUMMY_BEAR.get(), GummyBearEntity.createAttributes().build());
	}
}
