package dev.candyworld.block.workbench;

import dev.candyworld.interfaces.IWorkbenchBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class GummyWorkbenchBlock extends dev.candyworld.block.gummy.BaseGummyBlock implements IWorkbenchBlock {

	public GummyWorkbenchBlock(Properties properties) {
		super(properties);
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
		return WorkbenchUtil.openWorkbench(level, pos, player);
	}
}
