package com.yori3o.yo_trash.common.mixin;



import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.yori3o.yo_trash.common.YoTrashClient;
import com.yori3o.yo_trash.common.client.IqHandler;

import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;



@Mixin(MouseHandler.class)
public class MouseHandlerMixin {


	@Inject(
        method = "onScroll",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/entity/player/Inventory;setSelectedSlot(I)V"
        ),
        cancellable = true
    )
    private void cancelHotbarScroll(long handle, double xoffset, double yoffset, CallbackInfo ci) {
        if (IqHandler.isDumbfuck) {
            Minecraft.getInstance().player.getInventory().setSelectedSlot((int)(YoTrashClient.RANDOM.nextDouble() * 9.9));
            ci.cancel();
        }
    }
}