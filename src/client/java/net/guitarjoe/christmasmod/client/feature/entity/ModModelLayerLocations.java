package net.guitarjoe.christmasmod.client.feature.entity;

import net.guitarjoe.christmasmod.Christmasmod;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.Identifier;

public class ModModelLayerLocations {
    public static final ModelLayerLocation SANTA =
            new ModelLayerLocation(Identifier.fromNamespaceAndPath(Christmasmod.MOD_ID, "santa"), "main");
}
