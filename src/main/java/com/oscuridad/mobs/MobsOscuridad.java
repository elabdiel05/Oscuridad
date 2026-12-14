package com.oscuridad.mobs;

import com.oscuridad.mobs.network.ModNetworking;
import com.oscuridad.mobs.registry.*;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.levelgen.Heightmap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MobsOscuridad {
    public static final String MOD_ID = "mobs-oscuridad";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    public static void initModule() {
        ModEffects.init();
        ModBlocks.init();
        ModItems.init();
        ModEntities.init();
        ModItemGroups.init();
        ModNetworking.registerCommon();
        ModEvents.init();
        SpawnPlacements.register(ModEntities.SONIC_LARVA, SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Monster::checkMonsterSpawnRules);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), MobCategory.MONSTER, ModEntities.SONIC_LARVA, 18, 2, 4);
        LOGGER.info("Modulo Mobs de la Oscuridad inicializado.");
    }
}