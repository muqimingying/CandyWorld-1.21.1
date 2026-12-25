package dev.candyworld.registry;

import dev.candyworld.CandyWorld;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.biome.Biome;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Biomes are registered through data generation in phase 3 (JSON under data/candyworld/worldgen/biome).
 */
public final class ModBiomes {
	public static final DeferredRegister<Biome> BIOMES = DeferredRegister.create(Registries.BIOME, CandyWorld.MODID);
}
