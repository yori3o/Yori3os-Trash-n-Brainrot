//? if >=26.1 {
package com.yori3o.yo_trash.common.init;


import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

import java.util.function.Supplier;

import com.yori3o.yo_trash.common.YoTrash;
import com.yori3o.yo_trash.common.entity.BossEntity;
import com.yori3o.yo_trash.common.entity.BossProjectile;
import com.yori3o.yo_trash.impl.PlatformEntityRegistry;



public class EntityRegistry {


    public static final Supplier<EntityType<BossEntity>> BOSS_ENTITY =
        PlatformEntityRegistry.registerEntity(
            Identifier.fromNamespaceAndPath(YoTrash.MOD_ID, "boss"),
            () -> EntityType.Builder.<BossEntity>of(
                (type, level) -> new BossEntity(type, level),
                MobCategory.MONSTER
            )
            .sized(2.8f, 2.8f)
            .notInPeaceful()
            .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(YoTrash.MOD_ID, "boss")))

        );

    public static final Supplier<EntityType<BossProjectile>> BOSS_PROJECTILE =
        PlatformEntityRegistry.registerEntity(
            Identifier.fromNamespaceAndPath(YoTrash.MOD_ID, "boss_projectile"),
            () -> EntityType.Builder.<BossProjectile>of(
                (type, level) -> new BossProjectile(type, level),
                MobCategory.MISC
            )
            .sized(0.1f, 0.1f)
            .clientTrackingRange(5)
            .updateInterval(5)
            .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(YoTrash.MOD_ID, "boss_projectile")))

        );

    public static void register() {}

}

//? } else {
//package com.yori3o.yo_trash.common.init;
//
//
//import net.minecraft.core.registries.Registries;
//import net.minecraft.resources.ResourceLocation;
//import net.minecraft.resources.ResourceKey;
//import net.minecraft.world.entity.EntityType;
//import net.minecraft.world.entity.MobCategory;
//
//import java.util.function.Supplier;
//
//import com.yori3o.yo_trash.common.YoTrash;
//import com.yori3o.yo_trash.common.entity.BossEntity;
//import com.yori3o.yo_trash.common.entity.BossProjectile;
//import com.yori3o.yo_trash.impl.PlatformEntityRegistry;
//
//
//
//public class EntityRegistry {
//
//
//    public static final Supplier<EntityType<BossEntity>> BOSS_ENTITY =
//        PlatformEntityRegistry.registerEntity(
//            ResourceLocation.fromNamespaceAndPath(YoTrash.MOD_ID, "boss"),
//            () -> EntityType.Builder.<BossEntity>of(
//                (type, level) -> new BossEntity(type, level),
//                MobCategory.MONSTER
//            )
//            .sized(2.8f, 2.8f)
//            .build(YoTrash.MOD_ID + ":boss")
//
//        );
//
//    public static final Supplier<EntityType<BossProjectile>> BOSS_PROJECTILE =
//        PlatformEntityRegistry.registerEntity(
//            ResourceLocation.fromNamespaceAndPath(YoTrash.MOD_ID, "boss_projectile"),
//            () -> EntityType.Builder.<BossProjectile>of(
//                (type, level) -> new BossProjectile(type, level),
//                MobCategory.MISC
//            )
//            .sized(0.1f, 0.1f)
//            .clientTrackingRange(5)
//            .updateInterval(5)
//            .build(YoTrash.MOD_ID + ":boss_projectile")
//
//        );
//
//    public static void register() {}
//
//}
//? }
