package com.oscuridad.mobs.effect;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class BleedingStatusEffect extends MobEffect {
    public BleedingStatusEffect() {
        super(MobEffectCategory.HARMFUL, 0x8B0000);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        int interval = Math.max(20, 40 - (amplifier * 10));
        return duration % interval == 0;
    }

    @Override
    public boolean applyEffectTick(ServerLevel level, LivingEntity entity, int amplifier) {
        entity.hurtServer(level, level.damageSources().magic(), 1.0f + amplifier);
        level.sendParticles(
            ParticleTypes.FALLING_DRIPSTONE_LAVA,
            entity.getX(), entity.getY(0.5), entity.getZ(),
            6, 0.25, 0.35, 0.25, 0.02
        );
        return true;
    }
}