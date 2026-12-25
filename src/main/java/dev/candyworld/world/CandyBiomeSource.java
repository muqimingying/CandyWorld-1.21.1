package dev.candyworld.world;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import dev.candyworld.CandyWorld;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.BiomeSource;
import net.minecraft.world.level.biome.Climate;

import java.util.List;
import java.util.stream.Stream;

/**
 * Port of the 1.17 {@code CandyBiomeProvider}. The old zoom-layer stack no longer exists, so the
 * three candy biomes are instead picked from a coarse climate value (temperature + humidity), which
 * keeps the look of large, roughly equal blobs that vary per world seed.
 * <p>
 * Biome order inside the JSON list must be: gummy_swamp, chocolate_forest, cotton_candy_plains.
 */
public class CandyBiomeSource extends BiomeSource {
	public static final MapCodec<CandyBiomeSource> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
			net.minecraft.core.RegistryCodecs.homogeneousList(Registries.BIOME).fieldOf("biomes").forGetter(source -> source.biomes)
	).apply(instance, CandyBiomeSource::new));

	private final HolderSet<Biome> biomes;

	public CandyBiomeSource(HolderSet<Biome> biomes) {
		this.biomes = biomes;
	}

	@Override
	protected MapCodec<? extends BiomeSource> codec() {
		return CODEC;
	}

	@Override
	protected Stream<Holder<Biome>> collectPossibleBiomes() {
		return this.biomes.stream();
	}

	@Override
	public Holder<Biome> getNoiseBiome(int x, int y, int z, Climate.Sampler sampler) {
		List<Holder<Biome>> list = this.biomes.stream().toList();
		if (list.isEmpty()) {
			throw new IllegalStateException("candyworld:biome_provider needs at least one biome");
		}
		if (list.size() == 1) {
			return list.get(0);
		}

		// Snap to 4-block cells, then add a deterministic per-cell jitter so borders are not perfectly straight.
		int cellX = x & ~3;
		int cellZ = z & ~3;
		Climate.TargetPoint point = sampler.sample(cellX, 0, cellZ);
		RandomSource random = RandomSource.create(net.minecraft.util.Mth.getSeed(cellX, 0, cellZ));
		double value = point.temperature() * 1.4D + point.humidity() * 0.8D + (random.nextDouble() - 0.5D) * 0.3D;

		int index;
		if (value < -0.35D) {
			index = 0;            // cool / dry  -> gummy swamp
		} else if (value < 0.35D) {
			index = 1;            // in between   -> chocolate forest
		} else {
			index = 2;            // warm / wet  -> cotton candy plains
		}
		if (index >= list.size()) {
			index = list.size() - 1;
		}
		return list.get(index);
	}

	public static ResourceKey<Biome> key(String name) {
		return ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(CandyWorld.MODID, name));
	}

	public static Holder<Biome> biome(HolderGetter<Biome> getter, ResourceKey<Biome> key) {
		return getter.getOrThrow(key);
	}
}
