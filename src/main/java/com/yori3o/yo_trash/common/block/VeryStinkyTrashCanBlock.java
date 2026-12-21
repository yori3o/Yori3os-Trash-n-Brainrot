package com.yori3o.yo_trash.common.block;


import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.pathfinder.PathComputationType;

import com.mojang.serialization.MapCodec;
import com.yori3o.yo_trash.common.init.BlockRegistry;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.Level;



public class VeryStinkyTrashCanBlock extends HorizontalDirectionalBlock implements EntityBlock {

    //? if <26.3 {
    public static final MapCodec<StinkyTrashCanBlock> CODEC = simpleCodec(StinkyTrashCanBlock::new);
    //? }

    //? if <26.3 {
    @Override
    public MapCodec<StinkyTrashCanBlock> codec() {
        return CODEC;
    }
    //? }
    public VeryStinkyTrashCanBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public BlockState getStateForPlacement(net.minecraft.world.item.context.BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new VeryStinkyTrashCanBlockEntity(pos, state);
    }

    @Override
    protected boolean isPathfindable(final BlockState state, final PathComputationType type) {
        return false;
    }


    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide()) {
            return createTickerHelper(type, BlockRegistry.VERY_STINKY_TRASH_CAN_ENTITY, VeryStinkyTrashCanBlockEntity::clientTick);
        }

        // Убеждаемся, что Block Entity Type совпадает, и передаем ссылку на наш serverTick
        return createTickerHelper(type, BlockRegistry.VERY_STINKY_TRASH_CAN_ENTITY, VeryStinkyTrashCanBlockEntity::serverTick);
    }

    // Вспомогательный метод (как в классе Block), помогает указать правильный тикер
    @SuppressWarnings("unchecked")
    protected static <E extends BlockEntity, A extends BlockEntity> BlockEntityTicker<A> createTickerHelper(
            BlockEntityType<A> blockEntityType,
            BlockEntityType<E> expectedType,
            BlockEntityTicker<? super E> ticker) {
        return expectedType == blockEntityType ? (BlockEntityTicker<A>)ticker : null;
    }

}
