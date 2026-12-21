package com.yori3o.yo_trash.common.network;

import com.yori3o.yo_trash.impl.PlatformNetworkHelper;

public final class ClientPacketReceiver {
    private ClientPacketReceiver() {}

    public static void registerPackets() {
        PlatformNetworkHelper.registerS2C(BossEventPayload.TYPE, BossEventPayload.CODEC,
            (payload, context) -> ClientPacketHandlers.handle(payload));
        PlatformNetworkHelper.registerS2C(BeforeBattlePayload.TYPE, BeforeBattlePayload.CODEC,
            (payload, context) -> ClientPacketHandlers.handle(payload));
        PlatformNetworkHelper.registerS2C(BossKilledPayload.TYPE, BossKilledPayload.CODEC,
            (payload, context) -> ClientPacketHandlers.handle(payload));
        PlatformNetworkHelper.registerS2C(BullshitPayload.TYPE, BullshitPayload.CODEC,
            (payload, context) -> ClientPacketHandlers.handle(payload));
    }
}
