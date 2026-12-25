package dev.candyworld.client;

import dev.candyworld.CandyWorld;
import dev.candyworld.client.model.CandySheepFlossModel;
import dev.candyworld.client.model.CandySheepModel;
import dev.candyworld.client.model.GummyBearModel;
import dev.candyworld.client.model.GummyMouseModel;
import dev.candyworld.client.model.GummyMouseOuterModel;
import dev.candyworld.client.renderer.CandySheepRenderer;
import dev.candyworld.client.renderer.EasterChickenRenderer;
import dev.candyworld.client.renderer.GummyBearRenderer;
import dev.candyworld.client.renderer.GummyMouseRenderer;
import dev.candyworld.registry.ModEntities;
import net.minecraft.client.model.ChickenModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = CandyWorld.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientEntities {
	public static final ModelLayerLocation EASTER_CHICKEN = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(CandyWorld.MODID, "main"), "easter_chicken");
	public static final ModelLayerLocation CANDY_SHEEP = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(CandyWorld.MODID, "main"), "candy_sheep");
	public static final ModelLayerLocation CANDY_SHEEP_FLOSS = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(CandyWorld.MODID, "floss"), "candy_sheep");
	public static final ModelLayerLocation GUMMY_BEAR = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(CandyWorld.MODID, "main"), "gummy_bear");
	public static final ModelLayerLocation GUMMY_MOUSE = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(CandyWorld.MODID, "main"), "gummy_mouse");
	public static final ModelLayerLocation GUMMY_MOUSE_OUTER = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(CandyWorld.MODID, "outer"), "gummy_mouse");

	private ClientEntities() {
	}

	@SubscribeEvent
	public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(ModEntities.COTTON_CANDY_SHEEP.get(), CandySheepRenderer::new);
		event.registerEntityRenderer(ModEntities.EASTER_CHICKEN.get(), EasterChickenRenderer::new);
		event.registerEntityRenderer(ModEntities.GUMMY_MOUSE.get(), GummyMouseRenderer::new);
		event.registerEntityRenderer(ModEntities.GUMMY_BEAR.get(), GummyBearRenderer::new);
	}

	@SubscribeEvent
	public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(EASTER_CHICKEN, ChickenModel::createBodyLayer);
		event.registerLayerDefinition(CANDY_SHEEP, CandySheepModel::createBodyLayer);
		event.registerLayerDefinition(CANDY_SHEEP_FLOSS, CandySheepFlossModel::createBodyLayer);
		event.registerLayerDefinition(GUMMY_BEAR, GummyBearModel::createBodyLayer);
		event.registerLayerDefinition(GUMMY_MOUSE, GummyMouseModel::createBodyLayer);
		event.registerLayerDefinition(GUMMY_MOUSE_OUTER, GummyMouseOuterModel::createBodyLayer);
	}
}
