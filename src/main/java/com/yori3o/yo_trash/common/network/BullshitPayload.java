package com.yori3o.yo_trash.common.network;


import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.Identifier;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;



public record BullshitPayload() implements CustomPacketPayload {

    public static final Type<BullshitPayload> TYPE =
            new Type<>(Identifier.fromNamespaceAndPath("yo_trash", "bullshit"));

    public static final StreamCodec<FriendlyByteBuf, BullshitPayload> CODEC =
            StreamCodec.of(
                (buf, payload) -> {
                },
                buf -> new BullshitPayload(
                )
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
