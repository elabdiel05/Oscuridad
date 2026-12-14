package com.oscuridad.duros;

import com.oscuridad.duros.registry.ModBlockEntities;
import com.oscuridad.duros.registry.ModBlocks;
import com.oscuridad.duros.registry.ModItemGroups;
import com.oscuridad.duros.registry.ModParticles;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BloquesDurosOscuridad {
    public static final String MOD_ID = "bloques-duros-oscuridad";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    public static void initModule() {
        ModBlocks.init();
        ModBlockEntities.init();
        ModParticles.init();
        ModItemGroups.init();
        LOGGER.info("Modulo Bloques Duros: Oscuridad cargado.");
    }
}