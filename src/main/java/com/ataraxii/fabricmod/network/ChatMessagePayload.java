package com.ataraxii.fabricmod.network;

import com.ataraxii.fabricmod.FabricMod;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.Identifier;

public record ChatMessagePayload(String text) implements CustomPayload {
    public static final Identifier CHAT_MESSAGE_PAYLOAD_ID = Identifier.of(FabricMod.MOD_ID, "chat_message");
    public static final CustomPayload.Id<ChatMessagePayload> ID = new CustomPayload.Id<>(CHAT_MESSAGE_PAYLOAD_ID);

    public static final PacketCodec<RegistryByteBuf, ChatMessagePayload> CODEC = PacketCodec.tuple(
            PacketCodecs.STRING, ChatMessagePayload::text,
            ChatMessagePayload::new
    );

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
