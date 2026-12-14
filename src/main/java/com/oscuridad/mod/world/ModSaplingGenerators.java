package com.oscuridad.mod.world;

import net.minecraft.world.level.block.grower.TreeGrower;
import java.util.Optional;

public final class ModSaplingGenerators {
    public static final TreeGrower BLOODWOOD = new TreeGrower("oscuridad-mod:bloodwood",
            Optional.empty(), Optional.of(ModConfiguredFeatures.BLOODWOOD_TREE), Optional.empty());
    public static final TreeGrower ABYSSAL = new TreeGrower("oscuridad-mod:abyssal",
            Optional.empty(), Optional.of(ModConfiguredFeatures.ABYSSAL_TREE), Optional.empty());

    private ModSaplingGenerators() {}
}