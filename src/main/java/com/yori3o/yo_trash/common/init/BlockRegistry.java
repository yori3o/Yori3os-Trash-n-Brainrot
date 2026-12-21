//? if >=26.1 {
package com.yori3o.yo_trash.common.init;


import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
//? if fabric {
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
//? }
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.entity.BlockEntityType;

import com.yori3o.yo_trash.common.block.*;

import net.minecraft.world.level.block.SoundType;



public class BlockRegistry {

    public static void register() {}


    public static final StinkyTrashCanBlock STINKY_TRASH_CAN = (StinkyTrashCanBlock)Registry.register(
        BuiltInRegistries.BLOCK,
        Identifier.fromNamespaceAndPath("yo_trash", "stinking_trash_can"),
        new StinkyTrashCanBlock(BlockBehaviour.Properties.of()
            .setId(ResourceKey.create(BuiltInRegistries.BLOCK.key(), Identifier.fromNamespaceAndPath("yo_trash", "stinking_trash_can")))
            .requiresCorrectToolForDrops()
            .strength(1.5F, 4.0F)
            .destroyTime(2.4F)
            .noOcclusion()
            .mapColor(MapColor.COLOR_GREEN)
            .sound(SoundType.METAL))
    );

    public static final VeryStinkyTrashCanBlock VERY_STINKY_TRASH_CAN = (VeryStinkyTrashCanBlock)Registry.register(
        BuiltInRegistries.BLOCK,
        Identifier.fromNamespaceAndPath("yo_trash", "very_stinking_trash_can"),
        new VeryStinkyTrashCanBlock(BlockBehaviour.Properties.of()
            .setId(ResourceKey.create(BuiltInRegistries.BLOCK.key(), Identifier.fromNamespaceAndPath("yo_trash", "very_stinking_trash_can")))
            .requiresCorrectToolForDrops()
            .strength(1.5F, 4.0F)
            .destroyTime(3F)
            .noOcclusion()
            .mapColor(MapColor.COLOR_GREEN)
            .sound(SoundType.METAL))
    );

    public static final FiveTowerBlock FIVE_TOWER_BLOCK = (FiveTowerBlock)Registry.register(
        BuiltInRegistries.BLOCK,
        Identifier.fromNamespaceAndPath("yo_trash", "five_tower"),
        new FiveTowerBlock(BlockBehaviour.Properties.of()
            .setId(ResourceKey.create(BuiltInRegistries.BLOCK.key(), Identifier.fromNamespaceAndPath("yo_trash", "five_tower")))
            .requiresCorrectToolForDrops()
            .strength(1.5F, 4.0F)
            .destroyTime(3F)
            .noOcclusion()
            .mapColor(MapColor.COLOR_GRAY)
            .sound(SoundType.METAL))
    );

    public static final AltarBlock ALTAR_BLOCK = (AltarBlock)Registry.register(
        BuiltInRegistries.BLOCK,
        Identifier.fromNamespaceAndPath("yo_trash", "altar"),
        new AltarBlock(BlockBehaviour.Properties.of()
            .setId(ResourceKey.create(BuiltInRegistries.BLOCK.key(), Identifier.fromNamespaceAndPath("yo_trash", "altar")))
            .requiresCorrectToolForDrops()
            .strength(20F, 999F)
            .lightLevel(state -> {return 8;})
            .noOcclusion()
            .noLootTable()
            .mapColor(MapColor.COLOR_BROWN)
            .sound(SoundType.SPAWNER))
    );

    public static final ShmurdakBlock SHMURDAK_BLOCK = (ShmurdakBlock)Registry.register(
        BuiltInRegistries.BLOCK,
        Identifier.fromNamespaceAndPath("yo_trash", "shmurdak"),
        new ShmurdakBlock(BlockBehaviour.Properties.of()
            .setId(ResourceKey.create(BuiltInRegistries.BLOCK.key(), Identifier.fromNamespaceAndPath("yo_trash", "shmurdak")))
            .lightLevel(state -> {return 3;})
            .noOcclusion()
            .mapColor(MapColor.COLOR_BROWN)
            .sound(SoundType.GRASS))
    );

