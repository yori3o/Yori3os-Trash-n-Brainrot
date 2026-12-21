//? if fabric {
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
//? } else {
//package com.yori3o.yo_trash.common;
//
//
//import net.minecraft.world.level.Level;
//
//import com.yori3o.yo_trash.common.entity.BossEntity;
//import com.yori3o.yo_trash.common.init.BlockRegistry;
//import com.yori3o.yo_trash.common.init.EntityRegistry;
//import com.yori3o.yo_trash.common.init.ItemRegistry;
//import com.yori3o.yo_trash.common.item.ArmorTier;
//import com.yori3o.yo_trash.common.network.ClientPacketReceiver;
//import com.yori3o.yo_trash.common.server.BossBattle;
//import com.yori3o.yo_trash.common.server.SpellHandler;
//import com.yori3o.yo_trash.common.sound.SoundRegistry;
//import com.yori3o.yo_trash.impl.CreativeTabRegistry;
//import com.yori3o.yo_trash.impl.PlatformUtil;
//
//
//
//import com.yori3o.yo_trash.impl.PlatformNetworkHelper;
//import net.minecraft.core.registries.Registries;
//import net.neoforged.bus.api.IEventBus;
//import net.neoforged.fml.common.Mod;
//import net.neoforged.neoforge.common.NeoForge;
//import net.neoforged.neoforge.registries.RegisterEvent;
//import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
//import net.neoforged.neoforge.event.server.ServerStartedEvent;
//import net.neoforged.neoforge.event.tick.LevelTickEvent;
//import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
//
//@Mod(YoTrash.MOD_ID)
//public final class YoTrash {
//    public static final String MOD_ID = "yo_trash";
//
//    public YoTrash(IEventBus bus) {
//        bus.addListener((RegisterEvent event) -> {
//            var key = event.getRegistryKey();
//            if (key.equals(Registries.BLOCK)) BlockRegistry.register();
//            if (key.equals(Registries.ITEM)) {
//                ArmorTier.register();
//                ItemRegistry.register();
//            }
//            if (key.equals(Registries.SOUND_EVENT)) SoundRegistry.register();
//            if (key.equals(Registries.ENTITY_TYPE)) EntityRegistry.register();
//            if (key.equals(Registries.CREATIVE_MODE_TAB)) CreativeTabRegistry.register();
//        });
//        bus.addListener((EntityAttributeCreationEvent event) ->
//            event.put(EntityRegistry.BOSS_ENTITY.get(), BossEntity.createAttributes().build()));
//        bus.addListener((RegisterPayloadHandlersEvent event) -> {
//            PlatformNetworkHelper.init(event);
//            ClientPacketReceiver.registerPackets();
//        });
//        NeoForge.EVENT_BUS.addListener((ServerStartedEvent event) -> BossBattle.load(event.getServer()));
//        NeoForge.EVENT_BUS.addListener((LevelTickEvent.Pre event) -> {
//            if (event.getLevel() instanceof net.minecraft.server.level.ServerLevel level) {
//                if (level.dimension() == Level.OVERWORLD) BossBattle.tick();
//                SpellHandler.tick(level);
//            }
//        });
//    }
//}
//? }
