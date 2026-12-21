//? if >=26.1 {
package com.yori3o.yo_trash.common.server;


import java.io.File;
import java.util.HashMap;
import java.util.Map;

import com.yori3o.yo_trash.common.entity.BossEntity;
import com.yori3o.yo_trash.common.init.EntityRegistry;
import com.yori3o.yo_trash.common.network.ServerSender;
import com.yori3o.yo_trash.common.server.data.BossChecklistJsonDataSaver;
import com.yori3o.yo_trash.common.util.LoggerUtil;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.LevelResource;
import net.minecraft.world.phys.Vec3;



public class BossBattle {


    public static boolean battle = false;
    public static boolean secondPhase = false;
    public static boolean thirdPhase = false;
    public static boolean preventTargetSelect = false;
    public static boolean secondPhaseAttack = false;

    public static boolean killedOnce = false;

    public static BlockPos blockPosOfAltar;
    public static ServerLevel level;
    public static BossEntity boss;

    private static int ticksForStart = -1;

    private static int ticksForAgression = -1;

    private static int ticksSecondPhaseAttack = -1;

    private static enum Attack { NONE, GRID, ATTRACTION }
    private static Attack currentAttack = Attack.NONE;


	public static boolean startBattle(BlockPos pos, Level level, ItemStack itemStack) {
        if (battle) {
            return false;
        }
        itemStack.setCount(itemStack.count() - 1);
        set(pos, level);
        ticksForStart = 100;

        for (ServerPlayer player : BossBattle.level.players()) {
            ServerSender.beforeBattle(player, pos);
        }
        return true;
	}

    public static void set(BlockPos pos, Level level) {
        BossBattle.level = (ServerLevel)level;
        blockPosOfAltar = pos;
        battle = true;
    }

    public static void set(BlockPos pos, Level level, BossEntity boss) {
        set(pos, level);
        BossBattle.boss = boss;
    }

    private static void summonBoss() {
        boss = new BossEntity(EntityRegistry.BOSS_ENTITY.get(), level);
        level.addFreshEntity(boss);
        boss.setPos(blockPosOfAltar.getX() + 0.5, blockPosOfAltar.getY() + 1, blockPosOfAltar.getZ() + 0.5);
        boss.posOfAltar = blockPosOfAltar.above(1);
        increaseHealth();
    }
    private static void increaseHealth() {
        int players = -1; // 1 всегда есть, с 1 не будет увеличения
        for (ServerPlayer player : BossBattle.level.players()) {
            if (player.closerThan(boss, 40)) {
                players++;
            }
        }
        if (players > 0) {
            AttributeModifier modifier = new AttributeModifier(
                Identifier.fromNamespaceAndPath("yo_trash", "player_based_health_increase"),
                players * 0.5f,
                AttributeModifier.Operation.ADD_MULTIPLIED_BASE
            );
            boss.getAttribute(Attributes.MAX_HEALTH).addPermanentModifier(modifier);
        }

    }

    public static void tick() {
        if (!battle) return;
        if (ticksForStart == 0) {
            if (level.isLoaded(blockPosOfAltar)) {
                summonBoss();
            }
            ticksForStart = -1;
            return;
        } else if (ticksForStart > 0) {
            ticksForStart--;
            return;
        }
        if (boss == null || boss.isRemoved() || !boss.isAlive()) {
            battle = false;
            return;
        }
        if (level.getGameTime() % 41 == 0) {
            if (!blockPosOfAltar.closerThan(boss.blockPosition(), 28)) {
                boss.setTarget(null);
                if (!blockPosOfAltar.closerThan(boss.blockPosition(), 35)) {
                    boss.setPosRaw(blockPosOfAltar.getX(), blockPosOfAltar.getY() + 1, blockPosOfAltar.getZ());
                }
            }
        }
        if (secondPhase) {
            secondPhaseAttack();
        }
        if (secondPhaseAttack) {
            if (ticksSecondPhaseAttack == 30) {
                BossProjectileSpawner.spawnProjectiles(level, blockPosOfAltar.above(1), new Vec3(-1, 0, 1));
            }
            if (ticksSecondPhaseAttack == 60) {
                BossProjectileSpawner.spawnProjectiles(level, blockPosOfAltar.above(3), new Vec3(-1, 0, -1));
                secondPhaseAttack = false;
                currentAttack = Attack.NONE;
            }
            ticksSecondPhaseAttack++;
        }
        if (thirdPhase) {
            if (level.getGameTime() % 42 == 0) {
                LivingEntity target = boss.getTarget();
                if (target instanceof Player player) {
                    ServerSender.activateBullshit(player);
                }
            }
        }
    }

