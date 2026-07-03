package com.yori3o.yo_trash.common.block;


import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.core.particles.ParticleTypes;

import com.yori3o.yo_trash.common.client.IqHandler;
import com.yori3o.yo_trash.common.init.BlockRegistry;
import com.yori3o.yo_trash.common.init.ItemRegistry;



public class FiveTowerBlockEntity extends BlockEntity {


    public FiveTowerBlockEntity(BlockPos pos, BlockState state) {
        super(BlockRegistry.FIVE_TOWER_ENTITY, pos, state); 
    }

    // 💡 Статический метод, который вызывается тикером каждые 60 тиков (на сервере)
    public static void serverTick(Level level, BlockPos pos, BlockState state, FiveTowerBlockEntity blockEntity) {
    }

    // 💡 Статический метод для тика Block Entity на стороне КЛИЕНТА (для частиц)
    public static void clientTick(Level level, BlockPos pos, BlockState state, FiveTowerBlockEntity blockEntity) {
        // Интервал: каждые 4 тика (5 раз в секунду)
        if (level.getGameTime() % 5 != 0) {
            return;
        }

        // 1. Координаты для спавна частиц (смещение немного вверх и рандомно)
        double x = pos.getX() + 0.2 + (level.getRandom().nextDouble() - 0.20);
        double y = pos.getY() + 1.7/*  + level.getRandom().nextDouble() * 0.2*/;
        double z = pos.getZ() + 0.2 + (level.getRandom().nextDouble() - 0.20);


        level.addParticle(
            ParticleTypes.WITCH, 
            x, y, z, 
            0.0D, 0.02D, 0.0D 
        );

        if (level.getGameTime() % 140 != 0) {
            return;
        }
        if (!pos.closerThan(Minecraft.getInstance().player.blockPosition(), 72)) return;
        if (Minecraft.getInstance().player.getItemBySlot(EquipmentSlot.HEAD).is(ItemRegistry.TINFOIL_HAT)
            || Minecraft.getInstance().player.getItemBySlot(EquipmentSlot.HEAD).is(ItemRegistry.SUPER_GAS_MASK)) return;

        IqHandler.decreaseFiveTower(level.getGameTime());
    }
}