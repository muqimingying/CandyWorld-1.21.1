package dev.candyworld.world.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

/**
 * Replacement for the 1.17 {@code RandomPatchConfiguration}, which carried a state provider and block
 * placer. Adds a column height so the same config can serve both the rotated patch and the candy cane.
 */
public record CandyPatchConfiguration(BlockStateProvider stateProvider, int tries, int xzSpread, int ySpread,
                                      boolean canReplace, boolean project, IntProvider columnHeight) implements FeatureConfiguration {
	public static final Codec<CandyPatchConfiguration> CODEC = RecordCodecBuilder.create(instance -> instance.group(
			BlockStateProvider.CODEC.fieldOf("state_provider").forGetter(CandyPatchConfiguration::stateProvider),
			ExtraCodecs.POSITIVE_INT.fieldOf("tries").orElse(10).forGetter(CandyPatchConfiguration::tries),
			ExtraCodecs.NON_NEGATIVE_INT.fieldOf("xz_spread").orElse(7).forGetter(CandyPatchConfiguration::xzSpread),
			ExtraCodecs.NON_NEGATIVE_INT.fieldOf("y_spread").orElse(3).forGetter(CandyPatchConfiguration::ySpread),
			Codec.BOOL.fieldOf("can_replace").orElse(false).forGetter(CandyPatchConfiguration::canReplace),
			Codec.BOOL.fieldOf("project").orElse(true).forGetter(CandyPatchConfiguration::project),
			IntProvider.codec(1, 32).fieldOf("column_height").orElse(UniformInt.of(1, 1)).forGetter(CandyPatchConfiguration::columnHeight)
	).apply(instance, CandyPatchConfiguration::new));
}
