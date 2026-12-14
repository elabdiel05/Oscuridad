package com.oscuridad.mod.world;

import com.oscuridad.mod.OscuridadMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;

public final class ModConfiguredFeatures {
    public static final ResourceKey<ConfiguredFeature<?, ?>> BLOODWOOD_TREE = of("bloodwood_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ABYSSAL_TREE = of("abyssal_tree");

    private static ResourceKey<ConfiguredFeature<?, ?>> of(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, OscuridadMod.id(name));
    }
    private ModConfiguredFeatures() {}
}