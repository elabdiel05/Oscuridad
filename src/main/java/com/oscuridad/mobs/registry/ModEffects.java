package com.oscuridad.mobs.registry;

import com.oscuridad.mobs.MobsOscuridad;
import com.oscuridad.mobs.effect.BleedingStatusEffect;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;

public final class ModEffects {
    public static final Holder<MobEffect> BLEEDING = Registry.registerForHolder(
        BuiltInRegistries.MOB_EFFECT,
        MobsOscuridad.id("bleeding"),
        new BleedingStatusEffect()
    );

    public static void init() {}
}