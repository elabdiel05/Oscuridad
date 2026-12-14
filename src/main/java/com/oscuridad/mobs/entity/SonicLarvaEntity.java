package com.oscuridad.mobs.entity;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class SonicLarvaEntity extends Monster {
    private int shriekCooldown = 0;

    public SonicLarvaEntity(EntityType<? extends Monster> entityType, Level level) {
        super(entityType, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 12.0)
                .add(Attributes.MOVEMENT_SPEED, 0.36)
                .add(Attributes.ATTACK_DAMAGE, 3.0)
                .add(Attributes.FOLLOW_RANGE, 20.0);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.25, true));
        this.goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this, 0.8));
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 10.0f));
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this).setAlertOthers());
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide()) {
            if (shriekCooldown > 0) shriekCooldown--;
            LivingEntity target = this.getTarget();
            if (target != null && shriekCooldown <= 0 && this.distanceToSqr(target) < 64.0) {
                shriekCooldown = 100;
                this.playSound(SoundEvents.SILVERFISH_AMBIENT, 1.4f, 0.55f);
                if (this.level() instanceof ServerLevel sw) {
                    sw.sendParticles(ParticleTypes.SCULK_SOUL, this.getX(), this.getY() + 0.4, this.getZ(), 8, 0.25, 0.25, 0.25, 0.03);
                    sw.getEntitiesOfClass(SonicLarvaEntity.class, this.getBoundingBox().inflate(20.0), l -> l != this).forEach(l -> l.setTarget(target));
                }
            }
        }
    }
}