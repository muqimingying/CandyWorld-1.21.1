package dev.candyworld.client.renderer;

import dev.candyworld.CandyWorld;
import dev.candyworld.client.ClientEntities;
import dev.candyworld.client.model.GummyMouseModel;
import dev.candyworld.client.renderer.layers.LayerMouseGummy;
import dev.candyworld.entity.GummyMouseEntity;
import dev.candyworld.enums.EnumGummy;
import net.minecraft.Util;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

import java.util.EnumMap;
import java.util.Map;

public class GummyMouseRenderer extends MobRenderer<GummyMouseEntity, GummyMouseModel> {
	private static final Map<EnumGummy, ResourceLocation> GUMMY_MOUSE_TEXTURES = Util.make(new EnumMap<>(EnumGummy.class), map -> {
		map.put(EnumGummy.RED, loc("red_gummy_mouse"));
		map.put(EnumGummy.ORANGE, loc("orange_gummy_mouse"));
		map.put(EnumGummy.YELLOW, loc("yellow_gummy_mouse"));
		map.put(EnumGummy.WHITE, loc("white_gummy_mouse"));
		map.put(EnumGummy.GREEN, loc("green_gummy_mouse"));
	});

	private static ResourceLocation loc(String name) {
		return ResourceLocation.fromNamespaceAndPath(CandyWorld.MODID, "textures/entity/gummy_mouse/" + name + ".png");
	}

	public GummyMouseRenderer(EntityRendererProvider.Context context) {
		super(context, new GummyMouseModel(context.bakeLayer(ClientEntities.GUMMY_MOUSE)), 0.25F);
		this.addLayer(new LayerMouseGummy(this, context.getModelSet()));
	}

	@Override
	public ResourceLocation getTextureLocation(GummyMouseEntity entity) {
		return GUMMY_MOUSE_TEXTURES.getOrDefault(entity.getColor(), GUMMY_MOUSE_TEXTURES.get(EnumGummy.RED));
	}
}
