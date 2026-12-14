package com.oscuridad.mod.event;

import com.oscuridad.mod.item.ModItems;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public final class AxeSeedExtractionHandler {
    public static void init() {
        UseItemCallback.EVENT.register((player, level, hand) -> tryExtract(player, level, hand));
        UseBlockCallback.EVENT.register((player, level, hand, hit) -> tryExtract(player, level, hand));
    }

    private static InteractionResult tryExtract(Player player, Level level, InteractionHand hand) {
        if (hand != InteractionHand.MAIN_HAND || player.isSpectator()) return InteractionResult.PASS;

        ItemStack axe = player.getMainHandItem();
        ItemStack fruit = player.getOffhandItem();
        if (!(axe.getItem() instanceof AxeItem) && !axe.is(ItemTags.AXES)) return InteractionResult.PASS;

        Item seed = seedFor(fruit);
        if (seed == null) return InteractionResult.PASS;

        if (!level.isClientSide()) {
            if (!player.isCreative()) fruit.shrink(1);
            axe.hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
            player.getInventory().placeItemBackInInventory(new ItemStack(seed));
            level.playSound(null, player.blockPosition(), SoundEvents.AXE_STRIP,
                    SoundSource.PLAYERS, 1.0f, 0.9f + level.getRandom().nextFloat() * 0.2f);
        }
        return InteractionResult.SUCCESS;
    }

    private static Item seedFor(ItemStack fruit) {
        if (fruit.is(ModItems.BLOOD_APPLE)) return ModItems.BLOOD_APPLE_SEEDS;
        if (fruit.is(ModItems.DARK_BLUEBERRY)) return ModItems.DARK_BLUEBERRY_SEEDS;
        return null;
    }

    private AxeSeedExtractionHandler() {}
}