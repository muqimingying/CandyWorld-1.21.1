package dev.candyworld.registry;

import dev.candyworld.CandyWorld;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.Level;

public final class ModDimension {
	public static final ResourceKey<Level> CANDY_WORLD = ResourceKey.create(Registries.DIMENSION,
			ResourceLocation.fromNamespaceAndPath(CandyWorld.MODID, "candy_world"));
}
