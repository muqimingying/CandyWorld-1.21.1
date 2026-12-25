package dev.candyworld.client;

import dev.candyworld.CandyWorld;
import dev.candyworld.registry.ModBlocks;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

/**
 * Tints the grayscale gummy block textures (same colors as the 1.17 version).
 */
@EventBusSubscriber(modid = CandyWorld.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientBlocks {
	private ClientBlocks() {
	}

	private static Block[] gummy(Block gummyBlock, Block hardenedBlock, Block workbench, Block wormBlock) {
		return new Block[]{gummyBlock, hardenedBlock, workbench, wormBlock};
	}

	@SubscribeEvent
	public static void registerBlockColors(RegisterColorHandlersEvent.Block event) {
		event.register((state, level, pos, tintIndex) -> 0xff4530, gummy(ModBlocks.RED_GUMMY_BLOCK.get(), ModBlocks.RED_HARDENED_GUMMY_BLOCK.get(), ModBlocks.RED_GUMMY_WORKBENCH.get(), ModBlocks.RED_GUMMY_WORM_BLOCK.get()));
		event.register((state, level, pos, tintIndex) -> 0xff9b4f, gummy(ModBlocks.ORANGE_GUMMY_BLOCK.get(), ModBlocks.ORANGE_HARDENED_GUMMY_BLOCK.get(), ModBlocks.ORANGE_GUMMY_WORKBENCH.get(), ModBlocks.ORANGE_GUMMY_WORM_BLOCK.get()));
		event.register((state, level, pos, tintIndex) -> 0xffe563, gummy(ModBlocks.YELLOW_GUMMY_BLOCK.get(), ModBlocks.YELLOW_HARDENED_GUMMY_BLOCK.get(), ModBlocks.YELLOW_GUMMY_WORKBENCH.get(), ModBlocks.YELLOW_GUMMY_WORM_BLOCK.get()));
		event.register((state, level, pos, tintIndex) -> 0xfffeb0, gummy(ModBlocks.WHITE_GUMMY_BLOCK.get(), ModBlocks.WHITE_HARDENED_GUMMY_BLOCK.get(), ModBlocks.WHITE_GUMMY_WORKBENCH.get(), ModBlocks.WHITE_GUMMY_WORM_BLOCK.get()));
		event.register((state, level, pos, tintIndex) -> 0x80e22b, gummy(ModBlocks.GREEN_GUMMY_BLOCK.get(), ModBlocks.GREEN_HARDENED_GUMMY_BLOCK.get(), ModBlocks.GREEN_GUMMY_WORKBENCH.get(), ModBlocks.GREEN_GUMMY_WORM_BLOCK.get()));
	}

	@SubscribeEvent
	public static void registerItemColors(RegisterColorHandlersEvent.Item event) {
		event.register((stack, tintIndex) -> 0xff4530, asItems(gummy(ModBlocks.RED_GUMMY_BLOCK.get(), ModBlocks.RED_HARDENED_GUMMY_BLOCK.get(), ModBlocks.RED_GUMMY_WORKBENCH.get(), ModBlocks.RED_GUMMY_WORM_BLOCK.get())));
		event.register((stack, tintIndex) -> 0xff9b4f, asItems(gummy(ModBlocks.ORANGE_GUMMY_BLOCK.get(), ModBlocks.ORANGE_HARDENED_GUMMY_BLOCK.get(), ModBlocks.ORANGE_GUMMY_WORKBENCH.get(), ModBlocks.ORANGE_GUMMY_WORM_BLOCK.get())));
		event.register((stack, tintIndex) -> 0xffe563, asItems(gummy(ModBlocks.YELLOW_GUMMY_BLOCK.get(), ModBlocks.YELLOW_HARDENED_GUMMY_BLOCK.get(), ModBlocks.YELLOW_GUMMY_WORKBENCH.get(), ModBlocks.YELLOW_GUMMY_WORM_BLOCK.get())));
		event.register((stack, tintIndex) -> 0xfffeb0, asItems(gummy(ModBlocks.WHITE_GUMMY_BLOCK.get(), ModBlocks.WHITE_HARDENED_GUMMY_BLOCK.get(), ModBlocks.WHITE_GUMMY_WORKBENCH.get(), ModBlocks.WHITE_GUMMY_WORM_BLOCK.get())));
		event.register((stack, tintIndex) -> 0x80e22b, asItems(gummy(ModBlocks.GREEN_GUMMY_BLOCK.get(), ModBlocks.GREEN_HARDENED_GUMMY_BLOCK.get(), ModBlocks.GREEN_GUMMY_WORKBENCH.get(), ModBlocks.GREEN_GUMMY_WORM_BLOCK.get())));
	}

	private static ItemLike[] asItems(Block[] blocks) {
		ItemLike[] items = new ItemLike[blocks.length];
		for (int i = 0; i < blocks.length; i++) {
			items[i] = blocks[i].asItem();
		}
		return items;
	}
}
