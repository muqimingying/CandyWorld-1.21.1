package dev.candyworld.block.workbench;

import dev.candyworld.interfaces.IWorkbenchBlock;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.CraftingMenu;

public class CustomWorkbenchContainer extends CraftingMenu {

	private final ContainerLevelAccess access;

	public CustomWorkbenchContainer(int id, net.minecraft.world.entity.player.Inventory playerInventory, ContainerLevelAccess worldPosCallable) {
		super(id, playerInventory, worldPosCallable);
		this.access = worldPosCallable;
	}

	@Override
	public boolean stillValid(Player playerIn) {
		return isWithinUsableDistance(this.access, playerIn);
	}

	private boolean isWithinUsableDistance(ContainerLevelAccess worldPos, Player playerIn) {
		return worldPos.evaluate((world, pos) -> !(world.getBlockState(pos).getBlock() instanceof IWorkbenchBlock) ? false
				: playerIn.distanceToSqr(pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D) <= 64.0D, true);
	}
}
