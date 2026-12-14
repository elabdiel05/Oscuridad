package com.oscuridad.mobs.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class AbyssalBrainEntity extends Monster {
    private LivingEntity attachedHost = null;
    private int biteTicker = 0;
    private int jumpCooldown = 0;

    public AbyssalBrainEntity(EntityType<? extends Monster> entityType, Level level) {
        super(entityType, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 14.0)
                .add(Attributes.MOVEMENT_SPEED, 0.38)
                .add(Attributes.ATTACK_DAMAGE, 4.0)
                .add(Attributes.FOLLOW_RANGE, 24.0);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.35, true));
        this.goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this, 0.9));
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 12.0f));
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    private void attachTo(LivingEntity host) {
        this.attachedHost = host;
        this.biteTicker = 15;
        this.setNoGravity(true);
        this.getNavigation().stop();
    }

    private void releaseHost() {
        this.attachedHost = null;
        this.setNoGravity(false);
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide()) {
            if (jumpCooldown > 0) jumpCooldown--;

            if (this.attachedHost != null) {
                if (!this.attachedHost.isAlive() || this.attachedHost.isRemoved()
                        || (this.attachedHost instanceof Player pl && (pl.isCreative() || pl.isSpectator()))
                        || this.attachedHost.level() != this.level()) {
                    this.releaseHost();
                    return;
                }

                this.resetFallDistance();
                this.setDeltaMovement(Vec3.ZERO);
                this.hasImpulse = true;
                Vec3 look = this.attachedHost.getViewVector(1.0f);
                double hx = this.attachedHost.getX() + look.x * 0.25;
                double hy = this.attachedHost.getEyeY() - 0.2;
                double hz = this.attachedHost.getZ() + look.z * 0.25;
                this.snapTo(hx, hy, hz, this.attachedHost.getYRot(), 0.0f);

                if (this.level() instanceof ServerLevel sw && ++biteTicker >= 15) {
                    biteTicker = 0;
                    this.attachedHost.hurtServer(sw, this.damageSources().mobAttack(this), 4.0f);
                    this.playSound(SoundEvents.GENERIC_EAT.value(), 0.9f, 0.6f);
                }
            } else {
                if (this.isNoGravity()) this.setNoGravity(false);
                LivingEntity target = this.getTarget();
                if (target instanceof Player p && !p.isCreative() && !p.isSpectator()) {
                    double d = this.distanceToSqr(p);
                    if (d < 16.0 && this.onGround() && jumpCooldown == 0) {
                        Vec3 jump = p.getEyePosition().subtract(this.position()).normalize().scale(0.75);
                        this.setDeltaMovement(jump.x, 0.55, jump.z);
                        this.hasImpulse = true;
                        jumpCooldown = 20;
                    }
                    if (this.getBoundingBox().inflate(0.45).intersects(p.getBoundingBox())) {
                        this.attachTo(p);
                    }
                }
            }
        }
    }

    @Override
    public boolean doHurtTarget(ServerLevel level, Entity target) {
        if (target instanceof Player p && !p.isCreative() && !p.isSpectator() && this.attachedHost == null) {
            this.attachTo(p);
            return true;
        }
        return super.doHurtTarget(level, target);
    }

    @Override
    public boolean causeFallDamage(double fallDistance, float damageMultiplier, DamageSource damageSource) {
        return false;
    }

    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float amount) {
        if (this.attachedHost != null && source.getEntity() == this.attachedHost) {
            return super.hurtServer(level, source, amount * 1.5f);
        }
        return super.hurtServer(level, source, amount);
    }

    @Override
    public void onRemoval(RemovalReason reason) {
        this.releaseHost();
        super.onRemoval(reason);
    }
}