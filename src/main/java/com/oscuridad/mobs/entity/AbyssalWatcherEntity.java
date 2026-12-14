package com.oscuridad.mobs.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

import java.util.EnumSet;

public class AbyssalWatcherEntity extends Monster {
    public AbyssalWatcherEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.moveControl = new FlyingMoveControl(this, 20, true);
        this.xpReward = 12;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
            .add(Attributes.MAX_HEALTH, 26.0)
            .add(Attributes.FLYING_SPEED, 0.42)
            .add(Attributes.MOVEMENT_SPEED, 0.3)
            .add(Attributes.ATTACK_DAMAGE, 4.0)
            .add(Attributes.FOLLOW_RANGE, 28.0);
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        FlyingPathNavigation nav = new FlyingPathNavigation(this, level);
        nav.setCanFloat(true);
        return nav;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new WatcherShootGoal(this));
        this.goalSelector.addGoal(2, new WaterAvoidingRandomFlyingGoal(this, 1.0));
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 20.0f));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    protected void checkFallDamage(double y, boolean onGround, BlockState state, BlockPos pos) {}

    static class WatcherShootGoal extends Goal {
        private final AbyssalWatcherEntity watcher;
        private int cooldown = 45;

        WatcherShootGoal(AbyssalWatcherEntity watcher) {
            this.watcher = watcher;
            this.setFlags(EnumSet.of(Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            LivingEntity t = watcher.getTarget();
            return t != null && t.isAlive() && watcher.hasLineOfSight(t);
        }

        @Override
        public void tick() {
            LivingEntity target = watcher.getTarget();
            if (target == null) return;
            watcher.getLookControl().setLookAt(target, 30.0f, 30.0f);

            double distSq = watcher.distanceToSqr(target);
            if (distSq < 36.0) {
                Vec3 away = watcher.position().subtract(target.position()).normalize().scale(0.35);
                watcher.push(away.x, 0.08, away.z);
            }

            if (--cooldown <= 0 && distSq < 400.0) {
                cooldown = 65;
                Level level = watcher.level();
                WatcherBeamEntity beam = new WatcherBeamEntity(level, watcher);
                beam.setPos(watcher.getX(), watcher.getEyeY() - 0.1, watcher.getZ());
                double dx = target.getX() - watcher.getX();
                double dy = target.getY(0.5) - beam.getY();
                double dz = target.getZ() - watcher.getZ();
                beam.shoot(dx, dy, dz, 1.15f, 1.0f);
                level.addFreshEntity(beam);
                watcher.playSound(SoundEvents.BLAZE_SHOOT, 1.1f, 0.6f);
            }
        }
    }
}