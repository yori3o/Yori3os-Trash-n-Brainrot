package com.yori3o.yo_trash.common.item;


import java.util.Map;

import com.google.common.collect.Maps;

import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;



public class ArmorTier {

    private static final Map<ArmorType, Integer> MASK_ARMOR_DEFENSE = Maps.newEnumMap(Map.of(ArmorType.BOOTS, 2, ArmorType.LEGGINGS, 5, ArmorType.CHESTPLATE, 6, ArmorType.HELMET, 1, ArmorType.BODY, 6));
    private static final Map<ArmorType, Integer> GAS_MASK_ARMOR_DEFENSE = Maps.newEnumMap(Map.of(ArmorType.BOOTS, 2, ArmorType.LEGGINGS, 5, ArmorType.CHESTPLATE, 6, ArmorType.HELMET, 2, ArmorType.BODY, 6));
    private static final Map<ArmorType, Integer> TINFOIL_HAT_ARMOR_DEFENSE = Maps.newEnumMap(Map.of(ArmorType.BOOTS, 2, ArmorType.LEGGINGS, 5, ArmorType.CHESTPLATE, 6, ArmorType.HELMET, 1, ArmorType.BODY, 6));
    private static final Map<ArmorType, Integer> SUPER_GAS_MASK_DEFENSE = Maps.newEnumMap(Map.of(ArmorType.BOOTS, 2, ArmorType.LEGGINGS, 5, ArmorType.CHESTPLATE, 6, ArmorType.HELMET, 5, ArmorType.BODY, 6));

    public static final ResourceKey<EquipmentAsset> MASK_ARMOR_ASSET = ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath("yo_trash", "mask"));
    public static final ResourceKey<EquipmentAsset> GAS_MASK_ARMOR_ASSET = ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath("yo_trash", "gas_mask"));
    public static final ResourceKey<EquipmentAsset> TINFOIL_HAT_ARMOR_ASSET = ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath("yo_trash", "tinfoil_hat"));
    public static final ResourceKey<EquipmentAsset> SUPER_GAS_MASK_ASSET = ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath("yo_trash", "super_gas_mask"));
    
  
  public static void register() {}
  
  public static final ArmorMaterial MASK = new ArmorMaterial(
        35,
        MASK_ARMOR_DEFENSE,
        1,
        SoundEvents.ARMOR_EQUIP_LEATHER,
        0,
        0,
        null,
        MASK_ARMOR_ASSET
  );
  public static final ArmorMaterial GAS_MASK = new ArmorMaterial(
        70,
        GAS_MASK_ARMOR_DEFENSE,
        5,
        SoundEvents.ARMOR_EQUIP_LEATHER,
        0,
        0,
        null,
        GAS_MASK_ARMOR_ASSET
  );
  public static final ArmorMaterial TINFOIL_HAT = new ArmorMaterial(
        60,
        TINFOIL_HAT_ARMOR_DEFENSE,
        3,
        SoundEvents.ARMOR_EQUIP_IRON,
        0,
        0,
        null,
        TINFOIL_HAT_ARMOR_ASSET
  );
  public static final ArmorMaterial SUPER_GAS_MASK = new ArmorMaterial(
        420,
        SUPER_GAS_MASK_DEFENSE,
        16,
        SoundEvents.ARMOR_EQUIP_NETHERITE,
        3,
        0.1f,
        null,
        SUPER_GAS_MASK_ASSET
  );
}