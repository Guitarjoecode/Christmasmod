package net.guitarjoe.christmasmod.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.guitarjoe.christmasmod.client.feature.entity.ModModelLayerLocations;
import net.guitarjoe.christmasmod.client.feature.entity.SantaModel;
import net.guitarjoe.christmasmod.client.feature.entity.SantaRenderer;
import net.guitarjoe.christmasmod.feature.entity.ModEntities;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class ChristmasmodClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		ModelLayerRegistry.registerModelLayer(ModModelLayerLocations.SANTA, SantaModel::createBodyLayer);
		EntityRenderers.register(ModEntities.SANTA, SantaRenderer::new);
	}
}