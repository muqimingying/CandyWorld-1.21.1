package dev.candyworld.client.renderer.layers;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.candyworld.client.ClientEntities;
import dev.candyworld.client.model.GummyMouseModel;
import dev.candyworld.client.model.GummyMouseOuterModel;
import dev.candyworld.entity.GummyMouseEntity;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.texture.OverlayTexture;

public class LayerMouseGummy extends RenderLayer<GummyMouseEntity, GummyMouseModel> {
	private final GummyMouseOuterModel gummyMouseOuterModel;

	public LayerMouseGummy(RenderLayerParent<GummyMouseEntity, GummyMouseModel> renderer, EntityModelSet modelSet) {
		super(renderer);
		this.gummyMouseOuterModel = new GummyMouseOuterModel(modelSet.bakeLayer(ClientEntities.GUMMY_MOUSE_OUTER));
	}

	@Override
	public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight, GummyMouseEntity mouse, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
		if (!mouse.isInvisible()) {
			this.gummyMouseOuterModel.prepareMobModel(mouse, limbSwing, limbSwingAmount, partialTicks);
			this.gummyMouseOuterModel.setupAnim(mouse, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
			VertexConsumer vertexConsumer = buffer.getBuffer(RenderType.entityTranslucent(this.getTextureLocation(mouse)));
			this.gummyMouseOuterModel.renderToBuffer(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY, 0xFFFFFF);
		}
	}
}
