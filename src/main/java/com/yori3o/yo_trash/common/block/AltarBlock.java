//? if >=26.1 {
package com.yori3o.yo_trash.common.block;


import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.BlockHitResult;

import com.mojang.serialization.MapCodec;
import com.yori3o.yo_trash.common.init.ItemRegistry;
import com.yori3o.yo_trash.common.server.BossBattle;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;



public class AltarBlock extends Block {

    //? if <26.3 {
    public static final MapCodec<AltarBlock> CODEC = simpleCodec(AltarBlock::new);
    //? }

    //? if <26.3 {
    @Override
    public MapCodec<AltarBlock> codec() {
        return CODEC;
    }
    //? }
    public AltarBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useItemOn(final ItemStack itemStack, final BlockState state, final Level level, final BlockPos pos, final Player player, final InteractionHand hand, final BlockHitResult hitResult) {
        if (!level.isClientSide()) {
            if (itemStack.is(ItemRegistry.SHMURDAK)) {
                if (BossBattle.startBattle(pos, level, itemStack)) {
                    return InteractionResult.SUCCESS_SERVER;
                } else {
                    player.sendOverlayMessage(Component.translatable("message.yo_trash.cant_summon_boss"));
                    return InteractionResult.PASS;
                }
            }
        }
        return InteractionResult.PASS;
    }

    @Override
    public BlockState getStateForPlacement(net.minecraft.world.item.context.BlockPlaceContext context) {
        return this.defaultBlockState();
    }


    @Override
    protected boolean isPathfindable(final BlockState state, final PathComputationType type) {
        return false;
    }

}
//? } else {
//package com.yori3o.yo_trash.common.block;
//
//
//import net.minecraft.world.level.block.state.BlockBehaviour;
//import net.minecraft.world.level.pathfinder.PathComputationType;
//import net.minecraft.world.phys.BlockHitResult;
//
//import com.mojang.serialization.MapCodec;
//import com.yori3o.yo_trash.common.init.ItemRegistry;
//import com.yori3o.yo_trash.common.server.BossBattle;
//
//import net.minecraft.world.level.block.state.BlockState;
//import net.minecraft.core.BlockPos;
//import net.minecraft.network.chat.Component;
//import net.minecraft.world.InteractionHand;
//import net.minecraft.world.InteractionResultHolder;
//import net.minecraft.world.ItemInteractionResult;
//import net.minecraft.world.entity.player.Player;
//import net.minecraft.world.item.ItemStack;
//import net.minecraft.world.level.Level;
//import net.minecraft.world.level.block.Block;
//
//
//
//public class AltarBlock extends Block {
//
//    public static final MapCodec<AltarBlock> CODEC = simpleCodec(AltarBlock::new);
//
//    @Override
//    public MapCodec<AltarBlock> codec() {
//        return CODEC;
//    }
//    public AltarBlock(BlockBehaviour.Properties properties) {
//        super(properties);
//    }
//
//    @Override
//    protected ItemInteractionResult useItemOn(final ItemStack itemStack, final BlockState state, final Level level, final BlockPos pos, final Player player, final InteractionHand hand, final BlockHitResult hitResult) {
//        if (!level.isClientSide()) {
//            if (itemStack.is(ItemRegistry.SHMURDAK)) {
//                if (BossBattle.startBattle(pos, level, itemStack)) {
//                    return ItemInteractionResult.SUCCESS;
//                } else {
//                    player.sendSystemMessage(Component.translatable("message.yo_trash.cant_summon_boss"));
//                    return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
//                }
//            }
//        }
//        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
//    }
//
//    @Override
//    public BlockState getStateForPlacement(net.minecraft.world.item.context.BlockPlaceContext context) {
//        return this.defaultBlockState();
//    }
//
//
//    @Override
//    protected boolean isPathfindable(final BlockState state, final PathComputationType type) {
//        return false;
//    }
//
//}
//? }
