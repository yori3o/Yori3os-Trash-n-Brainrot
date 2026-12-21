package com.yori3o.yo_trash.common.block;


import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Map;

import com.mojang.serialization.MapCodec;
import com.yori3o.yo_trash.common.init.BlockRegistry;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;



public class FiveTowerBlock extends HorizontalDirectionalBlock implements EntityBlock {

    //? if <26.3 {
    public static final MapCodec<FiveTowerBlock> CODEC = simpleCodec(FiveTowerBlock::new);
    //? }
    public static final Map<Direction.Axis, VoxelShape> SHAPES;
    public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;

    //? if <26.3 {
    @Override
    public MapCodec<FiveTowerBlock> codec() {
        return CODEC;
    }
    //? }
    public FiveTowerBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    protected VoxelShape getShape(
            BlockState state,
            BlockGetter level,
            BlockPos pos,
            CollisionContext context
    ) {
        return SHAPES.get(state.getValue(FACING).getAxis());
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public BlockState getStateForPlacement(net.minecraft.world.item.context.BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection());
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new FiveTowerBlockEntity(pos, state);
    }

    @Override
    protected boolean isPathfindable(final BlockState state, final PathComputationType type) {
        return false;
    }

    @Override
    protected BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    protected BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }


    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide()) {
            return createTickerHelper(type, BlockRegistry.FIVE_TOWER_ENTITY, FiveTowerBlockEntity::clientTick);
        }

        // Убеждаемся, что Block Entity Type совпадает, и передаем ссылку на наш serverTick
        return createTickerHelper(type, BlockRegistry.FIVE_TOWER_ENTITY, FiveTowerBlockEntity::serverTick);
    }

    // Вспомогательный метод (как в классе Block), помогает указать правильный тикер
    @SuppressWarnings("unchecked")
    protected static <E extends BlockEntity, A extends BlockEntity> BlockEntityTicker<A> createTickerHelper(
            BlockEntityType<A> blockEntityType,
            BlockEntityType<E> expectedType,
            BlockEntityTicker<? super E> ticker) {
        return expectedType == blockEntityType ? (BlockEntityTicker<A>)ticker : null;
    }

    static {
        SHAPES = Map.of(
                Direction.Axis.X,
                Shapes.or(
                        Block.box(3.5, 0, 3.5, 12.5, 16, 12.5),
                        Block.box(6, 16, 1.5, 10, 32, 14.5)
                ),

                Direction.Axis.Z,
                Shapes.or(
                        Block.box(3.5, 0, 3.5, 12.5, 16, 12.5),
                        Block.box(1.5, 16, 6, 14.5, 32, 10)
                )
        );
    }

}
