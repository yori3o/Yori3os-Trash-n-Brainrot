package com.yori3o.yo_trash.common.server;


import com.yori3o.yo_trash.common.entity.BossProjectile;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;



public final class BossProjectileSpawner {


    private static final double RADIUS = 25.5;
    private static final double TRAJECTORY_SPACING = 2;


    public static void spawnProjectiles(
            Level level,
            BlockPos blockPosOfAltar,
            Vec3 velocity
    ) {
        Vec3 direction = velocity.normalize();

        // Вектор вправо относительно направления полета.
        Vec3 right = new Vec3(-direction.z, 0.0, direction.x).normalize();

        Vec3 center = Vec3.atCenterOf(blockPosOfAltar);

        int count = (int) Math.floor((2.0 * RADIUS) / TRAJECTORY_SPACING) + 1;

        for (int i = 0; i < count; i++) {

            double offset =
                -RADIUS + i * TRAJECTORY_SPACING;

            // координата на окружности
            double forwardDistance =
                    Math.sqrt(RADIUS * RADIUS - offset * offset);

            Vec3 spawnPos = center
                    .subtract(direction.scale(forwardDistance))
                    .add(right.scale(offset));

            BossProjectile projectile =
                    new BossProjectile(level, velocity, forwardDistance * 2);

            projectile.setPos(spawnPos.x, spawnPos.y, spawnPos.z);

            projectile.startPos = new Vec3(spawnPos.x, spawnPos.y, spawnPos.z);

            level.addFreshEntity(projectile);
        }
    }
}
