package com.yori3o.yo_trash.common.block;


import net.minecraft.world.level.block.state.BlockBehaviour;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.Block;



public class ShmurdakBlock extends Block {

    public static final MapCodec<ShmurdakBlock> CODEC = simpleCodec(ShmurdakBlock::new);

    @Override
    public MapCodec<ShmurdakBlock> codec() {
        return CODEC;
    }
    public ShmurdakBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }


}