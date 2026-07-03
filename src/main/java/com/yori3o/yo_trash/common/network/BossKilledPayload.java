package com.yori3o.yo_trash.common.network;


import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.Identifier;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;



public record BossKilledPayload() implements CustomPacketPayload {

    public static final Type<BossKilledPayload> TYPE =
            new Type<>(Identifier.fromNamespaceAndPath("yo_trash", "boss_killed"));

    public static final StreamCodec<FriendlyByteBuf, BossKilledPayload> CODEC =
            StreamCodec.of(
                (buf, payload) -> {
                },
                buf -> new BossKilledPayload(
                )
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
