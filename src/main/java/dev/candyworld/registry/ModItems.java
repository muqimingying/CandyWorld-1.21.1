package dev.candyworld.registry;

import dev.candyworld.CandyWorld;
import dev.candyworld.block.fluid.ModFluids;
import dev.candyworld.item.teleporter.TeleporterItem;
import dev.candyworld.item.tools.EdibleAxeItem;
import dev.candyworld.item.tools.EdiblePickaxeItem;
import dev.candyworld.item.tools.EdibleShovelItem;
import dev.candyworld.item.tools.EdibleSwordItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public final class ModItems {
	public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, CandyWorld.MODID);

	private static Item.Properties food(Supplier<net.minecraft.world.food.FoodProperties> food) {
		return new Item.Properties().food(food.get());
	}

	private static DeferredHolder<Item, ? extends Item> food(String name, Supplier<net.minecraft.world.food.FoodProperties> food) {
		return ITEMS.register(name, () -> new Item(food(food)));
	}

	// simple food items
	public static final DeferredHolder<Item, ? extends Item> BUTTER = food("butter", () -> ModFoods.BUTTER);
	public static final DeferredHolder<Item, ? extends Item> COTTON_CANDY = food("cotton_candy", () -> ModFoods.COTTON_CANDY);
	public static final DeferredHolder<Item, ? extends Item> WAFER_STICK = food("wafer_stick", () -> ModFoods.WAFER_STICK);
	public static final DeferredHolder<Item, ? extends Item> SUGAR_CRYSTAL = food("sugar_crystal", () -> ModFoods.SUGAR_ROCK);

	// food items
	public static final DeferredHolder<Item, ? extends Item> WHITE_CANDY_CANE = food("white_candy_cane", () -> ModFoods.CANDY_CANE);
	public static final DeferredHolder<Item, ? extends Item> RED_CANDY_CANE = food("red_candy_cane", () -> ModFoods.CANDY_CANE);
	public static final DeferredHolder<Item, ? extends Item> GREEN_CANDY_CANE = food("green_candy_cane", () -> ModFoods.CANDY_CANE);
	public static final DeferredHolder<Item, ? extends Item> WHITE_RED_CANDY_CANE = food("white_red_candy_cane", () -> ModFoods.CANDY_CANE);
	public static final DeferredHolder<Item, ? extends Item> WHITE_GREEN_CANDY_CANE = food("white_green_candy_cane", () -> ModFoods.CANDY_CANE);
	public static final DeferredHolder<Item, ? extends Item> RED_GREEN_CANDY_CANE = food("red_green_candy_cane", () -> ModFoods.CANDY_CANE);

	public static final DeferredHolder<Item, ? extends Item> MILK_BROWNIE = food("milk_brownie", () -> ModFoods.BROWNIE);
	public static final DeferredHolder<Item, ? extends Item> WHITE_BROWNIE = food("white_brownie", () -> ModFoods.BROWNIE);
	public static final DeferredHolder<Item, ? extends Item> DARK_BROWNIE = food("dark_brownie", () -> ModFoods.BROWNIE);

	public static final DeferredHolder<Item, ? extends Item> MILK_CHOCOLATE_BAR = food("milk_chocolate_bar", () -> ModFoods.CHOCOLATE_BAR);
	public static final DeferredHolder<Item, ? extends Item> WHITE_CHOCOLATE_BAR = food("white_chocolate_bar", () -> ModFoods.CHOCOLATE_BAR);
	public static final DeferredHolder<Item, ? extends Item> DARK_CHOCOLATE_BAR = food("dark_chocolate_bar", () -> ModFoods.CHOCOLATE_BAR);

	public static final DeferredHolder<Item, ? extends Item> MILK_CHOCOLATE_EGG = food("milk_chocolate_egg", () -> ModFoods.CHOCOLATE_EGG);
	public static final DeferredHolder<Item, ? extends Item> WHITE_CHOCOLATE_EGG = food("white_chocolate_egg", () -> ModFoods.CHOCOLATE_EGG);
	public static final DeferredHolder<Item, ? extends Item> DARK_CHOCOLATE_EGG = food("dark_chocolate_egg", () -> ModFoods.CHOCOLATE_EGG);

	public static final DeferredHolder<Item, ? extends Item> RED_GUMMY = food("red_gummy", () -> ModFoods.GUMMY);
	public static final DeferredHolder<Item, ? extends Item> ORANGE_GUMMY = food("orange_gummy", () -> ModFoods.GUMMY);
	public static final DeferredHolder<Item, ? extends Item> YELLOW_GUMMY = food("yellow_gummy", () -> ModFoods.GUMMY);
	public static final DeferredHolder<Item, ? extends Item> WHITE_GUMMY = food("white_gummy", () -> ModFoods.GUMMY);
	public static final DeferredHolder<Item, ? extends Item> GREEN_GUMMY = food("green_gummy", () -> ModFoods.GUMMY);

	public static final DeferredHolder<Item, ? extends Item> RED_GUMMY_WORM = food("red_gummy_worm", () -> ModFoods.GUMMY_WORM);
	public static final DeferredHolder<Item, ? extends Item> ORANGE_GUMMY_WORM = food("orange_gummy_worm", () -> ModFoods.GUMMY_WORM);
	public static final DeferredHolder<Item, ? extends Item> YELLOW_GUMMY_WORM = food("yellow_gummy_worm", () -> ModFoods.GUMMY_WORM);
	public static final DeferredHolder<Item, ? extends Item> WHITE_GUMMY_WORM = food("white_gummy_worm", () -> ModFoods.GUMMY_WORM);
	public static final DeferredHolder<Item, ? extends Item> GREEN_GUMMY_WORM = food("green_gummy_worm", () -> ModFoods.GUMMY_WORM);

	public static final DeferredHolder<Item, ? extends Item> TELEPORTER = ITEMS.register("teleporter", () -> new TeleporterItem(new Item.Properties().food(ModFoods.TELEPORTER).rarity(Rarity.RARE)));

	public static final DeferredHolder<Item, ? extends Item> MILK_CHOCOLATE_AXE = ITEMS.register("milk_chocolate_axe", () -> new EdibleAxeItem(ModItemTier.CHOCOLATE, 5.5F, -3F, new Item.Properties().food(ModFoods.CHOCOLATE_TOOL)));
	public static final DeferredHolder<Item, ? extends Item> MILK_CHOCOLATE_PICKAXE = ITEMS.register("milk_chocolate_pickaxe", () -> new EdiblePickaxeItem(ModItemTier.CHOCOLATE, 1, -2.8F, new Item.Properties().food(ModFoods.CHOCOLATE_TOOL)));
	public static final DeferredHolder<Item, ? extends Item> MILK_CHOCOLATE_SHOVEL = ITEMS.register("milk_chocolate_shovel", () -> new EdibleShovelItem(ModItemTier.CHOCOLATE, 1.5F, -3.0F, new Item.Properties().food(ModFoods.CHOCOLATE_TOOL)));
	public static final DeferredHolder<Item, ? extends Item> MILK_CHOCOLATE_SWORD = ITEMS.register("milk_chocolate_sword", () -> new EdibleSwordItem(ModItemTier.CHOCOLATE, 3, -2.4F, new Item.Properties().food(ModFoods.CHOCOLATE_TOOL)));

	public static final DeferredHolder<Item, ? extends Item> WHITE_CHOCOLATE_AXE = ITEMS.register("white_chocolate_axe", () -> new EdibleAxeItem(ModItemTier.CHOCOLATE, 5.5F, -3F, new Item.Properties().food(ModFoods.CHOCOLATE_TOOL)));
	public static final DeferredHolder<Item, ? extends Item> WHITE_CHOCOLATE_PICKAXE = ITEMS.register("white_chocolate_pickaxe", () -> new EdiblePickaxeItem(ModItemTier.CHOCOLATE, 1, -2.8F, new Item.Properties().food(ModFoods.CHOCOLATE_TOOL)));
	public static final DeferredHolder<Item, ? extends Item> WHITE_CHOCOLATE_SHOVEL = ITEMS.register("white_chocolate_shovel", () -> new EdibleShovelItem(ModItemTier.CHOCOLATE, 1.5F, -3.0F, new Item.Properties().food(ModFoods.CHOCOLATE_TOOL)));
	public static final DeferredHolder<Item, ? extends Item> WHITE_CHOCOLATE_SWORD = ITEMS.register("white_chocolate_sword", () -> new EdibleSwordItem(ModItemTier.CHOCOLATE, 3, -2.4F, new Item.Properties().food(ModFoods.CHOCOLATE_TOOL)));

	public static final DeferredHolder<Item, ? extends Item> DARK_CHOCOLATE_AXE = ITEMS.register("dark_chocolate_axe", () -> new EdibleAxeItem(ModItemTier.CHOCOLATE, 5.5F, -3F, new Item.Properties().food(ModFoods.CHOCOLATE_TOOL)));
	public static final DeferredHolder<Item, ? extends Item> DARK_CHOCOLATE_PICKAXE = ITEMS.register("dark_chocolate_pickaxe", () -> new EdiblePickaxeItem(ModItemTier.CHOCOLATE, 1, -2.8F, new Item.Properties().food(ModFoods.CHOCOLATE_TOOL)));
	public static final DeferredHolder<Item, ? extends Item> DARK_CHOCOLATE_SHOVEL = ITEMS.register("dark_chocolate_shovel", () -> new EdibleShovelItem(ModItemTier.CHOCOLATE, 1.5F, -3.0F, new Item.Properties().food(ModFoods.CHOCOLATE_TOOL)));
	public static final DeferredHolder<Item, ? extends Item> DARK_CHOCOLATE_SWORD = ITEMS.register("dark_chocolate_sword", () -> new EdibleSwordItem(ModItemTier.CHOCOLATE, 3, -2.4F, new Item.Properties().food(ModFoods.CHOCOLATE_TOOL)));

	public static final DeferredHolder<Item, ? extends Item> COTTON_CANDY_AXE = ITEMS.register("cotton_candy_axe", () -> new EdibleAxeItem(ModItemTier.COTTON_CANDY, 5F, -3F, new Item.Properties().food(ModFoods.COTTON_CANDY_TOOL)));
	public static final DeferredHolder<Item, ? extends Item> COTTON_CANDY_PICKAXE = ITEMS.register("cotton_candy_pickaxe", () -> new EdiblePickaxeItem(ModItemTier.COTTON_CANDY, 1, -2.8F, new Item.Properties().food(ModFoods.COTTON_CANDY_TOOL)));
	public static final DeferredHolder<Item, ? extends Item> COTTON_CANDY_SHOVEL = ITEMS.register("cotton_candy_shovel", () -> new EdibleShovelItem(ModItemTier.COTTON_CANDY, 1.5F, -3.0F, new Item.Properties().food(ModFoods.COTTON_CANDY_TOOL)));
	public static final DeferredHolder<Item, ? extends Item> COTTON_CANDY_SWORD = ITEMS.register("cotton_candy_sword", () -> new EdibleSwordItem(ModItemTier.COTTON_CANDY, 3, -2.4F, new Item.Properties().food(ModFoods.COTTON_CANDY_TOOL)));

	public static final DeferredHolder<Item, ? extends Item> LIQUID_CHOCOLATE_BUCKET = ITEMS.register("liquid_chocolate_bucket", () ->
			new BucketItem(ModFluids.chocolate(), new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)));
	public static final DeferredHolder<Item, ? extends Item> LIQUID_CANDY_BUCKET = ITEMS.register("liquid_candy_bucket", () ->
			new BucketItem(ModFluids.candy(), new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)));

	// spawn eggs
	public static final DeferredHolder<Item, ? extends Item> COTTON_CANDY_SHEEP_SPAWN_EGG = ITEMS.register("cotton_candy_sheep_spawn_egg", () ->
			new DeferredSpawnEggItem(ModEntities.COTTON_CANDY_SHEEP, 0xff33ff, 0xffccff, new Item.Properties()));
	public static final DeferredHolder<Item, ? extends Item> EASTER_CHICKEN_SPAWN_EGG = ITEMS.register("easter_chicken_spawn_egg", () ->
			new DeferredSpawnEggItem(ModEntities.EASTER_CHICKEN, 0x996611, 0x774411, new Item.Properties()));
	public static final DeferredHolder<Item, ? extends Item> GUMMY_MOUSE_SPAWN_EGG = ITEMS.register("gummy_mouse_spawn_egg", () ->
			new DeferredSpawnEggItem(ModEntities.GUMMY_MOUSE, 0x00ff00, 0x33bb33, new Item.Properties()));
	public static final DeferredHolder<Item, ? extends Item> GUMMY_BEAR_SPAWN_EGG = ITEMS.register("gummy_bear_spawn_egg", () ->
			new DeferredSpawnEggItem(ModEntities.GUMMY_BEAR, 0x00ff00, 0x33bb33, new Item.Properties()));
}
