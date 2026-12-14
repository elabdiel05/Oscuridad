package com.oscuridad.mobs.network;

import com.oscuridad.mobs.MobsOscuridad;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record CarapaceSyncPayload(boolean grabbed, float progress) implements CustomPacketPayload {
    public static final Type<CarapaceSyncPayload> ID = new Type<>(MobsOscuridad.id("carapace_sync"));
    public static final StreamCodec<RegistryFriendlyByteBuf, CarapaceSyncPayload> CODEC = StreamCodec.composite(
        ByteBufCodecs.BOOL, CarapaceSyncPayload::grabbed,
        ByteBufCodecs.FLOAT, CarapaceSyncPayload::progress,
        CarapaceSyncPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return ID;
    }
}