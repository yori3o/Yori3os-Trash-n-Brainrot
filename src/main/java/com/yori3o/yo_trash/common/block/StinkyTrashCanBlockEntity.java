//? if >=26.1 {
package com.yori3o.yo_trash.common.block;


import net.minecraft.world.level.block.state.BlockState;
import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.particles.ParticleTypes;

import com.yori3o.yo_trash.common.init.BlockRegistry;
import com.yori3o.yo_trash.common.init.ItemRegistry;



public class StinkyTrashCanBlockEntity extends BlockEntity {

    private static final double EFFECT_RANGE = 5.0; // Радиус 6 блоков
    private static final int TICK_INTERVAL = 60; // 3 секунды * 20 тиков/сек = 60 тиков
    private static final int DURATION = 180; // 9 секунд
    private static final int DURATION_SMALL = 119; // 5.5 секунд


    public StinkyTrashCanBlockEntity(BlockPos pos, BlockState state) {
        super(BlockRegistry.STINKY_TRASH_CAN_ENTITY, pos, state);
    }

    // 💡 Статический метод, который вызывается тикером каждые 60 тиков (на сервере)
    public static void serverTick(Level level, BlockPos pos, BlockState state, StinkyTrashCanBlockEntity blockEntity) {
        // Проверка: это должно быть ServerLevel (чтобы убедиться, что это сервер)
        if (!(level instanceof ServerLevel serverLevel)) {
            return;
        }

        // 1. Разреженный тик: проверка только каждые 60 тиков
        if (serverLevel.getGameTime() % TICK_INTERVAL != 0) {
            return;
        }

        double effectRange = EFFECT_RANGE;
        int duration = DURATION;
        int durationSmall = DURATION_SMALL;

        // 2. Поиск живых сущностей (мобов, животных, игроков) в радиусе 6 блоков
        AABB area = new AABB(pos).inflate(effectRange); // Расширяем AABB вокруг блока
        List<LivingEntity> entitiesInRange = serverLevel.getEntitiesOfClass(
            LivingEntity.class, // ⬅️ Ищем все живые сущности, а не только игроков
            area,
            (entity) -> entity.isAlive() // Фильтр: только живые
        );

        // 3. Обработка эффектов
        for (LivingEntity entity : entitiesInRange) {

            if (entity instanceof ServerPlayer player) {
                ItemStack helmet = player.getItemBySlot(EquipmentSlot.HEAD);
                boolean hasMask = helmet.is(ItemRegistry.MASK);
                boolean hasGasMask = helmet.is(ItemRegistry.GAS_MASK)|| helmet.is(ItemRegistry.SUPER_GAS_MASK);

                // Если мы хотим полностью отключить эффект, если надет противогаз:
                if (hasGasMask) {
                    continue;
                }
                if (hasMask) {
                    // Отравление (Poison)
                    MobEffectInstance poison = new MobEffectInstance(
                        MobEffects.POISON,
                        durationSmall,
                        0,
                        true, // ambient: не отображается в инвентаре (не обязательно, но часто используется)
                        false // showParticles: нет частиц
                    );
                    player.addEffect(poison);

                    // Тошнота (Nausea/Confusion)
                    MobEffectInstance nausea = new MobEffectInstance(
                        MobEffects.NAUSEA,
                        durationSmall,
                        0,
                        true,
                        false
                    );
                    player.addEffect(nausea);

                } else {
                    // Отравление (Poison)
                    MobEffectInstance poison = new MobEffectInstance(
                        MobEffects.POISON,
                        duration,
                        1,
                        true, // ambient: не отображается в инвентаре (не обязательно, но часто используется)
                        false // showParticles: нет частиц
                    );
                    player.addEffect(poison);

                    // Тошнота (Nausea/Confusion)
                    MobEffectInstance nausea = new MobEffectInstance(
                        MobEffects.NAUSEA,
                        duration,
                        0,
                        true,
                        false
                    );
                    player.addEffect(nausea);

                    MobEffectInstance slowness = new MobEffectInstance(
                        MobEffects.SLOWNESS,
                        duration,
                        0,
                        true,
                        false
                    );
                    player.addEffect(slowness);
                }
            } else {
                    MobEffectInstance poison = new MobEffectInstance(
                        MobEffects.POISON,
                        duration,
                        0,
                        true,
                        false
                    );
                    entity.addEffect(poison);

                    MobEffectInstance slowness = new MobEffectInstance(
                        MobEffects.SLOWNESS,
                        duration,
                        0,
                        true,
                        false
                    );
                    entity.addEffect(slowness);
            }


        }
    }

