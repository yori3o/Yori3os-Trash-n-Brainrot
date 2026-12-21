//? if fabric {
package com.yori3o.yo_trash.impl;


import com.yori3o.yo_trash.common.YoTrash;
import com.yori3o.yo_trash.common.init.ItemRegistry;

import net.minecraft.world.item.ItemStack;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;



public class CreativeTabRegistry {

    public static final ResourceKey<CreativeModeTab> CUSTOM_ITEM_GROUP_KEY = ResourceKey.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(), Identifier.fromNamespaceAndPath(YoTrash.MOD_ID, "yo_trash"));
    public static final CreativeModeTab CUSTOM_ITEM_GROUP = FabricCreativeModeTab.builder()
            .icon(() -> new ItemStack(ItemRegistry.STINKY_TRASH_CAN))
            .title(Component.translatable("itemGroup.yo_trash"))
            .build();


    public static void register() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, CUSTOM_ITEM_GROUP_KEY, CUSTOM_ITEM_GROUP);

        CreativeModeTabEvents.modifyOutputEvent(CUSTOM_ITEM_GROUP_KEY).register(itemGroup -> {
            itemGroup.accept(ItemRegistry.STINKY_TRASH_CAN);
            itemGroup.accept(ItemRegistry.VERY_STINKY_TRASH_CAN);
            itemGroup.accept(ItemRegistry.FIVE_TOWER);
            itemGroup.accept(ItemRegistry.MASK);
            itemGroup.accept(ItemRegistry.GAS_MASK);
            itemGroup.accept(ItemRegistry.TINFOIL_HAT);
            itemGroup.accept(ItemRegistry.SUPER_GAS_MASK);
            itemGroup.accept(ItemRegistry.MUSIC_DISC_COMIN_OUT);
            itemGroup.accept(ItemRegistry.MUSIC_DISC_SWF_REMIX);
            itemGroup.accept(ItemRegistry.MUSIC_DISC_BOSS_BATTLE);
            itemGroup.accept(ItemRegistry.MUSIC_DISC_BOSS_BATTLE_2);
            itemGroup.accept(ItemRegistry.ALTAR);
            itemGroup.accept(ItemRegistry.SHMURDAK);
            itemGroup.accept(ItemRegistry.BASKETBALL_STICK);
            itemGroup.accept(ItemRegistry.DUNGEON_BLOCK_ITEM);
            itemGroup.accept(ItemRegistry.EYE_OF_STINK);
        });
    }
}

//? } else {
//package com.yori3o.yo_trash.impl;
//
//
//import com.yori3o.yo_trash.common.YoTrash;
//import com.yori3o.yo_trash.common.init.ItemRegistry;
//
//import net.minecraft.world.item.ItemStack;
//import net.minecraft.core.Registry;
//import net.minecraft.core.registries.BuiltInRegistries;
//import net.minecraft.network.chat.Component;
//import net.minecraft.resources.Identifier;
//import net.minecraft.resources.ResourceKey;
//import net.minecraft.world.item.CreativeModeTab;
//
//
//
//
//public class CreativeTabRegistry {
//
//    public static final ResourceKey<CreativeModeTab> CUSTOM_ITEM_GROUP_KEY = ResourceKey.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(), Identifier.fromNamespaceAndPath(YoTrash.MOD_ID, "yo_trash"));
//    public static void register() {
//        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, CUSTOM_ITEM_GROUP_KEY, CreativeModeTab.builder()
//            .icon(() -> new ItemStack(ItemRegistry.STINKY_TRASH_CAN))
//            .title(Component.translatable("itemGroup.yo_trash"))
//            .displayItems((params, itemGroup) -> {
//            itemGroup.accept(ItemRegistry.STINKY_TRASH_CAN);
//            itemGroup.accept(ItemRegistry.VERY_STINKY_TRASH_CAN);
//            itemGroup.accept(ItemRegistry.FIVE_TOWER);
//            itemGroup.accept(ItemRegistry.MASK);
//            itemGroup.accept(ItemRegistry.GAS_MASK);
//            itemGroup.accept(ItemRegistry.TINFOIL_HAT);
//            itemGroup.accept(ItemRegistry.SUPER_GAS_MASK);
//            itemGroup.accept(ItemRegistry.MUSIC_DISC_COMIN_OUT);
//            itemGroup.accept(ItemRegistry.MUSIC_DISC_SWF_REMIX);
//            itemGroup.accept(ItemRegistry.MUSIC_DISC_BOSS_BATTLE);
//            itemGroup.accept(ItemRegistry.MUSIC_DISC_BOSS_BATTLE_2);
//            itemGroup.accept(ItemRegistry.ALTAR);
//            itemGroup.accept(ItemRegistry.SHMURDAK);
//            itemGroup.accept(ItemRegistry.BASKETBALL_STICK);
//            itemGroup.accept(ItemRegistry.DUNGEON_BLOCK_ITEM);
//            itemGroup.accept(ItemRegistry.EYE_OF_STINK);
//            }).build());
//    }
//}
//? }
