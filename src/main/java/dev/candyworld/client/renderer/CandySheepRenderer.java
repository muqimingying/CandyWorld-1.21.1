package dev.candyworld.client.renderer;

import dev.candyworld.CandyWorld;
import dev.candyworld.client.ClientEntities;
import dev.candyworld.client.model.CandySheepModel;
import dev.candyworld.client.renderer.layers.LayerCandySheepWool;
import dev.candyworld.entity.CandySheepEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class CandySheepRenderer extends MobRenderer<CandySheepEntity, CandySheepModel> {
	private static final ResourceLocation SHEARED_SHEEP_TEXTURES = ResourceLocation.fromNamespaceAndPath(CandyWorld.MODID, "textures/entity/candy_sheep/candy_sheep.png");

	public CandySheepRenderer(EntityRendererProvider.Context context) {
		super(context, new CandySheepModel(context.bakeLayer(ClientEntities.CANDY_SHEEP)), 0.7F);
		this.addLayer(new LayerCandySheepWool(this, context.getModelSet()));
	}

	@Override
	public ResourceLocation getTextureLocation(CandySheepEntity sheep) {
		return SHEARED_SHEEP_TEXTURES;
	}
}
