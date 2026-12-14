package com.oscuridad.mod.mixin;

import com.oscuridad.mod.effect.ModEffects;
import com.oscuridad.mod.effect.SoulboundHolder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class PlayerEntityMixin extends LivingEntity implements SoulboundHolder {
    @Unique private static final String OSCURIDAD$KEY = "OscuridadSoulSaved";
    @Unique private boolean oscuridad$soulSaved;

    protected PlayerEntityMixin(EntityType<? extends LivingEntity> type, Level level) {
        super(type, level);
    }

    @Override
    public boolean oscuridad$isSoulSaved() {
        return this.oscuridad$soulSaved;
    }

    @Inject(method = "dropEquipment", at = @At("HEAD"), cancellable = true)
    private void oscuridad$keepInventory(ServerLevel level, CallbackInfo ci) {
        this.oscuridad$soulSaved = this.hasEffect(ModEffects.SOULBOUND);
        if (this.oscuridad$soulSaved) ci.cancel();
    }

    @Inject(method = "getBaseExperienceReward", at = @At("HEAD"), cancellable = true)
    private void oscuridad$keepExperience(ServerLevel level, CallbackInfoReturnable<Integer> cir) {
        if (this.oscuridad$soulSaved || this.hasEffect(ModEffects.SOULBOUND)) {
            cir.setReturnValue(0);
        }
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void oscuridad$write(ValueOutput output, CallbackInfo ci) {
        output.putBoolean(OSCURIDAD$KEY, this.oscuridad$soulSaved);
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void oscuridad$read(ValueInput input, CallbackInfo ci) {
        this.oscuridad$soulSaved = input.getBooleanOr(OSCURIDAD$KEY, false);
    }
}