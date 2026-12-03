package net.guitarjoe.christmasmod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.guitarjoe.christmasmod.feature.block.ChristmasBlocks;
import net.guitarjoe.christmasmod.feature.block.entity.ChristmasBlockEntities;
import net.guitarjoe.christmasmod.feature.entity.ModEntities;
import net.guitarjoe.christmasmod.feature.entity.santa.SantaEntity;
import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Christmasmod implements ModInitializer {
	public static final String MOD_ID = "christmasmod";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info(MOD_ID + " initialized");

		ModEntities.register();
		FabricDefaultAttributeRegistry.register(ModEntities.SANTA, SantaEntity.createSantaAttributes());

		ChristmasBlocks.register();
		ChristmasBlockEntities.register();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
