package dev.candyworld.registry;

import dev.candyworld.CandyWorld;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;

public class ModTags {
	private static ResourceLocation loc(String path) {
		return ResourceLocation.fromNamespaceAndPath(CandyWorld.MODID, path);
	}

	public static final TagKey<Item> CHOCOLATE_BARS = TagKey.create(Registries.ITEM, loc("chocolate_bars"));
	public static final TagKey<Item> GUMMYS = TagKey.create(Registries.ITEM, loc("gummys"));
	public static final TagKey<Item> CHOCOLATE_EGGS = TagKey.create(Registries.ITEM, loc("chocolate_eggs"));

	public static final TagKey<Block> SUGAR = TagKey.create(Registries.BLOCK, loc("sugar"));
	public static final TagKey<Block> GUMMY = TagKey.create(Registries.BLOCK, loc("gummy"));
	public static final TagKey<Block> BROWNIE = TagKey.create(Registries.BLOCK, loc("brownie"));
	public static final TagKey<Block> COVERED_BROWNIE = TagKey.create(Registries.BLOCK, loc("covered_brownie"));
	public static final TagKey<Block> CANDY_SOIL = TagKey.create(Registries.BLOCK, loc("candy_soil"));

	public static final TagKey<Fluid> CANDY = TagKey.create(Registries.FLUID, loc("candy"));
}
