//? if >=26.1 {
package com.yori3o.yo_trash.common.init;


import com.yori3o.yo_trash.common.item.ArmorTier;
import com.yori3o.yo_trash.common.item.BasketballStick;
import com.yori3o.yo_trash.common.item.EyeOfStink;
import com.yori3o.yo_trash.common.item.Mask;
import com.yori3o.yo_trash.common.item.ShmurdakItem;
import com.yori3o.yo_trash.common.item.SuperGasMask;
import com.yori3o.yo_trash.common.item.TinfoilHat;
import com.yori3o.yo_trash.common.sound.SoundRegistry;
import com.yori3o.yo_trash.impl.PlatformItemRegistry;
import com.yori3o.yo_trash.common.item.GasMask;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.JukeboxSong;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.equipment.ArmorType;



public class ItemRegistry {



    public static void register() {}

    public static Item register(String id, Item item) {
        return PlatformItemRegistry.registerItem(Identifier.fromNamespaceAndPath("yo_trash", id), () -> item).get();
    }



    public static final BlockItem STINKY_TRASH_CAN = (BlockItem)register(
        "stinking_trash_can",
        new BlockItem(BlockRegistry.STINKY_TRASH_CAN, (new Item.Properties()
            .setId(ResourceKey.create(BuiltInRegistries.ITEM.key(), Identifier.fromNamespaceAndPath("yo_trash", "stinking_trash_can")))))
    );

    public static final BlockItem VERY_STINKY_TRASH_CAN = (BlockItem)register(
        "very_stinking_trash_can",
        new BlockItem(BlockRegistry.VERY_STINKY_TRASH_CAN, (new Item.Properties()
            .setId(ResourceKey.create(BuiltInRegistries.ITEM.key(), Identifier.fromNamespaceAndPath("yo_trash", "very_stinking_trash_can")))))
    );

    public static final BlockItem FIVE_TOWER = (BlockItem)register(
        "five_tower",
        new BlockItem(BlockRegistry.FIVE_TOWER_BLOCK, (new Item.Properties()
            .setId(ResourceKey.create(BuiltInRegistries.ITEM.key(), Identifier.fromNamespaceAndPath("yo_trash", "five_tower")))))
    );

    public static final BlockItem ALTAR = (BlockItem)register(
        "altar",
        new BlockItem(BlockRegistry.ALTAR_BLOCK, (new Item.Properties()
            .setId(ResourceKey.create(BuiltInRegistries.ITEM.key(), Identifier.fromNamespaceAndPath("yo_trash", "altar")))))
    );

    public static final BlockItem DUNGEON_BLOCK_ITEM = (BlockItem)register(
        "dungeon_block",
        new BlockItem(BlockRegistry.DUNGEON_BLOCK, (new Item.Properties()
            .setId(ResourceKey.create(BuiltInRegistries.ITEM.key(), Identifier.fromNamespaceAndPath("yo_trash", "dungeon_block")))))
    );

    public static final ShmurdakItem SHMURDAK = (ShmurdakItem)register(
        "shmurdak",
        new ShmurdakItem(BlockRegistry.SHMURDAK_BLOCK, (new Item.Properties()
            .setId(ResourceKey.create(BuiltInRegistries.ITEM.key(), Identifier.fromNamespaceAndPath("yo_trash", "shmurdak")))))
    );

    public static final Mask MASK = (Mask)register(
        "mask",
        new Mask(new Item.Properties().durability(35)
            .setId(ResourceKey.create(BuiltInRegistries.ITEM.key(), Identifier.fromNamespaceAndPath("yo_trash", "mask")))
            .humanoidArmor(ArmorTier.MASK, ArmorType.HELMET)
        )
    );

    public static final GasMask GAS_MASK = (GasMask)register(
        "gas_mask",
        new GasMask(new Item.Properties().durability(70)
            .setId(ResourceKey.create(BuiltInRegistries.ITEM.key(), Identifier.fromNamespaceAndPath("yo_trash", "gas_mask")))
            .humanoidArmor(ArmorTier.GAS_MASK, ArmorType.HELMET)
        )
    );

    public static final TinfoilHat TINFOIL_HAT = (TinfoilHat)register(
        "tinfoil_hat",
        new TinfoilHat(new Item.Properties().durability(60)
            .setId(ResourceKey.create(BuiltInRegistries.ITEM.key(), Identifier.fromNamespaceAndPath("yo_trash", "tinfoil_hat")))
            .humanoidArmor(ArmorTier.TINFOIL_HAT, ArmorType.HELMET)
        )
    );

