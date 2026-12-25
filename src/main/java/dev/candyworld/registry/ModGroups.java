package dev.candyworld.registry;

import dev.candyworld.CandyWorld;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModGroups {
	public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CandyWorld.MODID);

	private static boolean isTool(Item item) {
		return item == ModItems.MILK_CHOCOLATE_AXE.get() || item == ModItems.MILK_CHOCOLATE_PICKAXE.get() || item == ModItems.MILK_CHOCOLATE_SHOVEL.get() || item == ModItems.MILK_CHOCOLATE_SWORD.get()
				|| item == ModItems.WHITE_CHOCOLATE_AXE.get() || item == ModItems.WHITE_CHOCOLATE_PICKAXE.get() || item == ModItems.WHITE_CHOCOLATE_SHOVEL.get() || item == ModItems.WHITE_CHOCOLATE_SWORD.get()
				|| item == ModItems.DARK_CHOCOLATE_AXE.get() || item == ModItems.DARK_CHOCOLATE_PICKAXE.get() || item == ModItems.DARK_CHOCOLATE_SHOVEL.get() || item == ModItems.DARK_CHOCOLATE_SWORD.get()
				|| item == ModItems.COTTON_CANDY_AXE.get() || item == ModItems.COTTON_CANDY_PICKAXE.get() || item == ModItems.COTTON_CANDY_SHOVEL.get() || item == ModItems.COTTON_CANDY_SWORD.get();
	}

	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> BLOCKS = TABS.register("blocks", () -> CreativeModeTab.builder()
			.title(Component.translatable("itemGroup.candyworld.blocks"))
			.icon(() -> new ItemStack(ModBlocks.WAFER_STICK_BLOCK.get()))
			.displayItems((params, output) -> {
				for (DeferredHolder<net.minecraft.world.level.block.Block, ? extends net.minecraft.world.level.block.Block> entry : ModBlocks.BLOCKS.getEntries()) {
					Item item = entry.get().asItem();
					if (item != Items.AIR) {
						output.accept(item);
					}
				}
			}).build());

	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> ITEMS = TABS.register("items", () -> CreativeModeTab.builder()
			.title(Component.translatable("itemGroup.candyworld.items"))
			.icon(() -> new ItemStack(ModItems.WAFER_STICK.get()))
			.displayItems((params, output) -> {
				for (DeferredHolder<Item, ? extends Item> entry : ModItems.ITEMS.getEntries()) {
					Item item = entry.get();
					if (!(item instanceof BlockItem) && !isTool(item)) {
						output.accept(item);
					}
				}
			}).build());

	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TOOLS = TABS.register("tools", () -> CreativeModeTab.builder()
			.title(Component.translatable("itemGroup.candyworld.tools"))
			.icon(() -> new ItemStack(ModItems.MILK_CHOCOLATE_PICKAXE.get()))
			.displayItems((params, output) -> {
				for (DeferredHolder<Item, ? extends Item> entry : ModItems.ITEMS.getEntries()) {
					Item item = entry.get();
					if (isTool(item)) {
						output.accept(item);
					}
				}
			}).build());
}
