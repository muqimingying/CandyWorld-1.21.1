package dev.candyworld.client.renderer;

import dev.candyworld.CandyWorld;
import dev.candyworld.client.ClientEntities;
import dev.candyworld.entity.EasterChickenEntity;
import net.minecraft.client.model.ChickenModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class EasterChickenRenderer extends MobRenderer<EasterChickenEntity, ChickenModel<EasterChickenEntity>> {
	private static final ResourceLocation CHICKEN_TEXTURES = ResourceLocation.fromNamespaceAndPath(CandyWorld.MODID, "textures/entity/easter_chicken/easter_chicken.png");

	public EasterChickenRenderer(EntityRendererProvider.Context context) {
		super(context, new ChickenModel<>(context.bakeLayer(ClientEntities.EASTER_CHICKEN)), 0.3F);
	}

	@Override
	public ResourceLocation getTextureLocation(EasterChickenEntity chicken) {
		return CHICKEN_TEXTURES;
	}

	@Override
	protected float getBob(EasterChickenEntity chicken, float partialTicks) {
		float f = Mth.lerp(partialTicks, chicken.oFlap, chicken.wingRotation);
		float f1 = Mth.lerp(partialTicks, chicken.oFlapSpeed, chicken.destPos);
		return (Mth.sin(f) + 1.0F) * f1;
	}
}