    public static final SuperGasMask SUPER_GAS_MASK = (SuperGasMask)register(
        "super_gas_mask",
        new SuperGasMask(new Item.Properties().durability(420)
            .setId(ResourceKey.create(BuiltInRegistries.ITEM.key(), Identifier.fromNamespaceAndPath("yo_trash", "super_gas_mask")))
            .humanoidArmor(ArmorTier.SUPER_GAS_MASK, ArmorType.HELMET)
        )
    );


    public static final BasketballStick BASKETBALL_STICK = (BasketballStick)register(
        "basketball_stick",
        new BasketballStick(new Item.Properties().durability(180)
            .setId(ResourceKey.create(BuiltInRegistries.ITEM.key(), Identifier.fromNamespaceAndPath("yo_trash", "basketball_stick")))
            .sword(ToolMaterial.NETHERITE, 3.0F, -2F)
            /*.attributes(ItemAttributeModifiers.builder()
                .add(
                    Attributes.ATTACK_KNOCKBACK,
                    new AttributeModifier(Identifier.fromNamespaceAndPath("yo_trash", "attack_knockback_basketball_stick"), 2, Operation.ADD_VALUE),
                    EquipmentSlotGroup.ANY
                ).build()
            )*/
        )
    );

    public static final EyeOfStink EYE_OF_STINK = (EyeOfStink)register(
        "eye_of_stink",
        new EyeOfStink(new Item.Properties()
            .setId(ResourceKey.create(BuiltInRegistries.ITEM.key(), Identifier.fromNamespaceAndPath("yo_trash", "eye_of_stink")))
        )
    );


    public static final Item MUSIC_DISC_COMIN_OUT = registerMusicDisc(SoundRegistry.COMIN_OUT_RK, Rarity.UNCOMMON);
    public static final Item MUSIC_DISC_SWF_REMIX = registerMusicDisc(SoundRegistry.SWF_REMIX_RK, Rarity.UNCOMMON);
    public static final Item MUSIC_DISC_BOSS_BATTLE = registerMusicDisc(SoundRegistry.BOSS_BATTLE_RK, Rarity.RARE);
    public static final Item MUSIC_DISC_BOSS_BATTLE_2 = registerMusicDisc(SoundRegistry.BOSS_BATTLE_2_RK, Rarity.RARE);

    private static Item registerMusicDisc(ResourceKey<JukeboxSong> song, Rarity rarity) {
        return register("music_disc_" + song.identifier().getPath(), new Item(new Item.Properties().stacksTo(1).rarity(rarity).jukeboxPlayable(song)
            .setId(ResourceKey.create(BuiltInRegistries.ITEM.key(), Identifier.fromNamespaceAndPath("yo_trash", "music_disc_" + song.identifier().getPath()))))
        );
    }

}

