package com.yori3o.yo_trash.common.network;

//? if >=26.1 {
import com.yori3o.yo_trash.common.YoTrashClient;
import com.yori3o.yo_trash.common.client.ClientBossBattle;
import com.yori3o.yo_trash.common.sound.SoundRegistry;


import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ParticleStatus;
//? } else {
//import com.yori3o.yo_trash.common.YoTrashClient;
//import com.yori3o.yo_trash.common.client.ClientBossBattle;
//import com.yori3o.yo_trash.common.sound.SoundRegistry;
//
//
//import net.minecraft.client.Minecraft;
//import net.minecraft.client.ParticleStatus;
//import net.minecraft.client.resources.sounds.SimpleSoundInstance;
//import net.minecraft.core.BlockPos;
//import net.minecraft.network.chat.Component;
//? }

final class ClientPacketHandlers {
    private ClientPacketHandlers() {}

    static void handle(BossEventPayload payload) {
        boolean yes = payload.yes();
        boolean secondPhase = payload.secondPhase();
        YoTrashClient.bossNear = yes;
        YoTrashClient.secondPhase = secondPhase;
        if (yes) {
            if (YoTrashClient.bossMusicAfter != null) {
                Minecraft.getInstance().getSoundManager().stop(YoTrashClient.bossMusicAfter);
                YoTrashClient.afterBossMusic = false;
            }
            YoTrashClient.musicCooldown = 0;
            if (secondPhase) {
                YoTrashClient.MUSIC_LENGTH_TICKS = 2380;
                Minecraft.getInstance().getSoundManager().stop(YoTrashClient.bossMusic);
                YoTrashClient.createBullshit();
            } else {
                YoTrashClient.MUSIC_LENGTH_TICKS = 2600;
            }
            ClientBossBattle.battle = true;
        } else {
            YoTrashClient.secondPhase = false;
            Minecraft.getInstance().getSoundManager().stop(YoTrashClient.bossMusic);
            ClientBossBattle.battle = false;
        }
    }

    static void handle(BeforeBattlePayload payload) {
//? if >=26.1 {
        BlockPos pos = payload.pos();
        ClientBossBattle.startBattle(pos);
        Minecraft.getInstance().getMusicManager().stopPlaying();
        if (Minecraft.getInstance().options.particles().get() == ParticleStatus.MINIMAL) {
            Minecraft.getInstance().gui.hud.getChat().addClientSystemMessage(Component.translatable("message.yo_trash.chat.more_particles_recommended"));
        }
//? } else {
//        BlockPos pos = payload.pos();
//        ClientBossBattle.startBattle(pos);
//        Minecraft.getInstance().getMusicManager().stopPlaying();
//        if (Minecraft.getInstance().options.particles().get() == ParticleStatus.MINIMAL) {
//            Minecraft.getInstance().gui.getChat().addMessage(Component.translatable("message.yo_trash.chat.more_particles_recommended"));
//        }
//? }
    }

    static void handle(BossKilledPayload payload) {
        YoTrashClient.bossMusicAfter = SimpleSoundInstance.forMusic(SoundRegistry.MUSIC_AFTER_BOSS);
        Minecraft.getInstance().getSoundManager().play(YoTrashClient.bossMusicAfter);
        YoTrashClient.afterBossMusicTicksLeft = 5920;
        YoTrashClient.afterBossMusic = true;
    }

    static void handle(BullshitPayload payload) {
        YoTrashClient.createBullshit();
    }
}
