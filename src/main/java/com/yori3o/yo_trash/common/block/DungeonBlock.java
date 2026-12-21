//? if >=26.1 {
package com.yori3o.yo_trash.common.block;


import net.minecraft.world.level.block.state.BlockBehaviour;

import com.mojang.serialization.MapCodec;
import com.yori3o.yo_trash.common.server.BossBattle;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;



public class DungeonBlock extends Block {

    //? if <26.3 {
    public static final MapCodec<DungeonBlock> CODEC = simpleCodec(DungeonBlock::new);
    //? }

    //? if <26.3 {
    @Override
    public MapCodec<DungeonBlock> codec() {
        return CODEC;
    }
    //? }
    public DungeonBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    protected float getDestroyProgress(final BlockState state, final Player player, final BlockGetter level, final BlockPos pos) {
        if (BossBattle.killedOnce) {
            return super.getDestroyProgress(state, player, level, pos);
        } else {
            player.sendOverlayMessage(Component.translatable("message.yo_trash.cant_break"));
            return 0f;
        }
    }

}
//? } else {
//package com.yori3o.yo_trash.common.block;
//
//
//import net.minecraft.world.level.block.state.BlockBehaviour;
//
//import com.mojang.serialization.MapCodec;
//import com.yori3o.yo_trash.common.server.BossBattle;
//
//import net.minecraft.world.level.block.state.BlockState;
//import net.minecraft.core.BlockPos;
//import net.minecraft.network.chat.Component;
//import net.minecraft.world.entity.player.Player;
//import net.minecraft.world.level.BlockGetter;
//import net.minecraft.world.level.block.Block;
//
//
//
//public class DungeonBlock extends Block {
//
//    public static final MapCodec<DungeonBlock> CODEC = simpleCodec(DungeonBlock::new);
//
//    @Override
//    public MapCodec<DungeonBlock> codec() {
//        return CODEC;
//    }
//    public DungeonBlock(BlockBehaviour.Properties properties) {
//        super(properties);
//    }
//
//    @Override
//    protected float getDestroyProgress(final BlockState state, final Player player, final BlockGetter level, final BlockPos pos) {
//        if (BossBattle.killedOnce) {
//            return super.getDestroyProgress(state, player, level, pos);
//        } else {
//            player.sendSystemMessage(Component.translatable("message.yo_trash.cant_break"));
//            return 0f;
//        }
//    }
//
//}
//? }
