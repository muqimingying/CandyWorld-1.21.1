package dev.candyworld.config;

import net.neoforged.neoforge.common.ModConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

public class CandyConfig {
	public static class Common {
		public final ModConfigSpec.BooleanValue disableTeleporter;

		public final ModConfigSpec.IntValue weightCottonCandyPlains;
		public final ModConfigSpec.IntValue weightChocolateForest;
		public final ModConfigSpec.IntValue weightGummySwamp;

		public final ModConfigSpec.IntValue weightCottonCandySheep;
		public final ModConfigSpec.IntValue weightEasterChicken;
		public final ModConfigSpec.IntValue weightGummyMouse;
		public final ModConfigSpec.IntValue weightGummyBear;
		public final ModConfigSpec.BooleanValue preventModdedMobSpawn;

		public final ModConfigSpec.BooleanValue recursiveTreeTrunks;
		public final ModConfigSpec.BooleanValue stackableTreeTrunks;

		Common(ModConfigSpec.Builder builder) {
			builder.comment("Dimension settings")
					.push("Dimension");

			disableTeleporter = builder
					.comment("Setting this to true will prevent players from teleporting to the dimension")
					.define("disableTeleporter", false);

			builder.pop();
			builder.comment("Biome settings")
					.push("Biome");

			weightCottonCandyPlains = builder
					.comment("Unused in 1.21.1: candy biomes only generate in the Candy World dimension (overworld biome injection is not available on NeoForge 21.1)")
					.defineInRange("weightCottonCandyPlains", 1, 0, Integer.MAX_VALUE);

			weightChocolateForest = builder
					.comment("Unused in 1.21.1: candy biomes only generate in the Candy World dimension (overworld biome injection is not available on NeoForge 21.1)")
					.defineInRange("weightChocolateForest", 1, 0, Integer.MAX_VALUE);

			weightGummySwamp = builder
					.comment("Unused in 1.21.1: candy biomes only generate in the Candy World dimension (overworld biome injection is not available on NeoForge 21.1)")
					.defineInRange("weightGummySwamp", 1, 0, Integer.MAX_VALUE);

			builder.pop();
			builder.comment("Mob settings")
					.push("Mobs");

			weightCottonCandySheep = builder
					.comment("Unused in 1.21.1: spawn weights live in the biome data files (data/candyworld/worldgen/biome)")
					.defineInRange("weightCottonCandySheep", 140, 1, Integer.MAX_VALUE);

			weightEasterChicken = builder
					.comment("Unused in 1.21.1: spawn weights live in the biome data files (data/candyworld/worldgen/biome)")
					.defineInRange("weightEasterChicken", 140, 1, Integer.MAX_VALUE);

			weightGummyMouse = builder
					.comment("Unused in 1.21.1: spawn weights live in the biome data files (data/candyworld/worldgen/biome)")
					.defineInRange("weightGummyMouse", 140, 1, Integer.MAX_VALUE);

			weightGummyBear = builder
					.comment("Unused in 1.21.1: spawn weights live in the biome data files (data/candyworld/worldgen/biome)")
					.defineInRange("weightGummyBear", 110, 1, Integer.MAX_VALUE);

			preventModdedMobSpawn = builder
					.comment("Unused in 1.21.1: the Candy World biome data files already only list Candy World creatures")
					.define("preventModdedMobSpawn", false);

			builder.pop();
			builder.comment("General settings")
					.push("General");

			recursiveTreeTrunks = builder
					.comment("Setting this to true will make tree trunks take longer to mine the higher they are")
					.define("recursiveTreeTrunks", false);

			stackableTreeTrunks = builder
					.comment("Setting this to false will make tree trunk blocks behave like normal blocks")
					.define("stackableTreeTrunks", true);

			builder.pop();
		}
	}

	public static final ModConfigSpec commonSpec;
	public static final Common COMMON;

	static {
		final Pair<Common, ModConfigSpec> specPair = new ModConfigSpec.Builder().configure(Common::new);
		commonSpec = specPair.getRight();
		COMMON = specPair.getLeft();
	}
}
