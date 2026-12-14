package com.oscuridad.duros.registry;

import com.oscuridad.duros.BloquesDurosOscuridad;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public final class ModItemGroups {
    public static final CreativeModeTab MAIN = FabricCreativeModeTab.builder()
        .icon(() -> new ItemStack(ModBlocks.CHISELED_ABYSSAL_DEEPSLATE))
        .title(Component.translatable("itemGroup." + BloquesDurosOscuridad.MOD_ID + ".main"))
        .displayItems((context, entries) -> ModBlocks.ITEMS.forEach(entries::accept))
        .build();

    public static void init() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, BloquesDurosOscuridad.id("main"), MAIN);
    }

    private ModItemGroups() {}
}