    public static void startSecondPhase() {
        if (secondPhase) return;
        secondPhase = true;
        for (ServerPlayer player : BossBattle.level.players()) {
            if (player.closerThan(boss, 100)) {
                ServerSender.bossEventUse(player, true, true);
            }
        }
    }

    public static void startThirdPhase() {
        if (thirdPhase) return;
        thirdPhase = true;
    }

    public static void setBossAgression(boolean a) {
        if (a) {
            preventTargetSelect = false;
            ticksForAgression = -1;
        } else {
            boss.setTarget(null);
            preventTargetSelect = true;
            ticksForAgression = 100;
        }
    }

    public static void load(MinecraftServer server) {
        File worldDir = server.getWorldPath(LevelResource.ROOT).toFile();
        try {
            Map<String, Boolean> a = BossChecklistJsonDataSaver.loadBossKilledOnce(worldDir);
            killedOnce = a.getOrDefault("a", false);
        } catch (Exception e) {
            LoggerUtil.errorWithException("Unexpected error while reading data from world folder: ", e);
        }
    }

    public static void bossKilled() {
        killedOnce = true;
        for (ServerPlayer player : BossBattle.level.players()) {
            if (player.closerThan(boss, 100)) {
                ServerSender.bossKilled(player);
            }
        }
        File worldDir = level.getServer().getWorldPath(LevelResource.ROOT).toFile();
        try {
            Map<String, Boolean> a = new HashMap<>();
            a.put("a", true);
            BossChecklistJsonDataSaver.saveBossKilledOnce(worldDir, a);
        } catch (Exception e) {
            LoggerUtil.errorWithException("Unexpected error while writing data to world folder: ", e);
        }
    }

    private static void spawnProjectiles() {
        secondPhaseAttack = true;
        ticksSecondPhaseAttack = 0;
        BossProjectileSpawner.spawnProjectiles(level, blockPosOfAltar.below(1), new Vec3(1, 0, 1));
    }

    private static void secondPhaseAttack() {
        if (currentAttack != Attack.NONE) return;
        if (level.getGameTime() % 240 == 0) {
            if (!preventTargetSelect) {
                setBossAgression(false);
                spawnProjectiles();
                BossProjectileSpawner.spawnProjectiles(level, blockPosOfAltar.below(1), new Vec3(1, 0, 1));
                currentAttack = Attack.GRID;
            }
        }
        if (ticksForAgression == 0) {
            setBossAgression(true);
            ticksForAgression = -1;
            return;
        } else if (ticksForAgression > 0) {
            ticksForAgression--;
            return;
        }
    }

