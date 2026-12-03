package net.guitarjoe.christmasmod.feature.entity;

import net.guitarjoe.christmasmod.Christmasmod;
import net.guitarjoe.christmasmod.feature.entity.santa.SantaEntity;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntities {
    public static final ResourceKey<EntityType<?>> SANTA_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Christmasmod.MOD_ID, "santa"));


    public static final EntityType<SantaEntity> SANTA = Registry.register(BuiltInRegistries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(Christmasmod.MOD_ID, "santa"),
            EntityType.Builder.of(SantaEntity::new, MobCategory.CREATURE).sized(1.0f, 1.5f)
                    .eyeHeight(1.3f).build(SANTA_KEY));

    public static void register() {
    }
}
