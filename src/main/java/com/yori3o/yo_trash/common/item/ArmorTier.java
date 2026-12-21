//? if >=26.1 {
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

  private static final net.minecraft.tags.TagKey<net.minecraft.world.item.Item> REPAIR_ITEMS =
      net.minecraft.tags.TagKey.create(net.minecraft.core.registries.Registries.ITEM,
          Identifier.fromNamespaceAndPath("yo_trash", "repairs_masks"));

  public static final ArmorMaterial MASK = new ArmorMaterial(
        35,
        MASK_ARMOR_DEFENSE,
        1,
        SoundEvents.ARMOR_EQUIP_LEATHER,
        0,
        0,
        REPAIR_ITEMS,
        MASK_ARMOR_ASSET
  );
  public static final ArmorMaterial GAS_MASK = new ArmorMaterial(
        70,
        GAS_MASK_ARMOR_DEFENSE,
        5,
        SoundEvents.ARMOR_EQUIP_LEATHER,
        0,
        0,
        REPAIR_ITEMS,
        GAS_MASK_ARMOR_ASSET
  );
  public static final ArmorMaterial TINFOIL_HAT = new ArmorMaterial(
        60,
        TINFOIL_HAT_ARMOR_DEFENSE,
        3,
        SoundEvents.ARMOR_EQUIP_IRON,
        0,
        0,
        REPAIR_ITEMS,
        TINFOIL_HAT_ARMOR_ASSET
  );
  public static final ArmorMaterial SUPER_GAS_MASK = new ArmorMaterial(
        420,
        SUPER_GAS_MASK_DEFENSE,
        16,
        SoundEvents.ARMOR_EQUIP_NETHERITE,
        3,
        0.1f,
        REPAIR_ITEMS,
        SUPER_GAS_MASK_ASSET
  );
}
//? } else {
//package com.yori3o.yo_trash.common.item;
//
//
//import java.util.EnumMap;
//import java.util.List;
//import java.util.Map;
//import java.util.function.Supplier;
//
//import com.google.common.collect.Maps;
//
//import net.minecraft.resources.ResourceLocation;
//import net.minecraft.core.Holder;
//import net.minecraft.core.Registry;
//import net.minecraft.core.registries.BuiltInRegistries;
//import net.minecraft.resources.ResourceKey;
//import net.minecraft.sounds.SoundEvent;
//import net.minecraft.sounds.SoundEvents;
//import net.minecraft.world.item.ArmorItem;
//import net.minecraft.world.item.ArmorMaterial;
//import net.minecraft.world.item.crafting.Ingredient;
//
//
//
//public class ArmorTier {
//
//    public static final EnumMap<ArmorItem.Type, Integer> MASK_ARMOR_DEFENSE = Maps.newEnumMap(Map.of(ArmorItem.Type.BOOTS, 2, ArmorItem.Type.LEGGINGS, 5, ArmorItem.Type.CHESTPLATE, 6, ArmorItem.Type.HELMET, 1, ArmorItem.Type.BODY, 6));
//    public static final EnumMap<ArmorItem.Type, Integer> GAS_MASK_ARMOR_DEFENSE = Maps.newEnumMap(Map.of(ArmorItem.Type.BOOTS, 2, ArmorItem.Type.LEGGINGS, 5, ArmorItem.Type.CHESTPLATE, 6, ArmorItem.Type.HELMET, 2, ArmorItem.Type.BODY, 6));
//    public static final EnumMap<ArmorItem.Type, Integer> TINFOIL_HAT_ARMOR_DEFENSE = Maps.newEnumMap(Map.of(ArmorItem.Type.BOOTS, 2, ArmorItem.Type.LEGGINGS, 5, ArmorItem.Type.CHESTPLATE, 6, ArmorItem.Type.HELMET, 1, ArmorItem.Type.BODY, 6));
//    public static final EnumMap<ArmorItem.Type, Integer> SUPER_GAS_MASK_DEFENSE = Maps.newEnumMap(Map.of(ArmorItem.Type.BOOTS, 2, ArmorItem.Type.LEGGINGS, 5, ArmorItem.Type.CHESTPLATE, 6, ArmorItem.Type.HELMET, 5, ArmorItem.Type.BODY, 6));
//
//    //private static final EnumMap<ArmorItem.Type, Double> SHADOLINE_STEALTH_BONUS = Maps.newEnumMap(Map.of(ArmorItem.Type.BOOTS, 0.15, ArmorItem.Type.LEGGINGS, 0.2, ArmorItem.Type.CHESTPLATE, 0.2, ArmorItem.Type.HELMET, 0.15, ArmorItem.Type.BODY, 0.4));
//
//
//
//  public static void register() {}
//
//  public static final Holder<ArmorMaterial> MASK = registerArmorMaterial(
//    ResourceLocation.fromNamespaceAndPath("yo_trash", "mask"),
//        MASK_ARMOR_DEFENSE,
//        1,
//        SoundEvents.ARMOR_EQUIP_LEATHER,
//        0,
//        0,
//        () -> Ingredient.EMPTY
//  );
//  public static final Holder<ArmorMaterial> GAS_MASK = registerArmorMaterial(
//    ResourceLocation.fromNamespaceAndPath("yo_trash", "gas_mask"),
//        GAS_MASK_ARMOR_DEFENSE,
//        5,
//        SoundEvents.ARMOR_EQUIP_LEATHER,
//        0,
//        0,
//        () -> Ingredient.EMPTY
//  );
//  public static final Holder<ArmorMaterial> TINFOIL_HAT = registerArmorMaterial(
//    ResourceLocation.fromNamespaceAndPath("yo_trash", "tinfoil_hat"),
//        TINFOIL_HAT_ARMOR_DEFENSE,
//        3,
//        SoundEvents.ARMOR_EQUIP_IRON,
//        0,
//        0,
//        () -> Ingredient.EMPTY
//  );
//  public static final Holder<ArmorMaterial> SUPER_GAS_MASK = registerArmorMaterial(
//    ResourceLocation.fromNamespaceAndPath("yo_trash", "super_gas_mask"),
//        SUPER_GAS_MASK_DEFENSE,
//        16,
//        SoundEvents.ARMOR_EQUIP_NETHERITE,
//        3,
//        0.1f,
//        () -> Ingredient.EMPTY
//  );
//
//  private static Holder<ArmorMaterial> registerArmorMaterial(ResourceLocation location, EnumMap<ArmorItem.Type, Integer> enumMap, int i, Holder<SoundEvent> holder, float f, float g, Supplier<Ingredient> supplier) {
//        List<ArmorMaterial.Layer> list = List.of(new ArmorMaterial.Layer(location));
//        return Registry.registerForHolder(BuiltInRegistries.ARMOR_MATERIAL, location, new ArmorMaterial(enumMap, i, holder, supplier, list, f, g));
//    }
//}
//? }
