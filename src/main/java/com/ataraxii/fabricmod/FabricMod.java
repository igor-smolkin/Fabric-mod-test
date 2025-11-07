package com.ataraxii.fabricmod;

import com.ataraxii.fabricmod.network.ChatMessagePayload;
import com.ataraxii.fabricmod.network.PacketHandler;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;

public class FabricMod implements ModInitializer {
    public static final String MOD_ID = "fabric-mod";

    @Override
    public void onInitialize() {
        PayloadTypeRegistry.playC2S().register(ChatMessagePayload.ID, ChatMessagePayload.CODEC);
        PacketHandler.register();
        System.out.println("Message Mod загружен");
    }
}