    public static final DungeonBlock DUNGEON_BLOCK = (DungeonBlock)Registry.register(
        BuiltInRegistries.BLOCK,
        Identifier.fromNamespaceAndPath("yo_trash", "dungeon_block"),
        new DungeonBlock(BlockBehaviour.Properties.of()
            .setId(ResourceKey.create(BuiltInRegistries.BLOCK.key(), Identifier.fromNamespaceAndPath("yo_trash", "dungeon_block")))
            .noLootTable()
            .strength(5F, -1F)
            .mapColor(MapColor.COLOR_GRAY)
            .sound(SoundType.STONE))
    );

    // 2. Регистрация Block Entity Type
    public static final BlockEntityType<StinkyTrashCanBlockEntity> STINKY_TRASH_CAN_ENTITY =
        (BlockEntityType<StinkyTrashCanBlockEntity>)Registry.register(
            BuiltInRegistries.BLOCK_ENTITY_TYPE,
            Identifier.fromNamespaceAndPath("yo_trash", "stinking_trash_can_entity"),
            //? if fabric {
            FabricBlockEntityTypeBuilder.create(
            //? } else {
            /*new BlockEntityType<>(
            *///? }
                StinkyTrashCanBlockEntity::new, // Ссылка на конструктор вашей сущности
                STINKY_TRASH_CAN    // Привязка к вашему блоку
            )
            //? if fabric {
            .build()
            //? }
        );

    public static final BlockEntityType<VeryStinkyTrashCanBlockEntity> VERY_STINKY_TRASH_CAN_ENTITY =
        (BlockEntityType<VeryStinkyTrashCanBlockEntity>)Registry.register(
            BuiltInRegistries.BLOCK_ENTITY_TYPE,
            Identifier.fromNamespaceAndPath("yo_trash", "very_stinking_trash_can_entity"),
            //? if fabric {
            FabricBlockEntityTypeBuilder.create(
            //? } else {
            /*new BlockEntityType<>(
            *///? }
                VeryStinkyTrashCanBlockEntity::new, // Ссылка на конструктор вашей сущности
                VERY_STINKY_TRASH_CAN    // Привязка к вашему блоку
            )
            //? if fabric {
            .build()
            //? }
        );

    public static final BlockEntityType<FiveTowerBlockEntity> FIVE_TOWER_ENTITY =
        (BlockEntityType<FiveTowerBlockEntity>)Registry.register(
            BuiltInRegistries.BLOCK_ENTITY_TYPE,
            Identifier.fromNamespaceAndPath("yo_trash", "five_tower_entity"),
            //? if fabric {
            FabricBlockEntityTypeBuilder.create(
            //? } else {
            /*new BlockEntityType<>(
            *///? }
                FiveTowerBlockEntity::new, // Ссылка на конструктор вашей сущности
                FIVE_TOWER_BLOCK    // Привязка к вашему блоку
            )
            //? if fabric {
            .build()
            //? }
        );

}

//? } else {
//package com.yori3o.yo_trash.common.init;
//
//
//import net.minecraft.world.level.block.state.BlockBehaviour;
//import net.minecraft.world.level.material.MapColor;

