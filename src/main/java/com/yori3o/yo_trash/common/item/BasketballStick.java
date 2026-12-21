//? if >=26.1 {
package com.yori3o.yo_trash.common.item;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import java.util.function.Consumer;

import com.yori3o.yo_trash.common.network.ServerSender;



public class BasketballStick extends Item {
    public BasketballStick(Item.Properties properties) {
        super(properties);
    }

    @SuppressWarnings("deprecation")
    @Override
    public void appendHoverText(ItemStack stack, net.minecraft.world.item.Item.TooltipContext context,
                TooltipDisplay tooltipDisplay, Consumer<Component> consumer, TooltipFlag tooltipFlag) {
        consumer.accept(Component.translatable("item.yo_trash.basketball_stick.desc").withStyle(ChatFormatting.GRAY));
        super.appendHoverText(stack, context, tooltipDisplay, consumer, tooltipFlag);
    }

    @Override
    public void hurtEnemy(final ItemStack itemStack, final LivingEntity mob, final LivingEntity attacker) {
        if (mob instanceof Player player) {
            ServerSender.activateBullshit(player);
        }
    }

}
//? } else {
//package com.yori3o.yo_trash.common.item;
//
//import net.minecraft.world.entity.LivingEntity;
//import net.minecraft.world.entity.player.Player;
//import net.minecraft.world.item.Item;
//import net.minecraft.world.item.ItemStack;
//import net.minecraft.world.item.TooltipFlag;
//import net.minecraft.ChatFormatting;
//import net.minecraft.network.chat.Component;
//
//import java.util.List;
//import java.util.function.Consumer;
//
//import com.yori3o.yo_trash.common.network.ServerSender;
//
//
//
//public class BasketballStick extends Item {
//    public BasketballStick(Item.Properties properties) {
//        super(properties);
//    }
//
//    @SuppressWarnings("deprecation")
//    @Override
//    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltip, TooltipFlag flags) {
//        tooltip.add(Component.translatable("item.yo_trash.basketball_stick.desc").withStyle(ChatFormatting.GRAY));
//        super.appendHoverText(stack, context, tooltip, flags);
//    }
//
//    @Override
//    public boolean hurtEnemy(final ItemStack itemStack, final LivingEntity mob, final LivingEntity attacker) {
//        if (mob instanceof Player player) {
//            ServerSender.activateBullshit(player);
//            //return true;
//        }
//        return true;
//    }
//
//}
//? }
