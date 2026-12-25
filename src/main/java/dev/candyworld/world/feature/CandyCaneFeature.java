package dev.candyworld.world.feature;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

/** Candy cane columns that only generate below {@code sea level - 2}; columns grow downwards from the chosen spot. */
public class CandyCaneFeature extends Feature<CandyPatchConfiguration> {
	public CandyCaneFeature() {
		super(CandyPatchConfiguration.CODEC);
	}

	@Override
	public boolean place(FeaturePlaceContext<CandyPatchConfiguration> context) {
		CandyPatchConfiguration config = context.config();
		WorldGenLevel level = context.level();
		RandomSource random = context.random();
		BlockPos origin = context.origin();
		BlockState state = config.stateProvider().getState(random, origin);
		BlockPos base = config.project() ? level.getHeightmapPos(Heightmap.Types.WORLD_SURFACE_WG, origin) : origin;
		int limit = context.chunkGenerator().getSeaLevel() - 2;
		int placed = 0;
		BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
		for (int i = 0; i < config.tries(); i++) {
			int yOffset = 0;
			if (base.getY() > limit) {
				BlockPos cursorDown = base;
				boolean found = false;
				for (int offset = 0; offset < base.getY() - level.getMinBuildHeight(); offset++) {
					cursorDown = cursorDown.below();
					if (state.canSurvive(level, cursorDown) && cursorDown.getY() < limit) {
						yOffset = offset;
						found = true;
						break;
					}
				}
				if (!found) {
					return false;
				}
			}
			cursor.setWithOffset(base,
					random.nextInt(config.xzSpread() + 1) - random.nextInt(config.xzSpread() + 1),
					-yOffset,
					random.nextInt(config.xzSpread() + 1) - random.nextInt(config.xzSpread() + 1));
			if (!level.ensureCanWrite(cursor)) { continue; }
			if (RandomRotatedPatchFeature.isReplaceable(level, cursor, config.canReplace()) && state.canSurvive(level, cursor)) {
				int height = config.columnHeight().sample(random);
				for (int h = 0; h < height; h++) {
					BlockPos target = cursor.below(h);
					if (!RandomRotatedPatchFeature.isReplaceable(level, target, config.canReplace()) || !state.canSurvive(level, target)) {
						break;
					}
					level.setBlock(target, state, 2);
				}
				placed++;
			}
		}
		return placed > 0;
	}
}
