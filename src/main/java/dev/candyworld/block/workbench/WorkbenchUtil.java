package dev.candyworld.block.workbench;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.neoforge.common.util.Lazy;

public class WorkbenchUtil {
	public static final Component CONTAINER_NAME = Component.translatable("container.crafting");

	public static InteractionResult openWorkbench(Level worldIn, BlockPos pos, Player player) {
		if (worldIn.isClientSide()) {
			return InteractionResult.SUCCESS;
		} else {
			player.openMenu(new SimpleMenuProvider((id, inventory, p) -> new CustomWorkbenchContainer(id, inventory, ContainerLevelAccess.create(worldIn, pos)), CONTAINER_NAME));
			player.awardStat(net.minecraft.stats.Stats.INTERACT_WITH_CRAFTING_TABLE);
			return InteractionResult.CONSUME;
		}
	}
}
