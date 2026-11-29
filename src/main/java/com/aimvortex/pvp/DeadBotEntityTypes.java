
package com.aimvortex.pvp;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public final class DeadBotEntityTypes {

    private static final ResourceKey<EntityType<?>> WEMMBU_KEY =
        ResourceKey.create(
            Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath("deadbot", "wemmbu")
        );

    public static final EntityType<DeadBotEntity> WEMMBU =
        Registry.register(
            BuiltInRegistries.ENTITY_TYPE,
            WEMMBU_KEY,
            EntityType.Builder.<DeadBotEntity>of(
                DeadBotEntity::new,
                MobCategory.CREATURE
            )
            .sized(0.6F, 1.8F)
            .build(WEMMBU_KEY)
        );

    private DeadBotEntityTypes() {
    }

    public static void initialize() {
        FabricDefaultAttributeRegistry.register(
            WEMMBU,
            DeadBotEntity.createAttributes()
        );
    }
}
