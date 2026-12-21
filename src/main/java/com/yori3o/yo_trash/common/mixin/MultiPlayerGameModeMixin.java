//? if >=26.1 {
package com.yori3o.yo_trash.common.mixin;



import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.yori3o.yo_trash.common.client.IqHandler;



@Mixin(MultiPlayerGameMode.class)
public class MultiPlayerGameModeMixin {


    @Inject(method = "useItem", at = @At("HEAD"), cancellable = true)
    private void cancelHookUse(Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {

        ItemStack stack = player.getItemInHand(hand);

        if (IqHandler.isMoron) {
            if (stack.has(DataComponents.FOOD)) {
                Minecraft.getInstance().gui.hud.setOverlayMessage(Component.translatable("message.yo_trash.cant_eat").withColor(0xFFFF5555), true);
                cir.setReturnValue(InteractionResult.PASS);
            }
        }
    }

    /*@Inject(method = "destroyBlock", at = @At("HEAD"), cancellable = true)
    public void preventDestroyBlock(final BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        if (ClientBossBattle.battle) {
            Minecraft.getInstance().gui.setOverlayMessage(Component.translatable("message.yo_trash.no_break_and_place_when_boss_battle"), true);
            cir.setReturnValue(false);
        }
    }*/

}
//? } else {
//package com.yori3o.yo_trash.common.mixin;
//
//
//
//import net.minecraft.client.Minecraft;
//import net.minecraft.client.multiplayer.MultiPlayerGameMode;
//import net.minecraft.core.component.DataComponents;
//import net.minecraft.network.chat.Component;
//import net.minecraft.world.InteractionHand;
//import net.minecraft.world.InteractionResult;
//import net.minecraft.world.entity.player.Player;
//import net.minecraft.world.item.ItemStack;
//
//import org.spongepowered.asm.mixin.Mixin;
//import org.spongepowered.asm.mixin.injection.At;
//import org.spongepowered.asm.mixin.injection.Inject;
//import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
//
//import com.yori3o.yo_trash.common.client.IqHandler;
//
//
//
//@Mixin(MultiPlayerGameMode.class)
//public class MultiPlayerGameModeMixin {
//
//
//    @Inject(method = "useItem", at = @At("HEAD"), cancellable = true)
//    private void cancelHookUse(Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
//
//        ItemStack stack = player.getItemInHand(hand);
//
//        if (IqHandler.isMoron) {
//            if (stack.has(DataComponents.FOOD)) {
//                Minecraft.getInstance().gui.setOverlayMessage(Component.translatable("message.yo_trash.cant_eat").withColor(0xFFFF5555), true);
//                cir.setReturnValue(InteractionResult.PASS);
//            }
//        }
//    }
//
//    /*@Inject(method = "destroyBlock", at = @At("HEAD"), cancellable = true)
//    public void preventDestroyBlock(final BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
//        if (ClientBossBattle.battle) {
//            Minecraft.getInstance().gui.setOverlayMessage(Component.translatable("message.yo_trash.no_break_and_place_when_boss_battle"), true);
//            cir.setReturnValue(false);
//        }
//    }*/
//
//}
//? }
