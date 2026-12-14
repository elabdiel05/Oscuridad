package com.oscuridad.mobs.item;

import com.oscuridad.mobs.registry.ModEffects;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class BandageItem extends Item {
    private final boolean golden;

    public BandageItem(Properties properties, boolean golden) {
        super(properties);
        this.golden = golden;
    }

    @Override
    public InteractionResult use(Level level, Player user, InteractionHand hand) {
        ItemStack stack = user.getItemInHand(hand);
        boolean bleeding = user.hasEffect(ModEffects.BLEEDING);
        if (!bleeding && !golden) return InteractionResult.PASS;

        if (!level.isClientSide()) {
            user.removeEffect(ModEffects.BLEEDING);
            if (golden) {
                user.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 160, 1));
            }
            level.playSound(null, user.blockPosition(), SoundEvents.ARMOR_EQUIP_LEATHER.value(), SoundSource.PLAYERS, 1.0f, 1.2f);
            if (!user.getAbilities().instabuild) stack.shrink(1);
            user.getCooldowns().addCooldown(stack, 20);
        }
        return InteractionResult.SUCCESS;
    }
}