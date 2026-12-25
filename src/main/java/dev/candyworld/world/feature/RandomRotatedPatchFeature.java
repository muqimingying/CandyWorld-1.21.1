package dev.candyworld.world.feature;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

/** Patch of blocks placed with a random horizontal facing (chocolate bars). */
public class RandomRotatedPatchFeature extends Feature<CandyPatchConfiguration> {
	public RandomRotatedPatchFeature() {
		super(CandyPatchConfiguration.CODEC);
	}

	@Override
	public boolean place(FeaturePlaceContext<CandyPatchConfiguration> context) {
		CandyPatchConfiguration config = context.config();
		WorldGenLevel level = context.level();
		RandomSource random = context.random();
		BlockPos pos = context.origin();
		BlockState state = config.stateProvider().getState(random, pos);
		BlockPos base = config.project() ? level.getHeightmapPos(Heightmap.Types.WORLD_SURFACE_WG, pos) : pos;
		int placed = 0;
		BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
		for (int i = 0; i < config.tries(); i++) {
			cursor.setWithOffset(base,
					random.nextInt(config.xzSpread() + 1) - random.nextInt(config.xzSpread() + 1),
					random.nextInt(config.ySpread() + 1) - random.nextInt(config.ySpread() + 1),
					random.nextInt(config.xzSpread() + 1) - random.nextInt(config.xzSpread() + 1));
			if (!level.ensureCanWrite(cursor)) { continue; }
			BlockPos below = cursor.below();
			if (isReplaceable(level, cursor, config.canReplace()) && state.canSurvive(level, cursor) && !level.isEmptyBlock(below)) {
				if (state.hasProperty(BlockStateProperties.HORIZONTAL_FACING)) {
					state = state.setValue(BlockStateProperties.HORIZONTAL_FACING, Direction.Plane.HORIZONTAL.getRandomDirection(random));
				}
				level.setBlock(cursor, state, 2);
				placed++;
			}
		}
		return placed > 0;
	}

	static boolean isReplaceable(WorldGenLevel level, BlockPos pos, boolean canReplace) {
		return level.isEmptyBlock(pos) || (canReplace && level.getBlockState(pos).canBeReplaced());
	}
}
