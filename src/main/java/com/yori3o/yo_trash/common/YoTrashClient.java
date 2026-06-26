package com.yori3o.yo_trash.common;


import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.KeyMapping.Category;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.resources.Identifier;

import java.util.Random;

import com.mojang.blaze3d.platform.InputConstants;
import com.yori3o.yo_trash.common.client.ClientBossBattle;
import com.yori3o.yo_trash.common.client.IqHandler;
import com.yori3o.yo_trash.common.client.gui.Bullshit;
import com.yori3o.yo_trash.common.client.gui.FFFWidget;
import com.yori3o.yo_trash.common.client.gui.IqBarWidget;
import com.yori3o.yo_trash.common.client.model.Boss;
import com.yori3o.yo_trash.common.client.render.BossProjectileRenderer;
import com.yori3o.yo_trash.common.client.render.BossRenderer;
import com.yori3o.yo_trash.common.config.ClientConfig;
import com.yori3o.yo_trash.common.init.EntityRegistry;
import com.yori3o.yo_trash.common.sound.SoundRegistry;
import com.yori3o.yo_trash.impl.PlatformKeyMappingRegistry;




public class YoTrashClient {


    public static final Category YO_TRASH_CATEGORY = new Category(Identifier.fromNamespaceAndPath("yo_trash", "yo_trash"));

    public static final KeyMapping REMOVE = new KeyMapping(
        "key.yo_trash.remove",
        InputConstants.Type.KEYSYM,
        InputConstants.UNKNOWN.getValue(),
        YO_TRASH_CATEGORY
    );
    
    public static boolean removeKeyWasDown;

    public static final Random RANDOM = new Random();

    public static boolean bossNear = false;
    public static boolean secondPhase = false;
    public static int musicCooldown = 0;
    public static int MUSIC_LENGTH_TICKS = 2600;

    public static SoundInstance bossMusic;
    public static SoundInstance bossMusicAfter;
    
    public static boolean afterBossMusic = false;
    public static int afterBossMusicTicksLeft = 5920;


    public static void init() {
        PlatformKeyMappingRegistry.registerKeyMapping(REMOVE);

        ClientConfig.HANDLER.load();

        HudElementRegistry.addLast(
            Identifier.fromNamespaceAndPath("yo_trash", "fff"),
            FFFWidget::render
        );
        HudElementRegistry.addLast(
            Identifier.fromNamespaceAndPath("yo_trash", "iq_bar"),
            IqBarWidget::extractRenderState
        );

        new Bullshit(Identifier.fromNamespaceAndPath("frogs_fishes_flies", "textures/frog1.png"), SoundRegistry.FROG, 512, 333);
        new Bullshit(Identifier.fromNamespaceAndPath("frogs_fishes_flies", "textures/frog2.png"), SoundRegistry.FROG, 512, 376);
        new Bullshit(Identifier.fromNamespaceAndPath("frogs_fishes_flies", "textures/fish1.png"), SoundRegistry.FISH, 348, 512);
        new Bullshit(Identifier.fromNamespaceAndPath("frogs_fishes_flies", "textures/fish2.png"), SoundRegistry.FISH, 512, 287);
        new Bullshit(Identifier.fromNamespaceAndPath("frogs_fishes_flies", "textures/fish3.png"), SoundRegistry.FISH, 512, 354);
        new Bullshit(Identifier.fromNamespaceAndPath("frogs_fishes_flies", "textures/fly1.png"), SoundRegistry.FLY, 512, 320);
        new Bullshit(Identifier.fromNamespaceAndPath("frogs_fishes_flies", "textures/fly2.png"), SoundRegistry.FLY, 264, 191);

        ModelLayerRegistry.registerModelLayer(Boss.LAYER_LOCATION, Boss::createBodyLayer);

        EntityRenderers.register(
            EntityRegistry.BOSS_ENTITY.get(), 
            BossRenderer::new
        );

        EntityRenderers.register(
            EntityRegistry.BOSS_PROJECTILE.get(), 
            BossProjectileRenderer::new
        );

        ClientTickEvents.START_CLIENT_TICK.register((minecraft) -> {

            if (bossNear) {
                if (musicCooldown > 0) {
                    musicCooldown--;
                } else {
                    musicCooldown = MUSIC_LENGTH_TICKS;
                    Minecraft.getInstance().getMusicManager().stopPlaying();
                    if (secondPhase) {
                        bossMusic = SimpleSoundInstance.forMusic(SoundRegistry.BOSS_BATTLE_2);
                    } else {
                        bossMusic = SimpleSoundInstance.forMusic(SoundRegistry.BOSS_BATTLE);
                    }
                    Minecraft.getInstance().getSoundManager().play(bossMusic);
                }
            }

            if (afterBossMusic) {
                if (afterBossMusicTicksLeft <= 0) {
                    afterBossMusic = false;
                } else {
                    afterBossMusicTicksLeft--;
                }
            }

            if (ClientConfig.HANDLER.instance().showPicturesOnScreen) {
                double chance = 0.00005; // 0.1% в секунду
                if (IqHandler.isMoron) chance *= 2D;
                if (IqHandler.isDumbfuck) chance *= 16D;
                if (RANDOM.nextDouble() < chance) {
                    createBullshit();
                }
            }

            boolean down = REMOVE.isDown();
            if (down && !removeKeyWasDown) {
                /*for (Bullshit bullshit : Bullshit.allBullshits) {
                    bullshit.enabled = false;
                }*/
               if (!Bullshit.activeBullshits.isEmpty()) Bullshit.activeBullshits.getLast().remove();
            }

            removeKeyWasDown = down;
        });

        ClientTickEvents.START_LEVEL_TICK.register((minecraft) -> {
            IqHandler.tick();
            ClientBossBattle.tick();
        });
    }

    public static void createBullshit() {
        Bullshit bullshit = Bullshit.allBullshits.get( (int) ((double)Bullshit.allBullshits.size() * RANDOM.nextDouble()) );
        bullshit.enable();
        Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forUI(bullshit.SOUND_EVENT, 1.0F));
    }
}
