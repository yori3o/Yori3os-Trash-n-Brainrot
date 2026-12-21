package com.yori3o.yo_trash.common.block;


import net.minecraft.world.level.block.state.BlockBehaviour;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.Block;



public class ShmurdakBlock extends Block {

    //? if <26.3 {
    public static final MapCodec<ShmurdakBlock> CODEC = simpleCodec(ShmurdakBlock::new);
    //? }

    //? if <26.3 {
    @Override
    public MapCodec<ShmurdakBlock> codec() {
        return CODEC;
    }
    //? }
    public ShmurdakBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }


}
