package dev.candyworld.registry;

import com.mojang.serialization.MapCodec;
import dev.candyworld.CandyWorld;
import dev.candyworld.world.CandyBiomeSource;
import dev.candyworld.world.carver.CandyCanyonCarver;
import dev.candyworld.world.carver.CandyCavesCarver;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModWorld {
	public static final DeferredRegister<Feature<?>> FEATURES = DeferredRegister.create(Registries.FEATURE, CandyWorld.MODID);
	public static final DeferredRegister<WorldCarver<?>> CARVERS = DeferredRegister.create(Registries.CARVER, CandyWorld.MODID);
	public static final DeferredRegister<MapCodec<? extends BiomeSource>> BIOME_SOURCES = DeferredRegister.create(BuiltInRegistries.BIOME_SOURCE, CandyWorld.MODID);

	public static final DeferredHolder<WorldCarver<?>, WorldCarver<?>> CANDY_CAVES = CARVERS.register("candy_caves", CandyCavesCarver::new);
	public static final DeferredHolder<WorldCarver<?>, WorldCarver<?>> CANDY_CANYON = CARVERS.register("candy_canyon", CandyCanyonCarver::new);
	public static final DeferredHolder<MapCodec<? extends BiomeSource>, MapCodec<CandyBiomeSource>> CANDY_BIOME_SOURCE =
			BIOME_SOURCES.register("biome_provider", () -> CandyBiomeSource.CODEC);

	public static final ResourceKey<ConfiguredFeature<?, ?>> CHOCOLATE_TREE = configured("chocolate_tree");
	public static final ResourceKey<ConfiguredFeature<?, ?>> COTTON_CANDY_TREE = configured("cotton_candy_tree");

	private static ResourceKey<ConfiguredFeature<?, ?>> configured(String path) {
		return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(CandyWorld.MODID, path));
	}
}
