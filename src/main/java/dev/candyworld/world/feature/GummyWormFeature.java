package dev.candyworld.world.feature;

import com.mojang.serialization.MapCodec;
import dev.candyworld.enums.EnumGummy;
import dev.candyworld.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

/** Gummy worms: flat crawling worms, straight pillars or arcs of gummy worm blocks. */
public class GummyWormFeature extends Feature<NoneFeatureConfiguration> {
	public GummyWormFeature() {
		super(NoneFeatureConfiguration.CODEC);
	}

	@Override
	public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
		WorldGenLevel level = context.level();
		RandomSource random = context.random();
		BlockPos pos = level.getHeightmapPos(Heightmap.Types.WORLD_SURFACE_WG, context.origin());
		if (level.getBlockState(pos.below()).getBlock() instanceof dev.candyworld.block.gummy.GummyWormBlock) {
			return false;
		}
		BlockState state = switch (EnumGummy.random(random)) {
			case ORANGE -> ModBlocks.ORANGE_GUMMY_WORM_BLOCK.get().defaultBlockState();
			case YELLOW -> ModBlocks.YELLOW_GUMMY_WORM_BLOCK.get().defaultBlockState();
			case WHITE -> ModBlocks.WHITE_GUMMY_WORM_BLOCK.get().defaultBlockState();
			case GREEN -> ModBlocks.GREEN_GUMMY_WORM_BLOCK.get().defaultBlockState();
			default -> ModBlocks.RED_GUMMY_WORM_BLOCK.get().defaultBlockState();
		};
		return switch (random.nextInt(3)) {
			case 0 -> generateWormFlat(level, pos, random.nextInt(10) + 7, state, random);
			case 1 -> generateWormStraight(level, pos, random.nextInt(12) + 6, random.nextInt(4) + 3, state);
			default -> generateWormArc(level, pos, state, random);
		};
	}

	private boolean generateWormStraight(WorldGenLevel level, BlockPos pos, int below, int above, BlockState state) {
		for (int i = -below; i < above; i++) {
			level.setBlock(pos.above(i), state.setValue(BlockStateProperties.AXIS, Direction.Axis.Y), 2 | 16);
		}
		return true;
	}

	private boolean generateWormArc(WorldGenLevel level, BlockPos pos, BlockState state, RandomSource random) {
		int height = random.nextInt(2) + 2;
		int startDepth = random.nextInt(4) + 4;
		Direction direction = Direction.Plane.HORIZONTAL.getRandomDirection(random);
		state = state.setValue(BlockStateProperties.AXIS, Direction.Axis.Y);
		BlockPos cursor = pos.below(startDepth);
		for (int i = 0; i <= height + startDepth; i++) {
			cursor = cursor.above();
			level.setBlock(cursor, state, 2 | 16);
		}
		state = state.setValue(BlockStateProperties.AXIS, direction.getAxis());
		for (int i = 0; i <= 2 + random.nextInt(2); i++) {
			if (level.isAreaLoaded(cursor.relative(direction), 2)) {
				cursor = cursor.relative(direction);
				level.setBlock(cursor, state, 2 | 16);
			} else {
				break;
			}
		}
		state = state.setValue(BlockStateProperties.AXIS, Direction.Axis.Y);
		while (isAirOrLiquid(level, cursor.below())) {
			cursor = cursor.below();
			level.setBlock(cursor, state, 2 | 16);
		}
		for (int i = 0; i <= 4 + random.nextInt(4); i++) {
			cursor = cursor.below();
			level.setBlock(cursor, state, 2 | 16);
		}
		return true;
	}

	private boolean generateWormFlat(WorldGenLevel level, BlockPos pos, int length, BlockState state, RandomSource random) {
		BlockPos cursor = pos.above();
		Direction direction = Direction.Plane.HORIZONTAL.getRandomDirection(random);
		int lastTurnDir = 0;
		boolean hasTurned = false;
		for (int i = 0; i <= length; i++) {
			level.setBlock(cursor, state.setValue(BlockStateProperties.AXIS, direction.getAxis()), 2 | 16);
			if (hasTurned) {
				hasTurned = false;
			} else if (random.nextInt(3) == 0) {
				direction = direction.getClockWise();
				if (lastTurnDir == 1 || (lastTurnDir == 0 && random.nextBoolean())) {
					direction = direction.getClockWise().getClockWise();
					lastTurnDir = -1;
				} else {
					lastTurnDir = 1;
				}
				hasTurned = true;
			}
			if (!level.isAreaLoaded(cursor.relative(direction), 2)) {
				break;
			}
			while (isAirOrLiquid(level, cursor.below())) {
				cursor = cursor.below();
				level.setBlock(cursor, state.setValue(BlockStateProperties.AXIS, Direction.Axis.Y), 2 | 16);
				i++;
			}
			while (!isAirOrLiquid(level, cursor.relative(direction))) {
				cursor = cursor.above();
				if (!isAirOrLiquid(level, cursor)) {
					return true;
				}
				level.setBlock(cursor, state.setValue(BlockStateProperties.AXIS, Direction.Axis.Y), 2 | 16);
				i++;
			}
			cursor = cursor.relative(direction);
		}
		return true;
	}

	private boolean isAirOrLiquid(WorldGenLevel level, BlockPos pos) {
		return (level.isEmptyBlock(pos) && pos.getY() >= 0) || !level.getFluidState(pos).isEmpty();
	}
}
