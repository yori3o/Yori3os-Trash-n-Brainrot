//? if >=26.1 {
package com.yori3o.yo_trash.common.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.network.chat.Component;
import java.util.function.Consumer;



public class Mask extends Item {
    public Mask(Item.Properties properties) {
        super(properties);
    }

    @SuppressWarnings("deprecation")
    @Override
    public void appendHoverText(ItemStack stack, net.minecraft.world.item.Item.TooltipContext context,
                TooltipDisplay tooltipDisplay, Consumer<Component> consumer, TooltipFlag tooltipFlag) {
        consumer.accept(Component.translatable("item.yo_trash.mask.desc"));
        super.appendHoverText(stack, context, tooltipDisplay, consumer, tooltipFlag);
    }

}
//? } else {
//package com.yori3o.yo_trash.common.item;
//
//import net.minecraft.world.item.ArmorItem;
//import net.minecraft.world.item.Equipable;
//import net.minecraft.world.item.Item;
//import net.minecraft.world.item.ItemStack;
//import net.minecraft.world.item.TooltipFlag;
//import net.minecraft.network.chat.Component;
//
//import java.util.List;
//import java.util.function.Consumer;
//
//
//
//public class Mask extends ArmorItem {
//    public Mask(Item.Properties properties) {
//        super(ArmorTier.MASK, Type.HELMET, properties);
//    }
//
//    @SuppressWarnings("deprecation")
//    @Override
//    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltip, TooltipFlag flags) {
//        tooltip.add(Component.translatable("item.yo_trash.mask.desc"));
//        super.appendHoverText(stack, context, tooltip, flags);
//    }
//
//}
//? }
