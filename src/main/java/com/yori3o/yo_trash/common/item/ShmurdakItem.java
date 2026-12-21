//? if >=26.1 {
package com.yori3o.yo_trash.common.item;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.block.Block;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import java.util.function.Consumer;



public class ShmurdakItem extends BlockItem {
    public ShmurdakItem(Block block, Item.Properties properties) {
        super(block, properties);
    }

    @SuppressWarnings("deprecation")
    @Override
    public void appendHoverText(ItemStack stack, net.minecraft.world.item.Item.TooltipContext context,
                TooltipDisplay tooltipDisplay, Consumer<Component> consumer, TooltipFlag tooltipFlag) {
        consumer.accept(Component.translatable("item.yo_trash.shmurdak.desc").withStyle(ChatFormatting.GRAY));
        super.appendHoverText(stack, context, tooltipDisplay, consumer, tooltipFlag);
    }

}
//? } else {
//package com.yori3o.yo_trash.common.item;
//
//import net.minecraft.world.item.BlockItem;
//import net.minecraft.world.item.Item;
//import net.minecraft.world.item.ItemStack;
//import net.minecraft.world.item.TooltipFlag;
//import net.minecraft.world.level.block.Block;
//import net.minecraft.ChatFormatting;
//import net.minecraft.network.chat.Component;
//
//import java.util.List;
//import java.util.function.Consumer;
//
//
//
//public class ShmurdakItem extends BlockItem {
//    public ShmurdakItem(Block block, Item.Properties properties) {
//        super(block, properties);
//    }
//
//    @SuppressWarnings("deprecation")
//    @Override
//    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltip, TooltipFlag flags) {
//        tooltip.add(Component.translatable("item.yo_trash.shmurdak.desc").withStyle(ChatFormatting.GRAY));
//        super.appendHoverText(stack, context, tooltip, flags);
//    }
//
//}
//? }
