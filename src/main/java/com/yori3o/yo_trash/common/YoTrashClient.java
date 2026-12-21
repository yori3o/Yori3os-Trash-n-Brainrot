package com.yori3o.yo_trash.common;

import net.minecraft.client.KeyMapping;
//? if >=26.1 {
import net.minecraft.client.KeyMapping.Category;
//? }
import net.minecraft.client.Minecraft;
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
//? if fabric {
import com.yori3o.yo_trash.impl.PlatformKeyMappingRegistry;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
//? if >=26.1 {
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
//? } else {
/*import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
*///? }
//? } else {
/*import net.neoforged.neoforge.client.event.*;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.api.distmarker.Dist;

@EventBusSubscriber(modid = YoTrash.MOD_ID, value = Dist.CLIENT)
*///? }
public class YoTrashClient {
    //? if >=26.1 {
    public static final Category YO_TRASH_CATEGORY = new Category(Identifier.fromNamespaceAndPath("yo_trash", "yo_trash"));
    //? } else {
    /*public static final String YO_TRASH_CATEGORY = "category.yo_trash";
    *///? }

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

    private static void loadClient() {
        ClientConfig.HANDLER.load();
        new Bullshit(Identifier.fromNamespaceAndPath("frogs_fishes_flies", "textures/frog1.png"), SoundRegistry.FROG, 512, 333);
        new Bullshit(Identifier.fromNamespaceAndPath("frogs_fishes_flies", "textures/frog2.png"), SoundRegistry.FROG, 512, 376);
        new Bullshit(Identifier.fromNamespaceAndPath("frogs_fishes_flies", "textures/fish1.png"), SoundRegistry.FISH, 348, 512);
        new Bullshit(Identifier.fromNamespaceAndPath("frogs_fishes_flies", "textures/fish2.png"), SoundRegistry.FISH, 512, 287);
        new Bullshit(Identifier.fromNamespaceAndPath("frogs_fishes_flies", "textures/fish3.png"), SoundRegistry.FISH, 512, 354);
        new Bullshit(Identifier.fromNamespaceAndPath("frogs_fishes_flies", "textures/fly1.png"), SoundRegistry.FLY, 512, 320);
        new Bullshit(Identifier.fromNamespaceAndPath("frogs_fishes_flies", "textures/fly2.png"), SoundRegistry.FLY, 264, 191);
    }

    //? if fabric {
    public static void init() {
        PlatformKeyMappingRegistry.registerKeyMapping(REMOVE);
        loadClient();
        //? if >=26.1 {
        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("yo_trash", "fff"), FFFWidget::render);
        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath("yo_trash", "iq_bar"), IqBarWidget::extractRenderState);
        ModelLayerRegistry.registerModelLayer(Boss.LAYER_LOCATION, Boss::createBodyLayer);
        //? } else {
        /*HudRenderCallback.EVENT.register(FFFWidget::render);
        HudRenderCallback.EVENT.register(IqBarWidget::render);
        EntityModelLayerRegistry.registerModelLayer(Boss.LAYER_LOCATION, Boss::createBodyLayer);
        *///? }

        com.yori3o.yo_trash.impl.PlatformEntityRendererRegistry.registerEntityRenderer(
            EntityRegistry.BOSS_ENTITY.get(),
            BossRenderer::new
        );

        com.yori3o.yo_trash.impl.PlatformEntityRendererRegistry.registerEntityRenderer(
            EntityRegistry.BOSS_PROJECTILE.get(),
            BossProjectileRenderer::new
        );
        ClientTickEvents.START_CLIENT_TICK.register(client -> tickClient());
        //? if >=26.1 {
        ClientTickEvents.START_LEVEL_TICK.register(level -> tickLevel());
        //? } else {
        /*ClientTickEvents.START_WORLD_TICK.register(level -> tickLevel());
        *///? }
    }
    //? } else {
    /*@SubscribeEvent
    public static void keys(RegisterKeyMappingsEvent event) {
        event.register(REMOVE);
        loadClient();
    }

    @SubscribeEvent
    public static void layers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(Boss.LAYER_LOCATION, Boss::createBodyLayer);
    }

    @SubscribeEvent
    public static void renderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(EntityRegistry.BOSS_ENTITY.get(), BossRenderer::new);
        event.registerEntityRenderer(EntityRegistry.BOSS_PROJECTILE.get(), BossProjectileRenderer::new);
    }

    @SubscribeEvent
    public static void hud(RegisterGuiLayersEvent event) {
        event.registerAboveAll(Identifier.fromNamespaceAndPath("yo_trash", "fff"), FFFWidget::render);
        event.registerAboveAll(Identifier.fromNamespaceAndPath("yo_trash", "iq_bar"), IqBarWidget::extractRenderState);
    }

    @SubscribeEvent
    public static void tick(ClientTickEvent.Pre event) {
        tickClient();
        var client = Minecraft.getInstance();
        if (client.level != null && client.player != null && !client.isPaused()) tickLevel();
    }
    *///? }

    private static void tickLevel() {
        IqHandler.tick();
        ClientBossBattle.tick();
    }

    private static void tickClient() {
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
        if (down && !removeKeyWasDown && !Bullshit.activeBullshits.isEmpty()) {
            Bullshit.activeBullshits.getLast().remove();
        }
        removeKeyWasDown = down;
    }

    public static void createBullshit() {
        if (Bullshit.allBullshits.isEmpty()) return;
        Bullshit bullshit = Bullshit.allBullshits.get(RANDOM.nextInt(Bullshit.allBullshits.size()));
        bullshit.enable();
        Minecraft.getInstance().getSoundManager().play(SimpleSoundInstance.forUI(bullshit.SOUND_EVENT, 1.0F));
    }
}
