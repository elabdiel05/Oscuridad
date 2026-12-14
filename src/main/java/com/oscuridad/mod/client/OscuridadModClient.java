package com.oscuridad.mod.client;

import com.oscuridad.duros.client.BloquesDurosOscuridadClient;
import com.oscuridad.mobs.client.MobsOscuridadClient;
import com.oscuridad.mod.block.ModBlocks;
import com.oscuridad.mod.block.WoodSet;
import com.oscuridad.mod.blockentity.ModBlockEntities;
import com.oscuridad.mod.client.particle.FallingDarkParticle;
import com.oscuridad.mod.client.render.DarkChestBlockEntityRenderer;
import com.oscuridad.mod.particle.ModParticles;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.minecraft.client.renderer.rendertype.RenderType.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;

public class OscuridadModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        for (WoodSet set : new WoodSet[]{ModBlocks.BLOODWOOD, ModBlocks.ABYSSAL}) {
        }

        BlockEntityRenderers.register(ModBlockEntities.DARK_CHEST, DarkChestBlockEntityRenderer::new);

        ParticleProviderRegistry.getInstance().register(ModParticles.BLOOD_DRIP,
                sprites -> new FallingDarkParticle.Factory(sprites, 0.06f));
        ParticleProviderRegistry.getInstance().register(ModParticles.ABYSS_MOTE,
                sprites -> new FallingDarkParticle.Factory(sprites, 0.012f));

        // Inicializar clientes de mÃ³dulos integrados
        BloquesDurosOscuridadClient.initClientModule();
        MobsOscuridadClient.initClientModule();
    }
}