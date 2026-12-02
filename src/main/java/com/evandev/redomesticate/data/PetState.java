package com.evandev.redomesticate.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.UUID;

public record PetState(int command, boolean tamed, Optional<UUID> owner) {
    public static final PetState DEFAULT = new PetState(0, false, Optional.empty());

    public static final MapCodec<PetState> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Codec.INT.optionalFieldOf("command", 0).forGetter(PetState::command),
            Codec.BOOL.optionalFieldOf("tamed", false).forGetter(PetState::tamed),
            UUIDUtil.CODEC.optionalFieldOf("owner").forGetter(PetState::owner)
    ).apply(instance, PetState::new));

    public static final StreamCodec<ByteBuf, PetState> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, PetState::command,
            ByteBufCodecs.BOOL, PetState::tamed,
            ByteBufCodecs.optional(UUIDUtil.STREAM_CODEC), PetState::owner,
            PetState::new
    );

    public PetState withCommand(int command) {
        return new PetState(command, this.tamed, this.owner);
    }

    public PetState withTamed(boolean tamed) {
        return new PetState(this.command, tamed, this.owner);
    }

    public PetState withOwner(@Nullable UUID owner) {
        return new PetState(this.command, this.tamed, Optional.ofNullable(owner));
    }
}
