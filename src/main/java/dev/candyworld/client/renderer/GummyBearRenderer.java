package dev.candyworld.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.candyworld.CandyWorld;
import dev.candyworld.client.ClientEntities;
import dev.candyworld.client.model.GummyBearModel;
import dev.candyworld.entity.GummyBearEntity;
import net.minecraft.Util;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import dev.candyworld.enums.EnumGummy;

import java.util.EnumMap;
import java.util.Map;

public class GummyBearRenderer extends MobRenderer<GummyBearEntity, GummyBearModel> {
	private static final Map<EnumGummy, ResourceLocation> GUMMY_BEAR_TEXTURES = Util.make(new EnumMap<>(EnumGummy.class), map -> {
		map.put(EnumGummy.RED, loc("red_gummy_bear"));
		map.put(EnumGummy.ORANGE, loc("orange_gummy_bear"));
		map.put(EnumGummy.YELLOW, loc("yellow_gummy_bear"));
		map.put(EnumGummy.WHITE, loc("white_gummy_bear"));
		map.put(EnumGummy.GREEN, loc("green_gummy_bear"));
	});

	private static ResourceLocation loc(String name) {
		return ResourceLocation.fromNamespaceAndPath(CandyWorld.MODID, "textures/entity/gummy_bear/" + name + ".png");
	}

	public GummyBearRenderer(EntityRendererProvider.Context context) {
		super(context, new GummyBearModel(context.bakeLayer(ClientEntities.GUMMY_BEAR)), 0.7F);
	}

	@Override
	public ResourceLocation getTextureLocation(GummyBearEntity entity) {
		return GUMMY_BEAR_TEXTURES.getOrDefault(entity.getColor(), GUMMY_BEAR_TEXTURES.get(EnumGummy.RED));
	}

	@Override
	protected void scale(GummyBearEntity bear, PoseStack poseStack, float partialTick) {
		poseStack.scale(1.2F, 1.2F, 1.2F);
	}
}
