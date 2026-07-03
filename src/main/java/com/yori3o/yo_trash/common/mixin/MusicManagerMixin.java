package com.yori3o.yo_trash.common.mixin;



import net.minecraft.client.sounds.MusicManager;
import net.minecraft.sounds.Music;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.yori3o.yo_trash.common.YoTrashClient;



@Mixin(MusicManager.class)
public class MusicManagerMixin {

    
    @Inject(method = "startPlaying", at = @At("HEAD"), cancellable = true)
    private void preventMusicPlaing(final Music music, CallbackInfo ci) {
        if (YoTrashClient.bossNear || YoTrashClient.afterBossMusic) {
            ci.cancel();
        }
    }

}