package dev.candyworld.world.feature;

import com.mojang.serialization.Codec;
import dev.candyworld.registry.ModDimension;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.OreFeature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;

/** Ore feature that only generates in the candy world (teleport ore). */
public class TeleportOreFeature extends OreFeature {
	public TeleportOreFeature(Codec<OreConfiguration> codec) {
		super(codec);
	}

	@Override
	public boolean place(FeaturePlaceContext<OreConfiguration> context) {
		if (context.level().getLevel().dimension().equals(ModDimension.CANDY_WORLD)) {
			return super.place(context);
		}
		return false;
	}
}
