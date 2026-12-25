package dev.candyworld.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.state.BlockState;

public class SugarSandBlock extends FallingBlock {

	public SugarSandBlock(Properties properties) {
		super(properties);
	}

	@Override
	protected MapCodec<? extends FallingBlock> codec() {
		return simpleCodec(SugarSandBlock::new);
	}

	@Override
	public int getDustColor(BlockState state, BlockGetter reader, BlockPos pos) {
		return ~0xa6b6bf;
	}
}
