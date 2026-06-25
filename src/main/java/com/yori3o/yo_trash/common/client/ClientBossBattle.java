package com.yori3o.yo_trash.common.client;


import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;



public class ClientBossBattle {


    
    public static boolean battle = false;
    public static boolean beforeBattle = false;
	
    public static BlockPos blockPosOfAltar;
    public static ClientLevel level;

    private static int ticksForStart = 100;


	public static void startBattle(BlockPos pos) {
        level = Minecraft.getInstance().level;
        blockPosOfAltar = pos;
        ticksForStart = 100;
        beforeBattle = true;
	}

    public static void tick() {
        if (!beforeBattle) return;

        if (ticksForStart == 0) {
            ticksForStart = -1;
            beforeBattle = false;
            return;

        } else if (ticksForStart > 0) {
            ticksForStart--;
            tickSummonAnimation();
            return;

        }
        
    }

    public static void tickSummonAnimation() {
        if (level == null || blockPosOfAltar == null) return;

        double altarX = blockPosOfAltar.getX() + 0.5;
        double altarY = blockPosOfAltar.getY() + 1.0;
        double altarZ = blockPosOfAltar.getZ() + 0.5;

        double targetX = altarX;
        double targetY = altarY + 1.5;
        double targetZ = altarZ;

        // 0 → начало, 1 → конец
        double progress = 1.0 - ticksForStart / 100.0;

        // Радиус уменьшается, частицы постепенно сходятся
        double radius = 3.0 * (1.0 - progress);

        for (int i = 0; i < 20; i++) {

            double angle = progress * 20 + i * Math.PI * 2 / 20;

            // Красивая двойная спираль
            double x = altarX + Math.cos(angle) * radius;
            double z = altarZ + Math.sin(angle) * radius;

            // Волнообразное движение по высоте
            double y = altarY + Math.sin(angle * 2) * 0.5 + progress * 1.5;

            // Скорость к точке появления босса
            double vx = (targetX - x) * 0.08;
            double vy = (targetY - y) * 0.08;
            double vz = (targetZ - z) * 0.08;

            level.addParticle(
                    ParticleTypes.SOUL_FIRE_FLAME,
                    x, y, z,
                    vx, vy, vz
            );

            level.addParticle(
                    ParticleTypes.ENCHANT,
                    x, y, z,
                    vx * 0.5, vy * 0.5, vz * 0.5
            );
        }

        // Взрыв в момент призыва
        if (ticksForStart == 0) {
            for (int i = 0; i < 200; i++) {

                double angle = Math.random() * Math.PI * 2;
                double pitch = (Math.random() - 0.5) * Math.PI;

                double speed = 0.6 + Math.random() * 0.8;

                double vx = Math.cos(angle) * Math.cos(pitch) * speed;
                double vy = Math.sin(pitch) * speed;
                double vz = Math.sin(angle) * Math.cos(pitch) * speed;

                level.addParticle(
                        ParticleTypes.SOUL,
                        targetX,
                        targetY,
                        targetZ,
                        vx, vy, vz
                );
            }
        }
    }

    /*private static void addParticle(ParticleOptions particle, double x, double y, double z, double xd, double yd, double zd) {
        Minecraft.getInstance().particleEngine.
    }*/
}