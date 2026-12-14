package com.oscuridad.duros.client;

import com.oscuridad.duros.client.particle.AbyssalShriekParticle;
import com.oscuridad.duros.client.particle.AbyssalVibrationParticle;
import com.oscuridad.duros.registry.ModBlocks;
import com.oscuridad.duros.registry.ModParticles;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.minecraft.client.renderer.RenderType;

public class BloquesDurosOscuridadClient {
    public static void initClientModule() {
        ParticleFactoryRegistry registry = ParticleFactoryRegistry.getInstance();
        registry.register(ModParticles.ABYSSAL_VIBRATION, AbyssalVibrationParticle.Factory::new);
        registry.register(ModParticles.ABYSSAL_SHRIEK, AbyssalShriekParticle.Factory::new);

        BlockRenderLayerMap.putBlocks(RenderType.cutout(),
            ModBlocks.ABYSSAL_SCULK_VEIN,
            ModBlocks.ABYSSAL_SCULK_SENSOR,
            ModBlocks.ABYSSAL_SCULK_SHRIEKER);
    }
}