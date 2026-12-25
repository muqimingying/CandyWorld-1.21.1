package dev.candyworld.registry;

import dev.candyworld.CandyWorld;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModWorld {
	public static final DeferredRegister<Feature<?>> FEATURES = DeferredRegister.create(Registries.FEATURE, CandyWorld.MODID);

	public static final ResourceKey<ConfiguredFeature<?, ?>> CHOCOLATE_TREE = configured("chocolate_tree");
	public static final ResourceKey<ConfiguredFeature<?, ?>> COTTON_CANDY_TREE = configured("cotton_candy_tree");

	private static ResourceKey<ConfiguredFeature<?, ?>> configured(String path) {
		return ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(CandyWorld.MODID, path));
	}
}
