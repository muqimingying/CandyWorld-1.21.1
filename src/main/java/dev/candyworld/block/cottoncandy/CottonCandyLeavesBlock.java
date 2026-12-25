package dev.candyworld.block.cottoncandy;

import dev.candyworld.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;

public class CottonCandyLeavesBlock extends LeavesBlock {

	public CottonCandyLeavesBlock(Properties properties) {
		super(properties);
		this.registerDefaultState(this.stateDefinition.any().setValue(DISTANCE, 7).setValue(PERSISTENT, false));
	}

	@Override
	protected void tick(BlockState state, ServerLevel world, BlockPos pos, RandomSource random) {
		world.setBlock(pos, updateDistance(state, world, pos), 3);
	}

	@Override
	protected BlockState updateShape(BlockState state, Direction direction, BlockState state2, LevelAccessor world, BlockPos pos, BlockPos pos2) {
		int i = getDistanceAt(state2) + 1;
		if (i != 1 || state.getValue(DISTANCE) != i) {
			world.scheduleTick(pos, this, 1);
		}
		return state;
	}

	private static BlockState updateDistance(BlockState state, LevelAccessor world, BlockPos pos) {
		int i = 7;
		BlockPos.MutableBlockPos mutable = new BlockPos.MutableBlockPos();

		for (Direction direction : Direction.values()) {
			mutable.setWithOffset(pos, direction);
			i = Math.min(i, getDistanceAt(world.getBlockState(mutable)) + 1);
			if (i == 1) {
				break;
			}
		}

		return state.setValue(DISTANCE, i);
	}

	private static int getDistanceAt(BlockState state) {
		if (state.is(ModBlocks.WHITE_CANDY_CANE_BLOCK.get())) {
			return 0;
		} else {
			return state.getBlock() instanceof CottonCandyLeavesBlock ? state.getValue(DISTANCE) : 7;
		}
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		return updateDistance(this.defaultBlockState().setValue(PERSISTENT, true), context.getLevel(), context.getClickedPos());
	}
}
