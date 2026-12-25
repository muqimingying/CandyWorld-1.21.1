package dev.candyworld.block.cottoncandy;

import dev.candyworld.CandyWorld;
import dev.candyworld.registry.ModBlocks;
import dev.candyworld.registry.ModWorld;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;

public class CottonCandySaplingBlock extends SaplingBlock {

	public CottonCandySaplingBlock(Properties properties) {
		super(new TreeGrower("cotton_candy", java.util.Optional.empty(), java.util.Optional.of(ModWorld.COTTON_CANDY_TREE), java.util.Optional.empty()), properties);
	}

	@Override
	protected boolean mayPlaceOn(BlockState state, BlockGetter worldIn, BlockPos pos) {
		return state.is(ModBlocks.CANDY_GRASS_BLOCK.get()) || state.is(ModBlocks.MILK_BROWNIE_BLOCK.get()) ||
				state.is(ModBlocks.CHOCOLATE_COVERED_WHITE_BROWNIE.get()) || state.is(ModBlocks.WHITE_BROWNIE_BLOCK.get()) ||
				state.is(ModBlocks.DARK_CANDY_GRASS.get()) || state.is(ModBlocks.DARK_BROWNIE_BLOCK.get()) ||
				super.mayPlaceOn(state, worldIn, pos);
	}

	/**
	 * Guard: the configured tree feature is provided by data pack JSON (phase 3); until it exists the sapling just refuses to grow.
	 */
	@Override
	public void advanceTree(ServerLevel level, BlockPos pos, BlockState state, RandomSource random) {
		ConfiguredFeature<?, ?> feature = level.registryAccess().registryOrThrow(Registries.CONFIGURED_FEATURE).get(ModWorld.COTTON_CANDY_TREE);
		if (feature == null) {
			CandyWorld.LOGGER.warn("Configured feature {} is missing; cotton candy sapling cannot grow yet", ModWorld.COTTON_CANDY_TREE.location());
			return;
		}
		super.advanceTree(level, pos, state, random);
	}
}
