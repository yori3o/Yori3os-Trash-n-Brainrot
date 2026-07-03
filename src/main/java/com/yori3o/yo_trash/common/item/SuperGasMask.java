package com.yori3o.yo_trash.common.item;


import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.network.chat.Component;
import java.util.function.Consumer;




public class SuperGasMask extends Item {

    public SuperGasMask(Item.Properties prop) {
        super(prop);
    }


    @SuppressWarnings("deprecation")
    @Override
    public void appendHoverText(ItemStack stack, net.minecraft.world.item.Item.TooltipContext context, 
                TooltipDisplay tooltipDisplay, Consumer<Component> consumer, TooltipFlag tooltipFlag) {
        consumer.accept(Component.translatable("item.yo_trash.super_gas_mask.desc"));
        super.appendHoverText(stack, context, tooltipDisplay, consumer, tooltipFlag);
    }

}