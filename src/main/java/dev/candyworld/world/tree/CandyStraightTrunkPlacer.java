package dev.candyworld.world.tree;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;
import dev.candyworld.registry.ModTags;
import dev.candyworld.registry.ModWorld;

import java.util.List;
import java.util.function.BiConsumer;

/** Straight trunk whose soil check accepts candy soil blocks as valid ground. */
public class CandyStraightTrunkPlacer extends TrunkPlacer {
	public static final MapCodec<CandyStraightTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec(instance ->
			trunkPlacerParts(instance).apply(instance, CandyStraightTrunkPlacer::new));

	public CandyStraightTrunkPlacer(int baseHeight, int heightRandA, int heightRandB) {
		super(baseHeight, heightRandA, heightRandB);
	}

	@Override
	protected TrunkPlacerType<?> type() {
		return ModWorld.CANDY_STRAIGHT_TRUNK_PLACER.get();
	}

	@Override
	public List<FoliagePlacer.FoliageAttachment> placeTrunk(LevelSimulatedReader level, BiConsumer<BlockPos, BlockState> setter, RandomSource random,
	                                          int height, BlockPos pos, TreeConfiguration config) {
		setSoilAt(level, setter, random, pos.below(), config);
		for (int i = 0; i < height; i++) {
			placeLog(level, setter, random, pos.above(i), config);
		}
		return List.of(new FoliagePlacer.FoliageAttachment(pos.above(height), 0, false));
	}

	private void setSoilAt(LevelSimulatedReader level, BiConsumer<BlockPos, BlockState> setter, RandomSource random, BlockPos pos, TreeConfiguration config) {
		if (config.forceDirt || !isCandySoil(level, pos)) {
			setter.accept(pos, config.dirtProvider.getState(random, pos));
		}
	}

	private boolean isCandySoil(LevelSimulatedReader level, BlockPos pos) {
		return level.isStateAtPosition(pos, state -> state.is(ModTags.CANDY_SOIL));
	}
}