    // 💡 Статический метод для тика Block Entity на стороне КЛИЕНТА (для частиц)
    public static void clientTick(Level level, BlockPos pos, BlockState state, StinkyTrashCanBlockEntity blockEntity) {
        // Интервал: каждые 4 тика (5 раз в секунду)
        if (level.getGameTime() % 4 != 0) {
            return;
        }

        // 1. Координаты для спавна частиц (смещение немного вверх и рандомно)
        double x = pos.getX() + level.getRandom().nextDouble();
        double y = pos.getY() + 0.8D + level.getRandom().nextDouble() * 0.2D;
        double z = pos.getZ() + level.getRandom().nextDouble();

        // Спавним одну частицу (зеленая вонь)
        level.addParticle(
            ParticleTypes.SNEEZE, // Тип частицы (выберите, какой вам больше нравится)
            x, y, z, // Позиция
            0.0D, 0.05D, 0.0D // Скорость (немного вверх)
        );

    }
}
//? } else {
//package com.yori3o.yo_trash.common.block;
//
//
//import net.minecraft.world.level.block.state.BlockState;
//import java.util.List;
//
//import net.minecraft.core.BlockPos;
//import net.minecraft.server.level.ServerLevel;
//import net.minecraft.server.level.ServerPlayer;
//import net.minecraft.world.effect.MobEffectInstance;
//import net.minecraft.world.effect.MobEffects;
//import net.minecraft.world.entity.EquipmentSlot;
//import net.minecraft.world.entity.LivingEntity;
//import net.minecraft.world.item.ItemStack;
//import net.minecraft.world.level.Level;
//import net.minecraft.world.level.block.entity.BlockEntity;
//import net.minecraft.world.phys.AABB;
//import net.minecraft.core.particles.ParticleTypes;
//
//import com.yori3o.yo_trash.common.init.BlockRegistry;
//import com.yori3o.yo_trash.common.init.ItemRegistry;
//
//
//
//public class StinkyTrashCanBlockEntity extends BlockEntity {
//
//    private static final double EFFECT_RANGE = 5.0; // Радиус 6 блоков
//    private static final int TICK_INTERVAL = 60; // 3 секунды * 20 тиков/сек = 60 тиков
//    private static final int DURATION = 180; // 9 секунд
//    private static final int DURATION_SMALL = 119; // 5.5 секунд
//
//
//    public StinkyTrashCanBlockEntity(BlockPos pos, BlockState state) {
//        super(BlockRegistry.STINKY_TRASH_CAN_ENTITY, pos, state);
//    }
//
//    // 💡 Статический метод, который вызывается тикером каждые 60 тиков (на сервере)
//    public static void serverTick(Level level, BlockPos pos, BlockState state, StinkyTrashCanBlockEntity blockEntity) {
//        // Проверка: это должно быть ServerLevel (чтобы убедиться, что это сервер)
//        if (!(level instanceof ServerLevel serverLevel)) {
//            return;
//        }
//
//        // 1. Разреженный тик: проверка только каждые 60 тиков
//        if (serverLevel.getGameTime() % TICK_INTERVAL != 0) {
//            return;
//        }
//
//        double effectRange = EFFECT_RANGE;
//        int duration = DURATION;
//        int durationSmall = DURATION_SMALL;
//
//        // 2. Поиск живых сущностей (мобов, животных, игроков) в радиусе 6 блоков
//        AABB area = new AABB(pos).inflate(effectRange); // Расширяем AABB вокруг блока
//        List<LivingEntity> entitiesInRange = serverLevel.getEntitiesOfClass(
//            LivingEntity.class, // ⬅️ Ищем все живые сущности, а не только игроков
//            area,
//            (entity) -> entity.isAlive() // Фильтр: только живые
//        );
//
//        // 3. Обработка эффектов
//        for (LivingEntity entity : entitiesInRange) {
//
//            if (entity instanceof ServerPlayer player) {
//                ItemStack helmet = player.getItemBySlot(EquipmentSlot.HEAD);
//                boolean hasMask = helmet.is(ItemRegistry.MASK);
//                boolean hasGasMask = helmet.is(ItemRegistry.GAS_MASK)|| helmet.is(ItemRegistry.SUPER_GAS_MASK);
//
//                // Если мы хотим полностью отключить эффект, если надет противогаз:
//                if (hasGasMask) {
//                    continue;
//                }
//                if (hasMask) {
//                    // Отравление (Poison)
//                    MobEffectInstance poison = new MobEffectInstance(
//                        MobEffects.POISON,
//                        durationSmall,
//                        0,
//                        true, // ambient: не отображается в инвентаре (не обязательно, но часто используется)
//                        false // showParticles: нет частиц
//                    );
//                    player.addEffect(poison);
//
//                    // Тошнота (Nausea/Confusion)
//                    MobEffectInstance nausea = new MobEffectInstance(
//                        MobEffects.CONFUSION,
//                        durationSmall,
//                        0,
//                        true,
//                        false
//                    );
//                    player.addEffect(nausea);
//
//                } else {
//                    // Отравление (Poison)
//                    MobEffectInstance poison = new MobEffectInstance(
//                        MobEffects.POISON,
//                        duration,
//                        1,
//                        true, // ambient: не отображается в инвентаре (не обязательно, но часто используется)
//                        false // showParticles: нет частиц
//                    );
//                    player.addEffect(poison);
//
//                    // Тошнота (Nausea/Confusion)
//                    MobEffectInstance nausea = new MobEffectInstance(
//                        MobEffects.CONFUSION,
//                        duration,
//                        0,
//                        true,
//                        false
//                    );
//                    player.addEffect(nausea);
//
//                    MobEffectInstance slowness = new MobEffectInstance(
//                        MobEffects.MOVEMENT_SLOWDOWN,
//                        duration,
//                        0,
//                        true,
//                        false
//                    );
//                    player.addEffect(slowness);
//                }
//            } else {
//                    MobEffectInstance poison = new MobEffectInstance(
//                        MobEffects.POISON,
//                        duration,
//                        0,
//                        true,
//                        false
//                    );
//                    entity.addEffect(poison);
//
//                    MobEffectInstance slowness = new MobEffectInstance(
//                        MobEffects.MOVEMENT_SLOWDOWN,
//                        duration,
//                        0,
//                        true,
//                        false
//                    );
//                    entity.addEffect(slowness);
//            }
//
//
//        }
//    }
//
//    // 💡 Статический метод для тика Block Entity на стороне КЛИЕНТА (для частиц)
//    public static void clientTick(Level level, BlockPos pos, BlockState state, StinkyTrashCanBlockEntity blockEntity) {
//        // Интервал: каждые 4 тика (5 раз в секунду)
//        if (level.getGameTime() % 4 != 0) {
//            return;
//        }
//
//        // 1. Координаты для спавна частиц (смещение немного вверх и рандомно)
//        double x = pos.getX() + level.getRandom().nextDouble();
//        double y = pos.getY() + 0.8D + level.getRandom().nextDouble() * 0.2D;
//        double z = pos.getZ() + level.getRandom().nextDouble();
//
//        // Спавним одну частицу (зеленая вонь)
//        level.addParticle(
//            ParticleTypes.SNEEZE, // Тип частицы (выберите, какой вам больше нравится)
//            x, y, z, // Позиция
//            0.0D, 0.05D, 0.0D // Скорость (немного вверх)
//        );
//
//    }
//}
//? }
