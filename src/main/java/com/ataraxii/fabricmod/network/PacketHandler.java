package com.ataraxii.fabricmod.network;

import com.ataraxii.fabricmod.database.service.MessageService;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.text.Text;

public class PacketHandler {

    public static void register() {
        ServerPlayNetworking.registerGlobalReceiver(ChatMessagePayload.ID, (payload, context) -> {
            var player = context.player();
            var playerUuid = player.getUuid();
            var messageText = payload.text();

            context.server().execute(() -> {
                try {
                    MessageService.savePlayerMessage(playerUuid, messageText);
                    player.sendMessage(Text.literal("Сообщение сохранено"));

                } catch (Exception e) {
                    player.sendMessage(Text.literal("Ошибка сохранения сообщения: " + e.getMessage()));
                }
            });
        });
    }
}