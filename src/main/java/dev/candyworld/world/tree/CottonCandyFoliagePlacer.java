package dev.candyworld.world.tree;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import dev.candyworld.registry.ModBlocks;
import dev.candyworld.registry.ModWorld;

/** Eight hand-shaped leaf layers around the trunk top (cotton candy tree). */
public class CottonCandyFoliagePlacer extends FoliagePlacer {
	public static final MapCodec<CottonCandyFoliagePlacer> CODEC = RecordCodecBuilder.mapCodec(instance -> foliagePlacerParts(instance)
			.and(IntProvider.codec(0, 24).fieldOf("trunk_height").forGetter(placer -> placer.trunkHeight))
			.apply(instance, CottonCandyFoliagePlacer::new));
	private final IntProvider trunkHeight;

	public CottonCandyFoliagePlacer(IntProvider radius, IntProvider offset, IntProvider height) {
		super(radius, offset);
		this.trunkHeight = height;
	}

	@Override
	protected FoliagePlacerType<?> type() {
		return ModWorld.COTTON_CANDY_FOLIAGE_PLACER.get();
	}

	@Override
	public int foliageHeight(RandomSource random, int treeHeight, TreeConfiguration config) {
		return Math.max(4, treeHeight - this.trunkHeight.sample(random));
	}

	@Override
	protected boolean shouldSkipLocation(RandomSource random, int x, int y, int z, int range, boolean large) {
		return x == range && z == range && (random.nextInt(2) == 0 || y == 0);
	}

	@Override
	protected void createFoliage(LevelSimulatedReader level, FoliageSetter setter, RandomSource random, TreeConfiguration config,
	                              int maxFreeTreeHeight, FoliageAttachment attachment, int height, int radius, int offset) {
		BlockPos pos = attachment.pos();
		BlockState leafState = config.foliageProvider.getState(random, pos);
		BlockState trunkState = config.trunkProvider.getState(random, pos);
		int y = -2;
		placeLayer1(level, setter, pos.above(y++), leafState);
		placeLayer2(level, setter, pos.above(y++), leafState);
		placeLayer3(level, setter, pos.above(y++), leafState);
		placeLayer4(level, setter, pos.above(y++), leafState);
		placeLayer4(level, setter, pos.above(y++), leafState);
		placeLayer3(level, setter, pos.above(y++), leafState);
		placeLayer2(level, setter, pos.above(y++), leafState);
		placeLayer1(level, setter, pos.above(y), leafState);
		for (int i = 0; i < 5; i++) {
			place(level, setter, pos.above(i), trunkState);
		}
	}

	private void placeLayer1(LevelSimulatedReader level, FoliageSetter setter, BlockPos pos, BlockState leaf) {
		for (int x = -1; x <= 1; x++) {
			for (int z = -1; z <= 1; z++) {
				place(level, setter, pos.offset(x, 0, z), leaf);
			}
		}
	}

	private void placeLayer2(LevelSimulatedReader level, FoliageSetter setter, BlockPos pos, BlockState leaf) {
		placeLayerSquare(level, setter, pos, leaf);
		for (int x = -2; x <= 2; x += 4) {
			for (int z = -2; z <= 2; z += 4) {
				place(level, setter, pos.offset(x, 0, z), Blocks.AIR.defaultBlockState());
			}
		}
	}

	private void placeLayer3(LevelSimulatedReader level, FoliageSetter setter, BlockPos pos, BlockState leaf) {
		placeLayerSquare(level, setter, pos, leaf);
		place(level, setter, pos.offset(3, 0, 0), leaf);
		place(level, setter, pos.offset(-3, 0, 0), leaf);
		place(level, setter, pos.offset(0, 0, 3), leaf);
		place(level, setter, pos.offset(0, 0, -3), leaf);
	}

	private void placeLayer4(LevelSimulatedReader level, FoliageSetter setter, BlockPos pos, BlockState leaf) {
		placeLayerSquare(level, setter, pos, leaf);
		for (int i = -1; i <= 1; i++) {
			place(level, setter, pos.offset(i, 0, 3), leaf);
			place(level, setter, pos.offset(i, 0, -3), leaf);
			place(level, setter, pos.offset(3, 0, i), leaf);
			place(level, setter, pos.offset(-3, 0, i), leaf);
		}
	}

	private void placeLayerSquare(LevelSimulatedReader level, FoliageSetter setter, BlockPos pos, BlockState leaf) {
		for (int x = -2; x <= 2; x++) {
			for (int z = -2; z <= 2; z++) {
				place(level, setter, pos.offset(x, 0, z), leaf);
			}
		}
	}

	private void place(LevelSimulatedReader level, FoliageSetter setter, BlockPos pos, BlockState state) {
		if (isAirOrLeaves(level, pos)) {
			setter.set(pos, state);
		}
	}

	public boolean isAirOrLeaves(LevelSimulatedReader level, BlockPos pos) {
		return level.isStateAtPosition(pos, state -> state.isAir() || state.is(ModBlocks.COTTON_CANDY_LEAVES.get()));
	}
}
