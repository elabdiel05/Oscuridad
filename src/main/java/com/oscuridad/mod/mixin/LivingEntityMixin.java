package com.oscuridad.mod.mixin;

import com.oscuridad.mod.effect.ModEffects;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    @Unique private MobEffectInstance oscuridad$keptSoulbound;

    @Inject(method = "checkTotemDeathProtection", at = @At("HEAD"))
    private void oscuridad$remember(DamageSource source, CallbackInfoReturnable<Boolean> cir) {
        MobEffectInstance current = ((LivingEntity) (Object) this).getEffect(ModEffects.SOULBOUND);
        this.oscuridad$keptSoulbound = current == null ? null : new MobEffectInstance(current);
    }

    @Inject(method = "checkTotemDeathProtection", at = @At("RETURN"))
    private void oscuridad$restore(DamageSource source, CallbackInfoReturnable<Boolean> cir) {
        LivingEntity self = (LivingEntity) (Object) this;
        if (cir.getReturnValueZ() && this.oscuridad$keptSoulbound != null
                && !self.hasEffect(ModEffects.SOULBOUND)) {
            self.addEffect(this.oscuridad$keptSoulbound);
        }
        this.oscuridad$keptSoulbound = null;
    }
}