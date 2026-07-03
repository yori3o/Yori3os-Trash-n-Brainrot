package com.yori3o.yo_trash.common.network;


import com.yori3o.yo_trash.impl.PlatformNetworkHelper;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;




public class ServerSender {

    public static void bossEventUse(Player player, boolean yes, boolean secondPhase) {

        BossEventPayload payload = new BossEventPayload(
                yes, secondPhase
        );

        PlatformNetworkHelper.sendToPlayer((ServerPlayer)player, payload);
    }

    public static void beforeBattle(Player player, BlockPos altarPos) {

        BeforeBattlePayload payload = new BeforeBattlePayload(
                altarPos
        );

        PlatformNetworkHelper.sendToPlayer((ServerPlayer)player, payload);
    }

    public static void bossKilled(Player player) {

        BossKilledPayload payload = new BossKilledPayload(
        );

        PlatformNetworkHelper.sendToPlayer((ServerPlayer)player, payload);
    }

    public static void activateBullshit(Player player) {

        BullshitPayload payload = new BullshitPayload(
        );

        PlatformNetworkHelper.sendToPlayer((ServerPlayer)player, payload);
    }
}
