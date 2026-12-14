package com.oscuridad.mobs.registry;

import com.oscuridad.mobs.MobsOscuridad;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public final class ModItemGroups {
    public static final CreativeModeTab GROUP = Registry.register(
        BuiltInRegistries.CREATIVE_MODE_TAB,
        MobsOscuridad.id("mobs_oscuridad"),
        FabricCreativeModeTab.builder()
            .icon(() -> new ItemStack(ModItems.BRAIN_ITEM))
            .title(Component.translatable("itemGroup.mobs-oscuridad.mobs_oscuridad"))
            .displayItems((ctx, entries) -> {
                ModBlocks.ITEMS.forEach(entries::accept);
                ModItems.ITEMS.forEach(entries::accept);
            })
            .build()
    );

    public static void init() {}
}