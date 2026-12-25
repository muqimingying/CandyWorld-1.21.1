package dev.candyworld.world.carver;

import com.google.common.collect.ImmutableSet;
import dev.candyworld.block.fluid.ModFluids;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Aquifer;
import net.minecraft.world.level.levelgen.carver.CaveCarverConfiguration;
import net.minecraft.world.level.levelgen.carver.CaveWorldCarver;
import net.minecraft.world.level.levelgen.carver.CarvingContext;
import net.minecraft.world.level.chunk.CarvingMask;
import org.apache.commons.lang3.mutable.MutableBoolean;

import java.util.function.Function;

/** Vanilla cave carver that carves candy blocks and fills its bottom with liquid candy. */
public class CandyCavesCarver extends CaveWorldCarver {
	public CandyCavesCarver() {
		super(CaveCarverConfiguration.CODEC);
		this.liquids = ImmutableSet.of(net.minecraft.world.level.material.Fluids.WATER,
				ModFluids.LIQUID_CANDY_SOURCE.get(), ModFluids.LIQUID_CHOCOLATE_SOURCE.get());
	}

	@Override
	protected boolean carveBlock(CarvingContext context, CaveCarverConfiguration config, ChunkAccess chunk,
	                              Function<BlockPos, Holder<Biome>> biomeGetter, CarvingMask carvingMask, BlockPos.MutableBlockPos pos,
	                              BlockPos.MutableBlockPos checkPos, Aquifer aquifer, MutableBoolean reachedSurface) {
		return CandyCarverHelper.carveBlock(context, config, chunk, biomeGetter, pos, checkPos, aquifer, reachedSurface);
	}
}
