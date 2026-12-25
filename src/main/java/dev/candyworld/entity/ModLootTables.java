package dev.candyworld.entity;

import dev.candyworld.CandyWorld;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootTable;

/**
 * Loot tables for the color variants of gummy bears and gummy mice.
 */
public class ModLootTables {
	public static final ResourceKey<LootTable> ENTITY_BEAR_RED = create("entities/gummy_bear/bear_red");
	public static final ResourceKey<LootTable> ENTITY_BEAR_ORANGE = create("entities/gummy_bear/bear_orange");
	public static final ResourceKey<LootTable> ENTITY_BEAR_YELLOW = create("entities/gummy_bear/bear_yellow");
	public static final ResourceKey<LootTable> ENTITY_BEAR_WHITE = create("entities/gummy_bear/bear_white");
	public static final ResourceKey<LootTable> ENTITY_BEAR_GREEN = create("entities/gummy_bear/bear_green");

	public static final ResourceKey<LootTable> ENTITY_MOUSE_RED = create("entities/gummy_mouse/mouse_red");
	public static final ResourceKey<LootTable> ENTITY_MOUSE_ORANGE = create("entities/gummy_mouse/mouse_orange");
	public static final ResourceKey<LootTable> ENTITY_MOUSE_YELLOW = create("entities/gummy_mouse/mouse_yellow");
	public static final ResourceKey<LootTable> ENTITY_MOUSE_WHITE = create("entities/gummy_mouse/mouse_white");
	public static final ResourceKey<LootTable> ENTITY_MOUSE_GREEN = create("entities/gummy_mouse/mouse_green");

	private static ResourceKey<LootTable> create(String path) {
		return ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.fromNamespaceAndPath(CandyWorld.MODID, path));
	}
}
