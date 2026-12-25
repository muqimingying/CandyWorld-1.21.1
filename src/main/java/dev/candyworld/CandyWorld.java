package dev.candyworld;

import dev.candyworld.block.fluid.ModFluids;
import dev.candyworld.config.CandyConfig;
import dev.candyworld.registry.ModBiomes;
import dev.candyworld.registry.ModBlocks;
import dev.candyworld.registry.ModEntities;
import dev.candyworld.registry.ModGroups;
import dev.candyworld.registry.ModItems;
import dev.candyworld.registry.ModWorld;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(CandyWorld.MODID)
public class CandyWorld {
    public static final String MODID = "candyworld";
    public static final Logger LOGGER = LoggerFactory.getLogger("CandyWorld");

    public CandyWorld(IEventBus modBus) {
        ModLoadingContext.get().getActiveContainer().registerConfig(ModConfig.Type.COMMON, CandyConfig.commonSpec);
        modBus.register(CandyConfig.class);

        ModFluids.FLUID_TYPES.register(modBus);
        ModFluids.FLUIDS.register(modBus);
        ModItems.ITEMS.register(modBus);
        ModBlocks.BLOCKS.register(modBus);
        ModEntities.ENTITIES.register(modBus);
        ModBiomes.BIOMES.register(modBus);
        ModGroups.TABS.register(modBus);
        ModWorld.FEATURES.register(modBus);
        ModWorld.CARVERS.register(modBus);
        ModWorld.BIOME_SOURCES.register(modBus);
	ModWorld.FOLIAGE_PLACER_TYPES.register(modBus);
	ModWorld.TRUNK_PLACER_TYPES.register(modBus);

        modBus.addListener(ModEntities::registerSpawnPlacements);
        modBus.addListener(ModEntities::registerAttributes);

        LOGGER.info("Candy World (unofficial 1.21.1 port) loading");
    }
}
