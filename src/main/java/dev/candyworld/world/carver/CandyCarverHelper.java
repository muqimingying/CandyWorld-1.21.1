package dev.candyworld.world.carver;

import dev.candyworld.block.fluid.ModFluids;
import dev.candyworld.registry.ModBlocks;
import dev.candyworld.registry.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Aquifer;
import net.minecraft.world.level.levelgen.carver.CarverConfiguration;
import net.minecraft.world.level.levelgen.carver.CarvingContext;
import net.minecraft.world.level.chunk.CarvingMask;
import net.minecraft.world.level.levelgen.carver.WorldCarver;
import org.apache.commons.lang3.mutable.MutableBoolean;

import java.util.function.Function;

/**
 * Shared behaviour of the two candy carvers ({@link CandyCavesCarver}, {@link CandyCanyonCarver}):
 * candy blocks are carved too, the floor below a carved candy-grass surface is restored, and
 * everything at or below the lava level becomes liquid candy instead of lava.
 */
final class CandyCarverHelper {
	private CandyCarverHelper() {
	}

	static boolean canReplaceBlock(CarverConfiguration config, BlockState state) {
		return state.is(config.replaceable);
	}

	/** Same as {@link WorldCarver#carveBlock} but with candy grass handling and candy fluid. */
	static <C extends CarverConfiguration> boolean carveBlock(CarvingContext context, C config, ChunkAccess chunk,
	                                                         Function<BlockPos, Holder<Biome>> biomeGetter, BlockPos.MutableBlockPos pos,
	                                                         BlockPos.MutableBlockPos checkPos, Aquifer aquifer, MutableBoolean reachedSurface) {
		BlockState state = chunk.getBlockState(pos);
		if (state.is(Blocks.GRASS_BLOCK) || state.is(Blocks.MYCELIUM) || state.is(ModTags.COVERED_BROWNIE) || state.is(ModBlocks.CANDY_GRASS_BLOCK.get())) {
			reachedSurface.setTrue();
		}
		if (!canReplaceBlock(config, state) && !isDebug(config)) {
			return false;
		}
		BlockState carveState = getCarveState(context, config, pos, aquifer);
		if (carveState == null) {
			return false;
		}
		chunk.setBlockState(pos, carveState, false);
		if (aquifer.shouldScheduleFluidUpdate() && !carveState.getFluidState().isEmpty()) {
			chunk.markPosForPostprocessing(pos);
		}
		if (reachedSurface.isTrue()) {
			checkPos.setWithOffset(pos, Direction.DOWN);
			BlockState below = chunk.getBlockState(checkPos);
			if (below.is(Blocks.DIRT) || below.is(ModTags.BROWNIE)) {
				// In 1.17 this used the biome's surface-builder config; the surface rule now supplies the top material.
				BlockState top = context.topMaterial(biomeGetter, chunk, checkPos, !carveState.getFluidState().isEmpty())
						.orElse(ModBlocks.CANDY_GRASS_BLOCK.get().defaultBlockState());
				chunk.setBlockState(checkPos, top, false);
				if (!top.getFluidState().isEmpty()) {
					chunk.markPosForPostprocessing(checkPos);
				}
			}
		}
		return true;
	}

	static <C extends CarverConfiguration> BlockState getCarveState(CarvingContext context, C config, BlockPos pos, Aquifer aquifer) {
		if (pos.getY() <= config.lavaLevel.resolveY(context)) {
			return isDebug(config) ? config.debugSettings.getLavaState() : ModFluids.LIQUID_CANDY_SOURCE.get().defaultFluidState().createLegacyBlock();
		}
		BlockState state = aquifer.computeSubstance(new net.minecraft.world.level.levelgen.DensityFunction.SinglePointContext(pos.getX(), pos.getY(), pos.getZ()), 0.0D);
		if (state == null) {
			return isDebug(config) ? config.debugSettings.getAirState() : net.minecraft.world.level.block.Blocks.AIR.defaultBlockState();
		}
		return isDebug(config) ? config.debugSettings.getBarrierState() : state;
	}

	private static boolean isDebug(CarverConfiguration config) {
		return config.debugSettings.isDebugMode();
	}

}