//? } else {
//package com.yori3o.yo_trash.common.init;
//
//
//import com.yori3o.yo_trash.common.item.ArmorTier;
//import com.yori3o.yo_trash.common.item.BasketballStick;
//import com.yori3o.yo_trash.common.item.EyeOfStink;
//import com.yori3o.yo_trash.common.item.Mask;
//import com.yori3o.yo_trash.common.item.ShmurdakItem;
//import com.yori3o.yo_trash.common.item.SuperGasMask;
//import com.yori3o.yo_trash.common.item.TinfoilHat;
//import com.yori3o.yo_trash.common.sound.SoundRegistry;
//import com.yori3o.yo_trash.impl.PlatformItemRegistry;
//import com.yori3o.yo_trash.common.item.GasMask;
//
//import net.minecraft.core.component.DataComponents;
//import net.minecraft.core.registries.BuiltInRegistries;
//import net.minecraft.resources.ResourceLocation;
//import net.minecraft.resources.ResourceKey;
//import net.minecraft.world.entity.EquipmentSlotGroup;
//import net.minecraft.world.entity.ai.attributes.AttributeModifier;
//import net.minecraft.world.entity.ai.attributes.Attributes;
//import net.minecraft.world.item.BlockItem;
//import net.minecraft.world.item.Item;
//import net.minecraft.world.item.JukeboxSong;
//import net.minecraft.world.item.Rarity;
//import net.minecraft.world.item.component.ItemAttributeModifiers;
//
//
//
//public class ItemRegistry {
//
//
//
//    public static void register() {}
//
//    public static Item register(String id, Item item) {
//        return PlatformItemRegistry.registerItem(ResourceLocation.fromNamespaceAndPath("yo_trash", id), () -> item).get();
//    }
//
//
//
//    public static final BlockItem STINKY_TRASH_CAN = (BlockItem)register(
//        "stinking_trash_can",
//        new BlockItem(BlockRegistry.STINKY_TRASH_CAN, (new Item.Properties()))
//    );
//
//    public static final BlockItem VERY_STINKY_TRASH_CAN = (BlockItem)register(
//        "very_stinking_trash_can",
//        new BlockItem(BlockRegistry.VERY_STINKY_TRASH_CAN, (new Item.Properties()))
//    );
//
//    public static final BlockItem FIVE_TOWER = (BlockItem)register(
//        "five_tower",
//        new BlockItem(BlockRegistry.FIVE_TOWER_BLOCK, (new Item.Properties()))
//    );
//
//    public static final BlockItem ALTAR = (BlockItem)register(
//        "altar",
//        new BlockItem(BlockRegistry.ALTAR_BLOCK, (new Item.Properties()))
//    );
//
//    public static final BlockItem DUNGEON_BLOCK_ITEM = (BlockItem)register(
//        "dungeon_block",
//        new BlockItem(BlockRegistry.DUNGEON_BLOCK, (new Item.Properties()))
//    );
//
//    public static final ShmurdakItem SHMURDAK = (ShmurdakItem)register(
//        "shmurdak",
//        new ShmurdakItem(BlockRegistry.SHMURDAK_BLOCK, (new Item.Properties()))
//    );
//
//    public static final Mask MASK = (Mask)register(
//        "mask",
//        new Mask(new Item.Properties().durability(35)
//        )
//    );
//
//    public static final GasMask GAS_MASK = (GasMask)register(
//        "gas_mask",
//        new GasMask(new Item.Properties().durability(70)
//        )
//    );
//
//    public static final TinfoilHat TINFOIL_HAT = (TinfoilHat)register(
//        "tinfoil_hat",
//        new TinfoilHat(new Item.Properties().durability(60)
//        )
//    );
//
//    public static final SuperGasMask SUPER_GAS_MASK = (SuperGasMask)register(
//        "super_gas_mask",
//        new SuperGasMask(new Item.Properties().durability(420)
//        )
//    );
//
//
//    public static final BasketballStick BASKETBALL_STICK = (BasketballStick)register(
//        "basketball_stick",
//        new BasketballStick(new Item.Properties().durability(180).stacksTo(1)
//
//            //.sword(ToolMaterial.NETHERITE, 3.0F, -2F)
//            .attributes(ItemAttributeModifiers.builder()
//                    .add(Attributes.ATTACK_DAMAGE, new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, 3.0, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
//                    .add(Attributes.ATTACK_SPEED, new AttributeModifier(Item.BASE_ATTACK_SPEED_ID, -2, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
//                    .build()
//            )//TODO: sa
//
//        )
//    );
//
//    public static final EyeOfStink EYE_OF_STINK = (EyeOfStink)register(
//        "eye_of_stink",
//        new EyeOfStink(new Item.Properties()
//        )
//    );
//
//
//    public static final Item MUSIC_DISC_COMIN_OUT = registerMusicDisc(SoundRegistry.COMIN_OUT_RK, Rarity.UNCOMMON);
//    public static final Item MUSIC_DISC_SWF_REMIX = registerMusicDisc(SoundRegistry.SWF_REMIX_RK, Rarity.UNCOMMON);
//    public static final Item MUSIC_DISC_BOSS_BATTLE = registerMusicDisc(SoundRegistry.BOSS_BATTLE_RK, Rarity.RARE);
//    public static final Item MUSIC_DISC_BOSS_BATTLE_2 = registerMusicDisc(SoundRegistry.BOSS_BATTLE_2_RK, Rarity.RARE);
//
//    private static Item registerMusicDisc(ResourceKey<JukeboxSong> song, Rarity rarity) {
//        return register("music_disc_" + song.location().getPath(), new Item(new Item.Properties().stacksTo(1).rarity(rarity).jukeboxPlayable(song))
//        );
//    }
//
//}
//? }
