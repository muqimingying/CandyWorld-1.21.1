package dev.candyworld.client.renderer.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.candyworld.CandyWorld;
import dev.candyworld.client.ClientEntities;
import dev.candyworld.client.model.CandySheepFlossModel;
import dev.candyworld.client.model.CandySheepModel;
import dev.candyworld.entity.CandySheepEntity;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.resources.ResourceLocation;

public class LayerCandySheepWool extends RenderLayer<CandySheepEntity, CandySheepModel> {
	private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(CandyWorld.MODID, "textures/entity/candy_sheep/candy_sheep_fur.png");
	private final CandySheepFlossModel sheepModel;

	public LayerCandySheepWool(RenderLayerParent<CandySheepEntity, CandySheepModel> renderer, EntityModelSet modelSet) {
		super(renderer);
		this.sheepModel = new CandySheepFlossModel(modelSet.bakeLayer(ClientEntities.CANDY_SHEEP_FLOSS));
	}

	@Override
	public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight, CandySheepEntity sheep, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
		if (!sheep.getSheared() && !sheep.isInvisible()) {
			coloredCutoutModelCopyLayerRender(this.getParentModel(), this.sheepModel, TEXTURE, poseStack, buffer, packedLight, sheep,
					limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, partialTicks, 0xFFFFFF);
		}
	}
}
