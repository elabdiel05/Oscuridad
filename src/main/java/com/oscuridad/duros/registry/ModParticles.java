package com.oscuridad.duros.registry;

import com.oscuridad.duros.BloquesDurosOscuridad;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;

public final class ModParticles {
    public static final SimpleParticleType ABYSSAL_VIBRATION = FabricParticleTypes.simple();
    public static final SimpleParticleType ABYSSAL_SHRIEK = FabricParticleTypes.simple();

    public static void init() {
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, BloquesDurosOscuridad.id("abyssal_vibration"), ABYSSAL_VIBRATION);
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, BloquesDurosOscuridad.id("abyssal_shriek_particle"), ABYSSAL_SHRIEK);
    }

    private ModParticles() {}
}