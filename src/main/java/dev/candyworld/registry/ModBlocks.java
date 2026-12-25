package dev.candyworld.registry;

import dev.candyworld.CandyWorld;
import dev.candyworld.block.ModSoundTypes;
import dev.candyworld.block.StackableBlock;
import dev.candyworld.block.SugarSandBlock;
import dev.candyworld.block.WaferStickBlock;
import dev.candyworld.block.candysoil.CandyGrassBlock;
import dev.candyworld.block.chocolate.ChocolateBarBlock;
import dev.candyworld.block.chocolate.ChocolateLeavesBlock;
import dev.candyworld.block.chocolate.ChocolateMushroomBlock;
import dev.candyworld.block.chocolate.ChocolateSaplingBlock;
import dev.candyworld.block.cottoncandy.CottonCandyBushBlock;
import dev.candyworld.block.cottoncandy.CottonCandyLeavesBlock;
import dev.candyworld.block.cottoncandy.CottonCandyPlantBlock;
import dev.candyworld.block.cottoncandy.CottonCandySaplingBlock;
import dev.candyworld.block.fluid.LiquidChocolateBlock;
import dev.candyworld.block.fluid.ModFluids;
import dev.candyworld.block.gummy.BaseGummyBlock;
import dev.candyworld.block.gummy.GummyBlock;
import dev.candyworld.block.gummy.GummyWormBlock;
import dev.candyworld.block.ore.CookieOreBlock;
import dev.candyworld.block.ore.TeleporterOreBlock;
import dev.candyworld.block.workbench.CandyCaneWorkbenchBlock;
import dev.candyworld.block.workbench.ChocolateWorkbenchBlock;
import dev.candyworld.block.workbench.GummyWorkbenchBlock;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlocks {
	public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, CandyWorld.MODID);

	private static Properties leaves(MapColor color, float strength, SoundType sound) {
		return Properties.of().mapColor(color).strength(strength).randomTicks().sound(sound).noOcclusion()
				.isValidSpawn((state, level, pos, type) -> type == net.minecraft.world.entity.EntityType.OCELOT || type == net.minecraft.world.entity.EntityType.PARROT)
				.isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos) -> false);
	}

	private static Properties plant(MapColor color, SoundType sound) {
		return Properties.of().mapColor(color).noCollission().instabreak().sound(sound).replaceable();
	}

	private static Properties candySoil(SoundType sound, MapColor color) {
		return Properties.of().mapColor(color).strength(0.6F).sound(sound);
	}

	private static Properties candyCaneBlock() {
		return Properties.of().mapColor(MapColor.TERRACOTTA_WHITE).strength(1.2F).sound(SoundType.STONE);
	}

	private static Properties gummy(float strength) {
		return Properties.of().mapColor(MapColor.COLOR_PINK).strength(strength).friction(0.6F).sound(ModSoundTypes.GUMMY);
	}

	public static final DeferredHolder<Block, ? extends Block> CHOCOLATE_SAPLING = registerBlock("chocolate_sapling", () ->
			new ChocolateSaplingBlock(plant(MapColor.PLANT, SoundType.GRASS).randomTicks().offsetType(BlockBehaviour.OffsetType.XZ)));
	public static final DeferredHolder<Block, ? extends Block> WAFER_STICK_BLOCK = registerBlock("wafer_stick_block", () ->
			new WaferStickBlock(Properties.of().mapColor(MapColor.TERRACOTTA_ORANGE).strength(0.9F).sound(SoundType.WOOD)));
	public static final DeferredHolder<Block, ? extends Block> MILK_CHOCOLATE_LEAVES = registerBlock("milk_chocolate_leaves", () ->
			new ChocolateLeavesBlock(leaves(MapColor.COLOR_BROWN, 0.3f, SoundType.GRASS)));
	public static final DeferredHolder<Block, ? extends Block> WHITE_CHOCOLATE_LEAVES = registerBlock("white_chocolate_leaves", () ->
			new ChocolateLeavesBlock(leaves(MapColor.SAND, 0.3f, SoundType.GRASS)));
	public static final DeferredHolder<Block, ? extends Block> DARK_CHOCOLATE_LEAVES = registerBlock("dark_chocolate_leaves", () ->
			new ChocolateLeavesBlock(leaves(MapColor.TERRACOTTA_BROWN, 0.3f, SoundType.GRASS)));

	public static final DeferredHolder<Block, ? extends Block> MILK_CHOCOLATE_BAR_BLOCK = registerBlock("milk_chocolate_bar_block", () ->
			new ChocolateBarBlock(Properties.of().mapColor(MapColor.COLOR_BROWN).strength(0.7F).sound(SoundType.STONE)));
	public static final DeferredHolder<Block, ? extends Block> WHITE_CHOCOLATE_BAR_BLOCK = registerBlock("white_chocolate_bar_block", () ->
			new ChocolateBarBlock(Properties.of().mapColor(MapColor.SAND).strength(0.7F).sound(SoundType.STONE)));
	public static final DeferredHolder<Block, ? extends Block> DARK_CHOCOLATE_BAR_BLOCK = registerBlock("dark_chocolate_bar_block", () ->
			new ChocolateBarBlock(Properties.of().mapColor(MapColor.TERRACOTTA_BROWN).strength(0.7F).sound(SoundType.STONE)));

	public static final DeferredHolder<Block, ? extends Block> MILK_CHOCOLATE_MUSHROOM = registerBlock("milk_chocolate_mushroom", () ->
			new ChocolateMushroomBlock(plant(MapColor.COLOR_BROWN, SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XYZ)));
	public static final DeferredHolder<Block, ? extends Block> WHITE_CHOCOLATE_MUSHROOM = registerBlock("white_chocolate_mushroom", () ->
			new ChocolateMushroomBlock(plant(MapColor.COLOR_BROWN, SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XYZ)));
	public static final DeferredHolder<Block, ? extends Block> DARK_CHOCOLATE_MUSHROOM = registerBlock("dark_chocolate_mushroom", () ->
			new ChocolateMushroomBlock(plant(MapColor.COLOR_BROWN, SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XYZ)));

	private static Properties chocolateBlock() {
		return Properties.of().mapColor(MapColor.COLOR_BROWN).strength(0.7F).sound(SoundType.STONE);
	}

	private static Properties workbench() {
		return Properties.of().mapColor(MapColor.COLOR_BROWN).strength(0.9F).sound(SoundType.WOOD);
	}

	public static final DeferredHolder<Block, ? extends Block> MILK_CHOCOLATE_BLOCK = registerBlock("milk_chocolate_block", () -> new Block(chocolateBlock()));
	public static final DeferredHolder<Block, ? extends Block> WHITE_CHOCOLATE_BLOCK = registerBlock("white_chocolate_block", () -> new Block(chocolateBlock()));
	public static final DeferredHolder<Block, ? extends Block> DARK_CHOCOLATE_BLOCK = registerBlock("dark_chocolate_block", () -> new Block(chocolateBlock()));

	public static final DeferredHolder<Block, ? extends Block> MILK_CHOCOLATE_BRICK = registerBlock("milk_chocolate_brick", () -> new Block(chocolateBlock()));
	public static final DeferredHolder<Block, ? extends Block> WHITE_CHOCOLATE_BRICK = registerBlock("white_chocolate_brick", () -> new Block(chocolateBlock()));
	public static final DeferredHolder<Block, ? extends Block> DARK_CHOCOLATE_BRICK = registerBlock("dark_chocolate_brick", () -> new Block(chocolateBlock()));

	public static final DeferredHolder<Block, ? extends Block> MILK_CHOCOLATE_WORKBENCH = registerBlock("milk_chocolate_workbench", () -> new ChocolateWorkbenchBlock(workbench()));
	public static final DeferredHolder<Block, ? extends Block> WHITE_CHOCOLATE_WORKBENCH = registerBlock("white_chocolate_workbench", () -> new ChocolateWorkbenchBlock(workbench()));
	public static final DeferredHolder<Block, ? extends Block> DARK_CHOCOLATE_WORKBENCH = registerBlock("dark_chocolate_workbench", () -> new ChocolateWorkbenchBlock(workbench()));

	public static final DeferredHolder<Block, ? extends Block> COTTON_CANDY_SAPLING = registerBlock("cotton_candy_sapling", () ->
			new CottonCandySaplingBlock(plant(MapColor.PLANT, ModSoundTypes.COTTON_CANDY).randomTicks().offsetType(BlockBehaviour.OffsetType.XZ)));
	public static final DeferredHolder<Block, ? extends Block> COTTON_CANDY_LEAVES = registerBlock("cotton_candy_leaves", () ->
			new CottonCandyLeavesBlock(leaves(MapColor.COLOR_PINK, 0.2F, ModSoundTypes.COTTON_CANDY)));

	public static final DeferredHolder<Block, ? extends Block> COTTON_CANDY_PLANT = registerBlock("cotton_candy_plant", () ->
			new CottonCandyPlantBlock(plant(MapColor.COLOR_PINK, ModSoundTypes.COTTON_CANDY).offsetType(BlockBehaviour.OffsetType.XYZ)));
	public static final DeferredHolder<Block, ? extends Block> COTTON_CANDY_BUSH = registerBlock("cotton_candy_bush", () ->
			new CottonCandyBushBlock(plant(MapColor.COLOR_PINK, ModSoundTypes.COTTON_CANDY).offsetType(BlockBehaviour.OffsetType.XYZ)));

	public static final DeferredHolder<Block, ? extends Block> WHITE_CANDY_CANE_BLOCK = registerBlock("white_candy_cane_block", () -> new StackableBlock(candyCaneBlock()));
	public static final DeferredHolder<Block, ? extends Block> RED_CANDY_CANE_BLOCK = registerBlock("red_candy_cane_block", () -> new StackableBlock(candyCaneBlock()));
	public static final DeferredHolder<Block, ? extends Block> GREEN_CANDY_CANE_BLOCK = registerBlock("green_candy_cane_block", () -> new StackableBlock(candyCaneBlock()));
	public static final DeferredHolder<Block, ? extends Block> WHITE_RED_CANDY_CANE_BLOCK = registerBlock("white_red_candy_cane_block", () -> new StackableBlock(candyCaneBlock()));
	public static final DeferredHolder<Block, ? extends Block> WHITE_GREEN_CANDY_CANE_BLOCK = registerBlock("white_green_candy_cane_block", () -> new StackableBlock(candyCaneBlock()));
	public static final DeferredHolder<Block, ? extends Block> RED_GREEN_CANDY_CANE_BLOCK = registerBlock("red_green_candy_cane_block", () -> new StackableBlock(candyCaneBlock()));

	private static Properties caneWorkbench() {
		return Properties.of().mapColor(MapColor.TERRACOTTA_WHITE).strength(1.2F).sound(SoundType.STONE);
	}

	public static final DeferredHolder<Block, ? extends Block> WHITE_CANDY_CANE_WORKBENCH = registerBlock("white_candy_cane_workbench", () -> new CandyCaneWorkbenchBlock(caneWorkbench()));
	public static final DeferredHolder<Block, ? extends Block> RED_CANDY_CANE_WORKBENCH = registerBlock("red_candy_cane_workbench", () -> new CandyCaneWorkbenchBlock(caneWorkbench()));
	public static final DeferredHolder<Block, ? extends Block> GREEN_CANDY_CANE_WORKBENCH = registerBlock("green_candy_cane_workbench", () -> new CandyCaneWorkbenchBlock(caneWorkbench()));
	public static final DeferredHolder<Block, ? extends Block> WHITE_RED_CANDY_CANE_WORKBENCH = registerBlock("white_red_candy_cane_workbench", () -> new CandyCaneWorkbenchBlock(caneWorkbench()));
	public static final DeferredHolder<Block, ? extends Block> WHITE_GREEN_CANDY_CANE_WORKBENCH = registerBlock("white_green_candy_cane_workbench", () -> new CandyCaneWorkbenchBlock(caneWorkbench()));
	public static final DeferredHolder<Block, ? extends Block> RED_GREEN_CANDY_CANE_WORKBENCH = registerBlock("red_green_candy_cane_workbench", () -> new CandyCaneWorkbenchBlock(caneWorkbench()));

	public static final DeferredHolder<Block, ? extends Block> CRYSTALLIZED_SUGAR = registerBlock("crystallized_sugar", () ->
			new Block(Properties.of().mapColor(MapColor.TERRACOTTA_WHITE).strength(1.5F).sound(SoundType.STONE)));
	public static final DeferredHolder<Block, ? extends Block> SUGAR_SAND = registerBlock("sugar_sand", () ->
			new SugarSandBlock(Properties.of().mapColor(MapColor.STONE).strength(0.5F).sound(SoundType.SAND)));
	public static final DeferredHolder<Block, ? extends Block> CANDY_GRASS_BLOCK = registerBlock("candy_grass_block", () ->
			new CandyGrassBlock(candySoil(ModSoundTypes.CANDY_GRASS, MapColor.DIRT).randomTicks()));
	public static final DeferredHolder<Block, ? extends Block> MILK_BROWNIE_BLOCK = registerBlock("milk_brownie_block", () ->
			new Block(candySoil(ModSoundTypes.CANDY_DIRT, MapColor.DIRT)));
	public static final DeferredHolder<Block, ? extends Block> CHOCOLATE_COVERED_WHITE_BROWNIE = registerBlock("chocolate_covered_white_brownie", () ->
			new CandyGrassBlock(candySoil(ModSoundTypes.CANDY_DIRT, MapColor.SAND).randomTicks()));
	public static final DeferredHolder<Block, ? extends Block> WHITE_BROWNIE_BLOCK = registerBlock("white_brownie_block", () ->
			new Block(candySoil(ModSoundTypes.CANDY_DIRT, MapColor.SAND)));
	public static final DeferredHolder<Block, ? extends Block> DARK_CANDY_GRASS = registerBlock("dark_candy_grass_block", () ->
			new CandyGrassBlock(candySoil(ModSoundTypes.CANDY_GRASS, MapColor.DIRT).randomTicks()));
	public static final DeferredHolder<Block, ? extends Block> DARK_BROWNIE_BLOCK = registerBlock("dark_brownie_block", () ->
			new Block(candySoil(ModSoundTypes.CANDY_DIRT, MapColor.DIRT)));

	private static Properties ore() {
		return Properties.of().mapColor(MapColor.STONE).strength(1.5F).sound(SoundType.STONE);
	}

	public static final DeferredHolder<Block, ? extends Block> CRYSTALLIZED_SUGAR_COOKIE_ORE = registerBlock("crystallized_sugar_cookie_ore", () ->
			new CookieOreBlock(ore().mapColor(MapColor.TERRACOTTA_WHITE).strength(1.5F).requiresCorrectToolForDrops()));
	public static final DeferredHolder<Block, ? extends Block> COOKIE_ORE = registerBlock("cookie_ore", () ->
			new CookieOreBlock(ore().strength(1.5F).requiresCorrectToolForDrops()));
	public static final DeferredHolder<Block, ? extends Block> TELEPORTER_ORE = registerBlock("teleporter_ore", () ->
			new TeleporterOreBlock(ore().mapColor(MapColor.TERRACOTTA_WHITE).strength(1.5F).requiresCorrectToolForDrops()));

	public static final DeferredHolder<Block, ? extends Block> RED_GUMMY_BLOCK = registerBlock("red_gummy_block", () -> new GummyBlock(gummy(0.4F).mapColor(MapColor.FIRE).noOcclusion()));
	public static final DeferredHolder<Block, ? extends Block> ORANGE_GUMMY_BLOCK = registerBlock("orange_gummy_block", () -> new GummyBlock(gummy(0.4F).mapColor(MapColor.TERRACOTTA_YELLOW).noOcclusion()));
	public static final DeferredHolder<Block, ? extends Block> YELLOW_GUMMY_BLOCK = registerBlock("yellow_gummy_block", () -> new GummyBlock(gummy(0.4F).mapColor(MapColor.COLOR_YELLOW).noOcclusion()));
	public static final DeferredHolder<Block, ? extends Block> WHITE_GUMMY_BLOCK = registerBlock("white_gummy_block", () -> new GummyBlock(gummy(0.4F).mapColor(MapColor.SAND).noOcclusion()));
	public static final DeferredHolder<Block, ? extends Block> GREEN_GUMMY_BLOCK = registerBlock("green_gummy_block", () -> new GummyBlock(gummy(0.4F).mapColor(MapColor.COLOR_LIGHT_GREEN).noOcclusion()));

	public static final DeferredHolder<Block, ? extends Block> RED_HARDENED_GUMMY_BLOCK = registerBlock("red_hardened_gummy_block", () -> new BaseGummyBlock(gummy(0.5F).mapColor(MapColor.FIRE)));
	public static final DeferredHolder<Block, ? extends Block> ORANGE_HARDENED_GUMMY_BLOCK = registerBlock("orange_hardened_gummy_block", () -> new BaseGummyBlock(gummy(0.5F).mapColor(MapColor.TERRACOTTA_YELLOW)));
	public static final DeferredHolder<Block, ? extends Block> YELLOW_HARDENED_GUMMY_BLOCK = registerBlock("yellow_hardened_gummy_block", () -> new BaseGummyBlock(gummy(0.5F).mapColor(MapColor.COLOR_YELLOW)));
	public static final DeferredHolder<Block, ? extends Block> WHITE_HARDENED_GUMMY_BLOCK = registerBlock("white_hardened_gummy_block", () -> new BaseGummyBlock(gummy(0.5F).mapColor(MapColor.SAND)));
	public static final DeferredHolder<Block, ? extends Block> GREEN_HARDENED_GUMMY_BLOCK = registerBlock("green_hardened_gummy_block", () -> new BaseGummyBlock(gummy(0.5F).mapColor(MapColor.COLOR_LIGHT_GREEN)));

	public static final DeferredHolder<Block, ? extends Block> RED_GUMMY_WORM_BLOCK = registerBlock("red_gummy_worm_block", () -> new GummyWormBlock(gummy(0.5F).mapColor(MapColor.FIRE)));
	public static final DeferredHolder<Block, ? extends Block> ORANGE_GUMMY_WORM_BLOCK = registerBlock("orange_gummy_worm_block", () -> new GummyWormBlock(gummy(0.5F).mapColor(MapColor.TERRACOTTA_YELLOW)));
	public static final DeferredHolder<Block, ? extends Block> YELLOW_GUMMY_WORM_BLOCK = registerBlock("yellow_gummy_worm_block", () -> new GummyWormBlock(gummy(0.5F).mapColor(MapColor.COLOR_YELLOW)));
	public static final DeferredHolder<Block, ? extends Block> WHITE_GUMMY_WORM_BLOCK = registerBlock("white_gummy_worm_block", () -> new GummyWormBlock(gummy(0.5F).mapColor(MapColor.SAND)));
	public static final DeferredHolder<Block, ? extends Block> GREEN_GUMMY_WORM_BLOCK = registerBlock("green_gummy_worm_block", () -> new GummyWormBlock(gummy(0.5F).mapColor(MapColor.COLOR_LIGHT_GREEN)));

	public static final DeferredHolder<Block, ? extends Block> RED_GUMMY_WORKBENCH = registerBlock("red_gummy_workbench", () -> new GummyWorkbenchBlock(gummy(0.5F).mapColor(MapColor.FIRE)));
	public static final DeferredHolder<Block, ? extends Block> ORANGE_GUMMY_WORKBENCH = registerBlock("orange_gummy_workbench", () -> new GummyWorkbenchBlock(gummy(0.5F).mapColor(MapColor.TERRACOTTA_YELLOW)));
	public static final DeferredHolder<Block, ? extends Block> YELLOW_GUMMY_WORKBENCH = registerBlock("yellow_gummy_workbench", () -> new GummyWorkbenchBlock(gummy(0.5F).mapColor(MapColor.COLOR_YELLOW)));
	public static final DeferredHolder<Block, ? extends Block> WHITE_GUMMY_WORKBENCH = registerBlock("white_gummy_workbench", () -> new GummyWorkbenchBlock(gummy(0.5F).mapColor(MapColor.SAND)));
	public static final DeferredHolder<Block, ? extends Block> GREEN_GUMMY_WORKBENCH = registerBlock("green_gummy_workbench", () -> new GummyWorkbenchBlock(gummy(0.5F).mapColor(MapColor.COLOR_LIGHT_GREEN)));

	// fluids
	public static final DeferredHolder<Block, LiquidChocolateBlock> LIQUID_CHOCOLATE_BLOCK = BLOCKS.register("liquid_chocolate", () ->
			new LiquidChocolateBlock(ModFluids.chocolate(), Properties.of().mapColor(MapColor.WATER).noCollission().strength(100.0F).noLootTable().replaceable()));
	public static final DeferredHolder<Block, LiquidBlock> LIQUID_CANDY_BLOCK = BLOCKS.register("liquid_candy", () ->
			new LiquidBlock(ModFluids.candy(), Properties.of().mapColor(MapColor.COLOR_ORANGE).noCollission().strength(100.0F).lightLevel(state -> 12).noLootTable().replaceable()));

	public static <B extends Block> DeferredHolder<Block, ? extends Block> registerBlock(String name, Supplier<? extends B> supplier) {
		DeferredHolder<Block, B> block = BLOCKS.register(name, supplier);
		ModItems.ITEMS.register(name, () -> new net.minecraft.world.item.BlockItem(block.get(), new net.minecraft.world.item.Item.Properties()));
		return block;
	}
}
