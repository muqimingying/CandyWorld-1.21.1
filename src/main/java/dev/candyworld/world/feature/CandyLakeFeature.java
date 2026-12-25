package dev.candyworld.world.feature;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.LakeFeature;
import dev.candyworld.registry.ModBlocks;
import dev.candyworld.registry.ModTags;

/** Vanilla lake, plus candy soil under the lake is turned into crystallized sugar. */
public class CandyLakeFeature extends LakeFeature {
	public CandyLakeFeature(Codec<Configuration> codec) {
		super(codec);
	}

	@Override
	public boolean place(FeaturePlaceContext<Configuration> context) {
		BlockPos origin = context.origin();
		boolean result = super.place(context);
		if (result) {
			WorldGenLevel level = context.level();
			BlockPos lakeBase = origin.below(4);
			BlockState sugar = ModBlocks.CRYSTALLIZED_SUGAR.get().defaultBlockState();
			for (int x = 0; x < 16; x++) {
				for (int z = 0; z < 16; z++) {
					BlockPos pos = lakeBase.offset(x, -1, z);
					if (level.getBlockState(pos).is(ModTags.CANDY_SOIL)) {
						level.setBlock(pos, sugar, 2);
					}
				}
			}
		}
		return result;
	}
}
