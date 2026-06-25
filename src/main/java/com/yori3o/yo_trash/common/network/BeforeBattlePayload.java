package com.yori3o.yo_trash.common.network;


import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.Identifier;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;



public record BeforeBattlePayload(BlockPos pos) implements CustomPacketPayload {

    public static final Type<BeforeBattlePayload> TYPE =
            new Type<>(Identifier.fromNamespaceAndPath("yo_trash", "before_battle"));

    public static final StreamCodec<FriendlyByteBuf, BeforeBattlePayload> CODEC =
            StreamCodec.of(
                (buf, payload) -> {
                    buf.writeBlockPos(payload.pos());
                },
                buf -> new BeforeBattlePayload(
                    buf.readBlockPos()
                )
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
