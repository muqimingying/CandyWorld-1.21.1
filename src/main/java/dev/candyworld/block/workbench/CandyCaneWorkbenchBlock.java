package dev.candyworld.block.workbench;

import dev.candyworld.block.StackableBlock;
import dev.candyworld.interfaces.IWorkbenchBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class CandyCaneWorkbenchBlock extends StackableBlock implements IWorkbenchBlock {

	public CandyCaneWorkbenchBlock(Properties properties) {
		super(properties, false, false);
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
		return WorkbenchUtil.openWorkbench(level, pos, player);
	}
}
