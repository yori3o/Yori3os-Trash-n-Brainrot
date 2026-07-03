package com.yori3o.yo_trash.common;


import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
//import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.world.level.Level;

import com.yori3o.yo_trash.common.entity.BossEntity;
import com.yori3o.yo_trash.common.init.BlockRegistry;
import com.yori3o.yo_trash.common.init.EntityRegistry;
import com.yori3o.yo_trash.common.init.ItemRegistry;
import com.yori3o.yo_trash.common.item.ArmorTier;
import com.yori3o.yo_trash.common.network.ClientPacketReceiver;
import com.yori3o.yo_trash.common.server.BossBattle;
import com.yori3o.yo_trash.common.server.SpellHandler;
import com.yori3o.yo_trash.common.sound.SoundRegistry;
import com.yori3o.yo_trash.impl.CreativeTabRegistry;
import com.yori3o.yo_trash.impl.PlatformUtil;



public class YoTrash implements ModInitializer {
	public static final String MOD_ID = "yo_trash";
    

	@Override
	public void onInitialize() {
        
        BlockRegistry.register();
        ArmorTier.register();
        ItemRegistry.register();
        CreativeTabRegistry.register();
        SoundRegistry.register();
        EntityRegistry.register();

        ClientPacketReceiver.registerPackets();

        FabricDefaultAttributeRegistry.register(
            EntityRegistry.BOSS_ENTITY.get(),
            BossEntity.createAttributes()
        );

        ServerTickEvents.START_LEVEL_TICK.register((serverLevel) -> {
            if (serverLevel.dimension() == Level.OVERWORLD) BossBattle.tick();
            SpellHandler.tick(serverLevel);
        });

        ServerLifecycleEvents.SERVER_STARTED.register((minecraftServer) -> {
            BossBattle.load(minecraftServer);
        });

        //PlayerBlockBreakEvents.

        if (PlatformUtil.isClient()) {
            YoTrashClient.init();
        }
        
	}
}