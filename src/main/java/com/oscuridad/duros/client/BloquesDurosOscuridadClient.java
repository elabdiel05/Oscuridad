package com.oscuridad.duros.client;

import com.oscuridad.duros.client.particle.AbyssalShriekParticle;
import com.oscuridad.duros.client.particle.AbyssalVibrationParticle;
import com.oscuridad.duros.registry.ModBlocks;
import com.oscuridad.duros.registry.ModParticles;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.minecraft.client.renderer.rendertype.RenderType.RenderType;

public class BloquesDurosOscuridadClient {
    public static void initClientModule() {
        ParticleProviderRegistry registry = ParticleProviderRegistry.getInstance();
        registry.register(ModParticles.ABYSSAL_VIBRATION, AbyssalVibrationParticle.Factory::new);
        registry.register(ModParticles.ABYSSAL_SHRIEK, AbyssalShriekParticle.Factory::new);
    }
}