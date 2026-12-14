package com.oscuridad.mobs.registry;

import com.oscuridad.mobs.MobsOscuridad;
import com.oscuridad.mobs.entity.*;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class ModEntities {
    private static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
        Identifier id = MobsOscuridad.id(name);
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, id);
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
    }

    public static final EntityType<SonicLarvaEntity> SONIC_LARVA = register("sonic_larva", EntityType.Builder.of(SonicLarvaEntity::new, MobCategory.MONSTER).sized(0.6f, 0.5f));
    public static final EntityType<ArteryEntity> ARTERY = register("artery", EntityType.Builder.of(ArteryEntity::new, MobCategory.MONSTER).sized(0.7f, 0.6f));
    public static final EntityType<AbyssalBrainEntity> ABYSSAL_BRAIN = register("abyssal_brain", EntityType.Builder.of(AbyssalBrainEntity::new, MobCategory.MONSTER).sized(0.7f, 0.8f));
    public static final EntityType<AbyssalWatcherEntity> ABYSSAL_WATCHER = register("abyssal_watcher", EntityType.Builder.of(AbyssalWatcherEntity::new, MobCategory.MONSTER).sized(0.9f, 0.9f));
    public static final EntityType<BoneCarapaceEntity> BONE_CARAPACE = register("bone_carapace", EntityType.Builder.of(BoneCarapaceEntity::new, MobCategory.MONSTER).sized(0.9f, 0.7f));
    public static final EntityType<WatcherBeamEntity> WATCHER_BEAM = register("watcher_beam", EntityType.Builder.<WatcherBeamEntity>of(WatcherBeamEntity::new, MobCategory.MISC).sized(0.35f, 0.35f).clientTrackingRange(4).updateInterval(10));

    public static void init() {
        FabricDefaultAttributeRegistry.register(SONIC_LARVA, SonicLarvaEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(ARTERY, ArteryEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(ABYSSAL_BRAIN, AbyssalBrainEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(ABYSSAL_WATCHER, AbyssalWatcherEntity.createAttributes());
        FabricDefaultAttributeRegistry.register(BONE_CARAPACE, BoneCarapaceEntity.createAttributes());
    }
}