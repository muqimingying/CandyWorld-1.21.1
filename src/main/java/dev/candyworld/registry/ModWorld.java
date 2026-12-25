package dev.candyworld.registry;

import com.mojang.serialization.MapCodec;
import dev.candyworld.CandyWorld;
import dev.candyworld.world.CandyBiomeSource;
import dev.candyworld.world.carver.CandyCanyonCarver;
import dev.candyworld.world.carver.CandyCavesCarver;
import dev.candyworld.world.feature.CandyCaneFeature;
import dev.candyworld.world.feature.CandyLakeFeature;
import dev.candyworld.world.feature.GummyWormFeature;
import dev.candyworld.world.feature.RandomRotatedPatchFeature;
import dev.candyworld.world.feature.SpikeFeature;
import dev.candyworld.world.feature.TeleportOreFeature;
import dev.candyworld.world.tree.CandyStraightTrunkPlacer;
import dev.candyworld.world.tree.ChocolateFoliagePlacer;
import dev.candyworld.world.tree.CottonCandyFoliagePlacer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModWorld {
	public static final DeferredRegister<Feature<?>> FEATURES = DeferredRegister.create(Registries.FEATURE, CandyWorld.MODID);
	public static final DeferredRegister<WorldCarver<?>> CARVERS = DeferredRegister.create(Registries.CARVER, CandyWorld.MODID);
	public static final DeferredRegister<MapCodec<? extends BiomeSource>> BIOME_SOURCES = DeferredRegister.create(BuiltInRegistries.BIOME_SOURCE, CandyWorld.MODID);
	public static final DeferredRegister<FoliagePlacerType<?>> FOLIAGE_PLACER_TYPES = DeferredRegister.create(Registries.FOLIAGE_PLACER_TYPE, CandyWorld.MODID);
	public static final DeferredRegister<TrunkPlacerType<?>> TRUNK_PLACER_TYPES = DeferredRegister.create(Registries.TRUNK_PLACER_TYPE, CandyWorld.MODID);

	public static final DeferredHolder<WorldCarver<?>, WorldCarver<?>> CANDY_CAVES = CARVERS.register("candy_caves", CandyCavesCarver::new);
	public static final DeferredHolder<WorldCarver<?>, WorldCarver<?>> CANDY_CANYON = CARVERS.register("candy_canyon", CandyCanyonCarver::new);
	public static final DeferredHolder<MapCodec<? extends BiomeSource>, MapCodec<CandyBiomeSource>> CANDY_BIOME_SOURCE =
			BIOME_SOURCES.register("biome_provider", () -> CandyBiomeSource.CODEC);

	public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> GUMMY_WORM = FEATURES.register("gummy_worm", GummyWormFeature::new);
	public static final DeferredHolder<Feature<?>, Feature<OreConfiguration>> TELEPORT_ORE = FEATURES.register("teleport_ore", () -> new TeleportOreFeature(OreConfiguration.CODEC));
	public static final DeferredHolder<Feature<?>, RandomRotatedPatchFeature> RANDOM_ROTATED_PATCH = FEATURES.register("random_rotated_patch", RandomRotatedPatchFeature::new);
	public static final DeferredHolder<Feature<?>, CandyCaneFeature> CANDY_CANE = FEATURES.register("candy_cane", CandyCaneFeature::new);
	public static final DeferredHolder<Feature<?>, SpikeFeature> SPIKE = FEATURES.register("spike", SpikeFeature::new);
	public static final DeferredHolder<Feature<?>, CandyLakeFeature> CANDY_LAKE = FEATURES.register("candy_lake", () -> new CandyLakeFeature(CandyLakeFeature.Configuration.CODEC));

	public static final DeferredHolder<FoliagePlacerType<?>, FoliagePlacerType<CottonCandyFoliagePlacer>> COTTON_CANDY_FOLIAGE_PLACER =
			FOLIAGE_PLACER_TYPES.register("cotton_candy_foliage_placer", () -> new FoliagePlacerType<>(CottonCandyFoliagePlacer.CODEC));
	public static final DeferredHolder<FoliagePlacerType<?>, FoliagePlacerType<ChocolateFoliagePlacer>> CHOCOLATE_FOLIAGE_PLACER =
			FOLIAGE_PLACER_TYPES.register("chocolate_foliage_placer", () -> new FoliagePlacerType<>(ChocolateFoliagePlacer.CODEC));
	public static final DeferredHolder<TrunkPlacerType<?>, TrunkPlacerType<CandyStraightTrunkPlacer>> CANDY_STRAIGHT_TRUNK_PLACER =
			TRUNK_PLACER_TYPES.register("candy_straight_trunk_placer", () -> new TrunkPlacerType<>(CandyStraightTrunkPlacer.CODEC));

	public static final ResourceKey<ConfiguredFeature<?, ?>> CHOCOLATE_TREE = configured("chocolate_tree");
	public static final ResourceKey<ConfiguredFeature<?, ?>> COTTON_CANDY_TREE = configured("cotton_candy_tree");

	private static ResourceKey<ConfiguredFeature<?, ?>> configured(String path) {
		return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(CandyWorld.MODID, path));
	}
}
