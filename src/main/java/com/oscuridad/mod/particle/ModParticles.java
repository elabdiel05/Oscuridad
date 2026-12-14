package com.oscuridad.mod.particle;

import com.oscuridad.mod.OscuridadMod;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;

public final class ModParticles {
    public static final SimpleParticleType BLOOD_DRIP = Registry.register(BuiltInRegistries.PARTICLE_TYPE,
            OscuridadMod.id("blood_drip"), FabricParticleTypes.simple());
    public static final SimpleParticleType ABYSS_MOTE = Registry.register(BuiltInRegistries.PARTICLE_TYPE,
            OscuridadMod.id("abyss_mote"), FabricParticleTypes.simple());

    public static void init() {}
    private ModParticles() {}
}