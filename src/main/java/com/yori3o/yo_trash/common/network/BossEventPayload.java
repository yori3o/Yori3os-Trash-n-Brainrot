package com.yori3o.yo_trash.common.network;


import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.Identifier;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;



public record BossEventPayload(boolean yes, boolean secondPhase) implements CustomPacketPayload {

    public static final Type<BossEventPayload> TYPE =
            new Type<>(Identifier.fromNamespaceAndPath("yo_trash", "boss_event"));

    public static final StreamCodec<FriendlyByteBuf, BossEventPayload> CODEC =
            StreamCodec.of(
                (buf, payload) -> {
                    buf.writeBoolean(payload.yes());
                    buf.writeBoolean(payload.secondPhase());
                },
                buf -> new BossEventPayload(
                    buf.readBoolean(),
                    buf.readBoolean()
                )
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
