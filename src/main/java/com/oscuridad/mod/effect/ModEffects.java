package com.oscuridad.mod.effect;

import com.oscuridad.mod.OscuridadMod;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;

public final class ModEffects {
    public static final Holder<MobEffect> SOULBOUND = Registry.registerForHolder(
            BuiltInRegistries.MOB_EFFECT, OscuridadMod.id("soulbound"), new SoulboundEffect());

    public static void init() {}
    private ModEffects() {}
}