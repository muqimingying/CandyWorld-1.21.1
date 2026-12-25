package dev.candyworld.world.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

import java.util.List;

/** Spikes of a given block hanging down from whitelisted surface blocks (sugar / chocolate spikes). */
public class SpikeFeature extends Feature<SpikeFeature.Config> {
	public SpikeFeature() {
		super(Config.CODEC);
	}

	public record Config(BlockStateProvider stateProvider, List<Block> whitelist, List<Block> blacklist, int chance,
	                     int minLength, int maxLength, boolean project) implements FeatureConfiguration {
		public static final Codec<Config> CODEC = RecordCodecBuilder.create(instance -> instance.group(
				BlockStateProvider.CODEC.fieldOf("state_provider").forGetter(Config::stateProvider),
				BuiltInRegistries.BLOCK.byNameCodec().listOf().fieldOf("whitelist").orElse(List.of()).forGetter(Config::whitelist),
				BuiltInRegistries.BLOCK.byNameCodec().listOf().fieldOf("blacklist").orElse(List.of()).forGetter(Config::blacklist),
				Codec.INT.fieldOf("chance").orElse(8).forGetter(Config::chance),
				Codec.INT.fieldOf("minLength").orElse(2).forGetter(Config::minLength),
				Codec.INT.fieldOf("maxLength").orElse(24).forGetter(Config::maxLength),
				Codec.BOOL.fieldOf("project").orElse(true).forGetter(Config::project)
		).apply(instance, Config::new));
	}

	@Override
	public boolean place(FeaturePlaceContext<Config> context) {
		Config config = context.config();
		WorldGenLevel level = context.level();
		RandomSource random = context.random();
		BlockState state = config.stateProvider().getState(random, context.origin());
		BlockPos center = config.project() ? level.getHeightmapPos(Heightmap.Types.WORLD_SURFACE_WG, context.origin()) : context.origin();
		BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
		// Only touch columns inside the chunk being generated; writing to neighbours would crash world generation.
		int minX = center.getX() & ~15;
		int minZ = center.getZ() & ~15;
		for (int i = 0; i < 16; i++) {
			for (int j = 0; j < 16; j++) {
				cursor.set(minX + i, center.getY(), minZ + j);
				int blocksToPlace = 0;
				for (int k = 0; k < 256 && level.getMinBuildHeight() < cursor.getY(); k++) {
					BlockState current = level.getBlockState(cursor);
					if (config.whitelist().contains(current.getBlock()) && random.nextInt(config.chance()) == 0) {
						blocksToPlace = random.nextInt(config.maxLength() + 1 - config.minLength()) + config.minLength();
					} else if (blocksToPlace > 0 && !config.whitelist().contains(current.getBlock()) && !config.blacklist().contains(current.getBlock())) {
						level.setBlock(cursor, state, 2);
						blocksToPlace--;
					}
					cursor.move(0, -1, 0);
				}
			}
		}
		return true;
	}
}
