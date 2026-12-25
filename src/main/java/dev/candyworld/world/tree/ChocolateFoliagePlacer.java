package dev.candyworld.world.tree;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.LevelSimulatedReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import dev.candyworld.block.chocolate.ChocolateLeavesBlock;
import dev.candyworld.registry.ModWorld;

/** Cone-shaped chocolate foliage (upstream shape and corner rule kept as-is). */
public class ChocolateFoliagePlacer extends FoliagePlacer {
	public static final MapCodec<ChocolateFoliagePlacer> CODEC = RecordCodecBuilder.mapCodec(instance -> foliagePlacerParts(instance)
			.and(IntProvider.codec(0, 24).fieldOf("trunk_height").forGetter(placer -> placer.trunkHeight))
			.apply(instance, ChocolateFoliagePlacer::new));
	private final IntProvider trunkHeight;

	public ChocolateFoliagePlacer(IntProvider radius, IntProvider offset, IntProvider height) {
		super(radius, offset);
		this.trunkHeight = height;
	}

	@Override
	protected FoliagePlacerType<?> type() {
		return ModWorld.CHOCOLATE_FOLIAGE_PLACER.get();
	}

	@Override
	public int foliageHeight(RandomSource random, int treeHeight, TreeConfiguration config) {
		return Math.max(4, treeHeight - this.trunkHeight.sample(random));
	}

	@Override
	protected boolean shouldSkipLocation(RandomSource random, int x, int y, int z, int range, boolean large) {
		return Math.abs(x) != range || Math.abs(z) != range || random.nextInt(2) != 0 && y != 0;
	}

	@Override
	protected void createFoliage(LevelSimulatedReader level, FoliageSetter setter, RandomSource random, TreeConfiguration config,
	                              int maxFreeTreeHeight, FoliageAttachment attachment, int height, int radius, int offset) {
		BlockPos pos = attachment.pos();
		BlockState leafState = config.foliageProvider.getState(random, pos);
		BlockState trunkState = config.trunkProvider.getState(random, pos);
		int top = 3;
		BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
		for (int y = pos.getY() - 3 + top; y <= pos.getY() + top; y++) {
			int rel = y - (pos.getY() + top);
			int r = 1 - rel / 2;
			for (int x = pos.getX() - r; x <= pos.getX() + r; x++) {
				int dx = x - pos.getX();
				for (int z = pos.getZ() - r; z <= pos.getZ() + r; z++) {
					int dz = z - pos.getZ();
					if (shouldSkipLocation(random, dx, r, dz, rel, false)) {
						cursor.set(x, y, z);
						if (isAirOrLeaves(level, cursor)) {
							setter.set(cursor, leafState);
						}
					}
				}
			}
		}
		for (int i = 0; i < top; i++) {
			place(level, setter, pos.above(i), trunkState);
		}
	}

	private void place(LevelSimulatedReader level, FoliageSetter setter, BlockPos pos, BlockState state) {
		if (isAirOrLeaves(level, pos)) {
			setter.set(pos, state);
		}
	}

	public boolean isAirOrLeaves(LevelSimulatedReader level, BlockPos pos) {
		return level.isStateAtPosition(pos, state -> state.isAir() || state.getBlock() instanceof ChocolateLeavesBlock);
	}
}
