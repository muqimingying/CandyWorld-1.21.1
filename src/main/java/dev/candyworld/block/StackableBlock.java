package dev.candyworld.block;

import dev.candyworld.config.CandyConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class StackableBlock extends Block {
	private final boolean checkStackableConfig;
	private final boolean checkRecursiveConfig;

	public StackableBlock(Properties properties, boolean checkStackableConfig, boolean checkRecursiveConfig) {
		super(properties);
		this.checkStackableConfig = checkStackableConfig;
		this.checkRecursiveConfig = checkRecursiveConfig;
	}

	public StackableBlock(Properties properties) {
		this(properties, true, true);
	}

	@Override
	public void neighborChanged(BlockState state, Level worldIn, BlockPos pos, Block blockIn, BlockPos fromPos, boolean isMoving) {
		if (!this.canSurvive(state, worldIn, pos)) {
			worldIn.destroyBlock(pos, true);
		}
		super.neighborChanged(state, worldIn, pos, blockIn, fromPos, isMoving);
	}

	@Override
	public BlockState updateShape(BlockState stateIn, Direction facing, BlockState facingState, LevelAccessor worldIn, BlockPos currentPos, BlockPos facingPos) {
		if (!stateIn.canSurvive(worldIn, currentPos)) {
			return Blocks.AIR.defaultBlockState();
		} else {
			return super.updateShape(stateIn, facing, facingState, worldIn, currentPos, facingPos);
		}
	}

	@Override
	public boolean canSurvive(BlockState state, LevelReader worldIn, BlockPos pos) {
		if (checkStackableConfig) {
			if (!CandyConfig.COMMON.stackableTreeTrunks.get()) {
				return super.canSurvive(state, worldIn, pos);
			}
			return worldIn.getBlockState(pos.below()).isFaceSturdy(worldIn, pos.below(), Direction.UP) || worldIn.getBlockState(pos.below()).getBlock() instanceof StackableBlock;
		} else {
			return super.canSurvive(state, worldIn, pos);
		}
	}

	@Override
	protected float getDestroyProgress(BlockState state, Player player, BlockGetter worldIn, BlockPos pos) {
		float hardness = super.getDestroyProgress(state, player, worldIn, pos);
		if (checkRecursiveConfig) {
			if (!CandyConfig.COMMON.recursiveTreeTrunks.get()) {
				return hardness;
			}
			if (worldIn.getBlockState(pos.above()).getBlock().getClass().isInstance(this)) {
				return hardness + hardness;
			}
		}
		return hardness;
	}
}
