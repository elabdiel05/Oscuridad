package com.oscuridad.mod;

import com.oscuridad.duros.BloquesDurosOscuridad;
import com.oscuridad.mobs.MobsOscuridad;
import com.oscuridad.mod.block.ModBlocks;
import com.oscuridad.mod.blockentity.ModBlockEntities;
import com.oscuridad.mod.effect.ModEffects;
import com.oscuridad.mod.event.AxeSeedExtractionHandler;
import com.oscuridad.mod.item.ModItemGroup;
import com.oscuridad.mod.item.ModItems;
import com.oscuridad.mod.particle.ModParticles;
import com.oscuridad.mod.world.ModWorldGen;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OscuridadMod implements ModInitializer {
    public static final String MOD_ID = "oscuridad-mod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        ModParticles.init();
        ModEffects.init();
        ModBlocks.init();
        ModItems.init();
        ModBlockEntities.init();
        ModItemGroup.init();
        AxeSeedExtractionHandler.init();
        ModWorldGen.init();

        // Inicializar módulos integrados
        BloquesDurosOscuridad.initModule();
        MobsOscuridad.initModule();

        LOGGER.info("Oscuridad unificado cargado por completo.");
    }
}