//import net.minecraft.core.Registry;
//import net.minecraft.core.registries.BuiltInRegistries;
//import net.minecraft.resources.ResourceLocation;
//import net.minecraft.resources.ResourceKey;
//import net.minecraft.world.level.block.entity.BlockEntityType;
//
//import com.yori3o.yo_trash.common.block.*;
//
//import net.minecraft.world.level.block.SoundType;
//
//
//
//public class BlockRegistry {
//
//    public static void register() {}
//
//
//    public static final StinkyTrashCanBlock STINKY_TRASH_CAN = (StinkyTrashCanBlock)Registry.register(
//        BuiltInRegistries.BLOCK,
//        ResourceLocation.fromNamespaceAndPath("yo_trash", "stinking_trash_can"),
//        new StinkyTrashCanBlock(BlockBehaviour.Properties.of()
//            .requiresCorrectToolForDrops()
//            .strength(1.5F, 4.0F)
//            .destroyTime(2.4F)
//            .noOcclusion()
//            .mapColor(MapColor.COLOR_GREEN)
//            .sound(SoundType.METAL))
//    );
//
//    public static final VeryStinkyTrashCanBlock VERY_STINKY_TRASH_CAN = (VeryStinkyTrashCanBlock)Registry.register(
//        BuiltInRegistries.BLOCK,
//        ResourceLocation.fromNamespaceAndPath("yo_trash", "very_stinking_trash_can"),
//        new VeryStinkyTrashCanBlock(BlockBehaviour.Properties.of()
//            .requiresCorrectToolForDrops()
//            .strength(1.5F, 4.0F)
//            .destroyTime(3F)
//            .noOcclusion()
//            .mapColor(MapColor.COLOR_GREEN)
//            .sound(SoundType.METAL))
//    );
//
//    public static final FiveTowerBlock FIVE_TOWER_BLOCK = (FiveTowerBlock)Registry.register(
//        BuiltInRegistries.BLOCK,
//        ResourceLocation.fromNamespaceAndPath("yo_trash", "five_tower"),
//        new FiveTowerBlock(BlockBehaviour.Properties.of()
//            .requiresCorrectToolForDrops()
//            .strength(1.5F, 4.0F)
//            .destroyTime(3F)
//            .noOcclusion()
//            .mapColor(MapColor.COLOR_GRAY)
//            .sound(SoundType.METAL))
//    );
//
//    public static final AltarBlock ALTAR_BLOCK = (AltarBlock)Registry.register(
//        BuiltInRegistries.BLOCK,
//        ResourceLocation.fromNamespaceAndPath("yo_trash", "altar"),
//        new AltarBlock(BlockBehaviour.Properties.of()
//            .requiresCorrectToolForDrops()
//            .strength(20F, 999F)
//            .lightLevel(state -> {return 8;})
//            .noOcclusion()
//            .noLootTable()
//            .mapColor(MapColor.COLOR_BROWN)
//            .sound(SoundType.LANTERN))
//    );
//
//    public static final ShmurdakBlock SHMURDAK_BLOCK = (ShmurdakBlock)Registry.register(
//        BuiltInRegistries.BLOCK,
//        ResourceLocation.fromNamespaceAndPath("yo_trash", "shmurdak"),
//        new ShmurdakBlock(BlockBehaviour.Properties.of()
//            .lightLevel(state -> {return 3;})
//            .noOcclusion()
//            .mapColor(MapColor.COLOR_BROWN)
//            .sound(SoundType.GRASS))
//    );
//
//    public static final DungeonBlock DUNGEON_BLOCK = (DungeonBlock)Registry.register(
//        BuiltInRegistries.BLOCK,
//        ResourceLocation.fromNamespaceAndPath("yo_trash", "dungeon_block"),
//        new DungeonBlock(BlockBehaviour.Properties.of()
//            .noLootTable()
//            .strength(5F, -1F)
//            .mapColor(MapColor.COLOR_GRAY)
//            .sound(SoundType.STONE))
//    );
//
//    // 2. Регистрация Block Entity Type
//    public static final BlockEntityType<StinkyTrashCanBlockEntity> STINKY_TRASH_CAN_ENTITY =
//        (BlockEntityType<StinkyTrashCanBlockEntity>)Registry.register(
//            BuiltInRegistries.BLOCK_ENTITY_TYPE,
//            ResourceLocation.fromNamespaceAndPath("yo_trash", "stinking_trash_can_entity"),
//            BlockEntityType.Builder.of(
//                StinkyTrashCanBlockEntity::new, // Ссылка на конструктор вашей сущности
//                STINKY_TRASH_CAN    // Привязка к вашему блоку
//            ).build(null)
//        );
//
//    public static final BlockEntityType<VeryStinkyTrashCanBlockEntity> VERY_STINKY_TRASH_CAN_ENTITY =
//        (BlockEntityType<VeryStinkyTrashCanBlockEntity>)Registry.register(
//            BuiltInRegistries.BLOCK_ENTITY_TYPE,
//            ResourceLocation.fromNamespaceAndPath("yo_trash", "very_stinking_trash_can_entity"),
//            BlockEntityType.Builder.of(
//                VeryStinkyTrashCanBlockEntity::new, // Ссылка на конструктор вашей сущности
//                VERY_STINKY_TRASH_CAN    // Привязка к вашему блоку
//            ).build(null)
//        );
//
//    public static final BlockEntityType<FiveTowerBlockEntity> FIVE_TOWER_ENTITY =
//        (BlockEntityType<FiveTowerBlockEntity>)Registry.register(
//            BuiltInRegistries.BLOCK_ENTITY_TYPE,
//            ResourceLocation.fromNamespaceAndPath("yo_trash", "five_tower_entity"),
//            BlockEntityType.Builder.of(
//                FiveTowerBlockEntity::new, // Ссылка на конструктор вашей сущности
//                FIVE_TOWER_BLOCK    // Привязка к вашему блоку
//            ).build(null)
//        );
//
//}
//? }
