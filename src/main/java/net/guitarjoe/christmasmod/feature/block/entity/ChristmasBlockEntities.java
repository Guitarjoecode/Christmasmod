package net.guitarjoe.christmasmod.feature.block.entity;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.guitarjoe.christmasmod.Christmasmod;
import net.guitarjoe.christmasmod.feature.block.ChristmasBlocks;
import net.guitarjoe.christmasmod.feature.block.entity.custom.PresentBlockEntity;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class ChristmasBlockEntities {
    public static final BlockEntityType<PresentBlockEntity> PRESENT_BLOCK_ENTITY_BLOCK_ENTITY_TYPE =
            Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, Identifier.fromNamespaceAndPath(Christmasmod.MOD_ID, "present_block_entity_type"),
                    FabricBlockEntityTypeBuilder.create(PresentBlockEntity::new, ChristmasBlocks.PRESENT_BLOCK).build());

    public static void register() {
    }
}
