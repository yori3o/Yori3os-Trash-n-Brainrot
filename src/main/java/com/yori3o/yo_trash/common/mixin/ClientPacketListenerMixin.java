//? if >=26.1 {
package com.yori3o.yo_trash.common.mixin;



import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundOpenScreenPacket;
import net.minecraft.world.inventory.MenuType;


import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.yori3o.yo_trash.common.client.IqHandler;



@Mixin(ClientPacketListener.class)
public class ClientPacketListenerMixin {


    @Inject(method = "handleOpenScreen", at = @At("HEAD"), cancellable = true)
    private void preventScreenOpening(final ClientboundOpenScreenPacket packet, CallbackInfo ci) {
        if (IqHandler.isFool) {
            if (packet.getType() != MenuType.GENERIC_3x3
                && packet.getType() != MenuType.GENERIC_9x1
                && packet.getType() != MenuType.GENERIC_9x2
                && packet.getType() != MenuType.GENERIC_9x3
                && packet.getType() != MenuType.GENERIC_9x4
                && packet.getType() != MenuType.GENERIC_9x5
                && packet.getType() != MenuType.GENERIC_9x6
                && packet.getType() != MenuType.HOPPER
            ) {
                Minecraft.getInstance().gui.hud.setOverlayMessage(Component.translatable("message.yo_trash.cant_open_screen").withColor(0xFFFF5555), true);
                ci.cancel();
            }
        }
    }
}
//? } else {
//package com.yori3o.yo_trash.common.mixin;
//
//
//
//import net.minecraft.client.Minecraft;
//import net.minecraft.client.multiplayer.ClientPacketListener;
//import net.minecraft.network.chat.Component;
//import net.minecraft.network.protocol.game.ClientboundOpenScreenPacket;
//import net.minecraft.world.inventory.MenuType;
//
//
//import org.spongepowered.asm.mixin.Mixin;
//import org.spongepowered.asm.mixin.injection.At;
//import org.spongepowered.asm.mixin.injection.Inject;
//import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
//
//import com.yori3o.yo_trash.common.client.IqHandler;
//
//
//
//@Mixin(ClientPacketListener.class)
//public class ClientPacketListenerMixin {
//
//
//    @Inject(method = "handleOpenScreen", at = @At("HEAD"), cancellable = true)
//    private void preventScreenOpening(final ClientboundOpenScreenPacket packet, CallbackInfo ci) {
//        if (IqHandler.isFool) {
//            if (packet.getType() != MenuType.GENERIC_3x3
//                && packet.getType() != MenuType.GENERIC_9x1
//                && packet.getType() != MenuType.GENERIC_9x2
//                && packet.getType() != MenuType.GENERIC_9x3
//                && packet.getType() != MenuType.GENERIC_9x4
//                && packet.getType() != MenuType.GENERIC_9x5
//                && packet.getType() != MenuType.GENERIC_9x6
//                && packet.getType() != MenuType.HOPPER
//            ) {
//                Minecraft.getInstance().gui.setOverlayMessage(Component.translatable("message.yo_trash.cant_open_screen").withColor(0xFFFF5555), true);
//                ci.cancel();
//            }
//        }
//    }
//}
//? }
