package com.oscuridad.mobs.network;

import com.oscuridad.mobs.MobsOscuridad;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record CarapaceMashPayload() implements CustomPacketPayload {
    public static final Type<CarapaceMashPayload> ID = new Type<>(MobsOscuridad.id("carapace_mash"));
    public static final StreamCodec<RegistryFriendlyByteBuf, CarapaceMashPayload> CODEC = StreamCodec.unit(new CarapaceMashPayload());

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return ID;
    }
}