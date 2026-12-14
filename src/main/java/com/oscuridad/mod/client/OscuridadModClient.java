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
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;

public class OscuridadModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        for (WoodSet set : new WoodSet[]{ModBlocks.BLOODWOOD, ModBlocks.ABYSSAL}) {
            BlockRenderLayerMap.putBlocks(RenderType.cutout(), set.door(), set.trapdoor(), set.sapling());
            BlockRenderLayerMap.putBlocks(RenderType.cutoutMipped(), set.leaves());
        }
        BlockRenderLayerMap.putBlocks(RenderType.cutout(), ModBlocks.BLOOD_APPLE_CROP, ModBlocks.DARK_BLUEBERRY_CROP);

        BlockEntityRenderers.register(ModBlockEntities.DARK_CHEST, DarkChestBlockEntityRenderer::new);

        ParticleFactoryRegistry.getInstance().register(ModParticles.BLOOD_DRIP,
                sprites -> new FallingDarkParticle.Factory(sprites, 0.06f));
        ParticleFactoryRegistry.getInstance().register(ModParticles.ABYSS_MOTE,
                sprites -> new FallingDarkParticle.Factory(sprites, 0.012f));

        // Inicializar clientes de módulos integrados
        BloquesDurosOscuridadClient.initClientModule();
        MobsOscuridadClient.initClientModule();
    }
}