    public static void attractionAttack() {
        if (currentAttack != Attack.NONE) return;
        if (level == null) return;
        for (ServerPlayer player : BossBattle.level.players()) {
            if (player.position().closerThan(new Vec3(blockPosOfAltar.getX() + 0.5, blockPosOfAltar.getY() + 0.5, blockPosOfAltar.getZ() + 0.5), 28)) {
                Vec3 dir = boss.position().subtract(player.position()).normalize();
                player.setDeltaMovement(
                        dir.x * 1.6,
                        1.5,
                        dir.z * 1.6
                );
                player.hurtMarked = true;
                level.playSound(null,
                    player.getX(), player.getY(), player.getZ(),
                    SoundEvents.ARROW_SHOOT,
                    SoundSource.PLAYERS,
                    0.90f,
                    0.93f
                );
            }
        }
    }
}
//? } else {
//package com.yori3o.yo_trash.common.server;
//
//
//import java.io.File;
//import java.util.HashMap;
//import java.util.Map;
//
//import com.yori3o.yo_trash.common.entity.BossEntity;
//import com.yori3o.yo_trash.common.init.EntityRegistry;
//import com.yori3o.yo_trash.common.network.ServerSender;
//import com.yori3o.yo_trash.common.server.data.BossChecklistJsonDataSaver;
//import com.yori3o.yo_trash.common.util.LoggerUtil;
//
//import net.minecraft.core.BlockPos;
//import net.minecraft.resources.ResourceLocation;
//import net.minecraft.server.MinecraftServer;
//import net.minecraft.server.level.ServerLevel;
//import net.minecraft.server.level.ServerPlayer;
//import net.minecraft.sounds.SoundEvents;
//import net.minecraft.sounds.SoundSource;
//import net.minecraft.world.entity.LivingEntity;
//import net.minecraft.world.entity.ai.attributes.AttributeModifier;
//import net.minecraft.world.entity.ai.attributes.Attributes;
//import net.minecraft.world.entity.player.Player;
//import net.minecraft.world.item.ItemStack;
//import net.minecraft.world.level.Level;
//import net.minecraft.world.level.storage.LevelResource;
//import net.minecraft.world.phys.Vec3;
//
//
//
//public class BossBattle {
//
//
//    public static boolean battle = false;
//    public static boolean secondPhase = false;
//    public static boolean thirdPhase = false;
//    public static boolean preventTargetSelect = false;
//    public static boolean secondPhaseAttack = false;
//
//    public static boolean killedOnce = false;
//
//    public static BlockPos blockPosOfAltar;
//    public static ServerLevel level;
//    public static BossEntity boss;
//
//    private static int ticksForStart = -1;
//
//    private static int ticksForAgression = -1;
//
//    private static int ticksSecondPhaseAttack = -1;
//
//    private static enum Attack { NONE, GRID, ATTRACTION }
//    private static Attack currentAttack = Attack.NONE;
//
//
//	public static boolean startBattle(BlockPos pos, Level level, ItemStack itemStack) {
//        if (battle) {
//            return false;
//        }
//        itemStack.setCount(itemStack.getCount() - 1);
//        set(pos, level);
//        ticksForStart = 100;
//
//        for (ServerPlayer player : BossBattle.level.players()) {
//            ServerSender.beforeBattle(player, pos);
//        }
//        return true;
//	}
//
//    public static void set(BlockPos pos, Level level) {
//        BossBattle.level = (ServerLevel)level;
//        blockPosOfAltar = pos;
//        battle = true;
//    }
//
//    public static void set(BlockPos pos, Level level, BossEntity boss) {
//        set(pos, level);
//        BossBattle.boss = boss;
//    }
//
//    private static void summonBoss() {
//        boss = new BossEntity(EntityRegistry.BOSS_ENTITY.get(), level);
//        level.addFreshEntity(boss);
//        boss.setPos(blockPosOfAltar.getX() + 0.5, blockPosOfAltar.getY() + 1, blockPosOfAltar.getZ() + 0.5);
//        boss.posOfAltar = blockPosOfAltar.above(1);
//        increaseHealth();
//    }
//    private static void increaseHealth() {
//        int players = -1; // 1 всегда есть, с 1 не будет увеличения
//        for (ServerPlayer player : BossBattle.level.players()) {
//            if (player.closerThan(boss, 40)) {
//                players++;
//            }
//        }
//        if (players > 0) {
//            AttributeModifier modifier = new AttributeModifier(
//                ResourceLocation.fromNamespaceAndPath("yo_trash", "player_based_health_increase"),
//                players * 0.5f,
//                AttributeModifier.Operation.ADD_MULTIPLIED_BASE
//            );
//            boss.getAttribute(Attributes.MAX_HEALTH).addPermanentModifier(modifier);
//        }
//
//    }
//
//    public static void tick() {
//        if (!battle) return;
//        if (ticksForStart == 0) {
//            if (level.isLoaded(blockPosOfAltar)) {
//                summonBoss();
//            }
//            ticksForStart = -1;
//            return;
//        } else if (ticksForStart > 0) {
//            ticksForStart--;
//            return;
//        }
//        if (boss == null || boss.isRemoved() || !boss.isAlive()) {
//            battle = false;
//            return;
//        }
//        if (level.getGameTime() % 41 == 0) {
//            if (!blockPosOfAltar.closerThan(boss.blockPosition(), 28)) {
//                boss.setTarget(null);
//                if (!blockPosOfAltar.closerThan(boss.blockPosition(), 35)) {
//                    boss.setPosRaw(blockPosOfAltar.getX(), blockPosOfAltar.getY() + 1, blockPosOfAltar.getZ());
//                }
//            }
//        }
//        if (secondPhase) {
//            secondPhaseAttack();
//        }
//        if (secondPhaseAttack) {
//            if (ticksSecondPhaseAttack == 30) {
//                BossProjectileSpawner.spawnProjectiles(level, blockPosOfAltar.above(1), new Vec3(-1, 0, 1));
//            }
//            if (ticksSecondPhaseAttack == 60) {
//                BossProjectileSpawner.spawnProjectiles(level, blockPosOfAltar.above(3), new Vec3(-1, 0, -1));
//                secondPhaseAttack = false;
//                currentAttack = Attack.NONE;
//            }
//            ticksSecondPhaseAttack++;
//        }
//        if (thirdPhase) {
//            if (level.getGameTime() % 42 == 0) {
//                LivingEntity target = boss.getTarget();
//                if (target instanceof Player player) {
//                    ServerSender.activateBullshit(player);
//                }
//            }
//        }
//    }
//
//    public static void startSecondPhase() {
//        if (secondPhase) return;
//        secondPhase = true;
//        for (ServerPlayer player : BossBattle.level.players()) {
//            if (player.closerThan(boss, 100)) {
//                ServerSender.bossEventUse(player, true, true);
//            }
//        }
//    }
//
//    public static void startThirdPhase() {
//        if (thirdPhase) return;
//        thirdPhase = true;
//    }
//
//    public static void setBossAgression(boolean a) {
//        if (a) {
//            preventTargetSelect = false;
//            ticksForAgression = -1;
//        } else {
//            boss.setTarget(null);
//            preventTargetSelect = true;
//            ticksForAgression = 100;
//        }
//    }
//
//    public static void load(MinecraftServer server) {
//        File worldDir = server.getWorldPath(LevelResource.ROOT).toFile();
//        try {
//            Map<String, Boolean> a = BossChecklistJsonDataSaver.loadBossKilledOnce(worldDir);
//            killedOnce = a.getOrDefault("a", false);
//        } catch (Exception e) {
//            LoggerUtil.errorWithException("Unexpected error while reading data from world folder: ", e);
//        }
//    }
//
//    public static void bossKilled() {
//        killedOnce = true;
//        for (ServerPlayer player : BossBattle.level.players()) {
//            if (player.closerThan(boss, 100)) {
//                ServerSender.bossKilled(player);
//            }
//        }
//        File worldDir = level.getServer().getWorldPath(LevelResource.ROOT).toFile();
//        try {
//            Map<String, Boolean> a = new HashMap<>();
//            a.put("a", true);
//            BossChecklistJsonDataSaver.saveBossKilledOnce(worldDir, a);
//        } catch (Exception e) {
//            LoggerUtil.errorWithException("Unexpected error while writing data to world folder: ", e);
//        }
//    }
//
//    private static void spawnProjectiles() {
//        secondPhaseAttack = true;
//        ticksSecondPhaseAttack = 0;
//        BossProjectileSpawner.spawnProjectiles(level, blockPosOfAltar.below(1), new Vec3(1, 0, 1));
//    }
//
//    private static void secondPhaseAttack() {
//        if (currentAttack != Attack.NONE) return;
//        if (level.getGameTime() % 240 == 0) {
//            if (!preventTargetSelect) {
//                setBossAgression(false);
//                spawnProjectiles();
//                BossProjectileSpawner.spawnProjectiles(level, blockPosOfAltar.below(1), new Vec3(1, 0, 1));
//                currentAttack = Attack.GRID;
//            }
//        }
//        if (ticksForAgression == 0) {
//            setBossAgression(true);
//            ticksForAgression = -1;
//            return;
//        } else if (ticksForAgression > 0) {
//            ticksForAgression--;
//            return;
//        }
//    }
//
//    public static void attractionAttack() {
//        if (currentAttack != Attack.NONE) return;
//        if (level == null) return;
//        for (ServerPlayer player : BossBattle.level.players()) {
//            if (player.position().closerThan(new Vec3(blockPosOfAltar.getX() + 0.5, blockPosOfAltar.getY() + 0.5, blockPosOfAltar.getZ() + 0.5), 28)) {
//                Vec3 dir = boss.position().subtract(player.position()).normalize();
//                player.setDeltaMovement(
//                        dir.x * 1.6,
//                        1.5,
//                        dir.z * 1.6
//                );
//                player.hurtMarked = true;
//                level.playSound(null,
//                    player.getX(), player.getY(), player.getZ(),
//                    SoundEvents.ARROW_SHOOT,
//                    SoundSource.PLAYERS,
//                    0.90f,
//                    0.93f
//                );
//            }
//        }
//    }
//}
//? }
