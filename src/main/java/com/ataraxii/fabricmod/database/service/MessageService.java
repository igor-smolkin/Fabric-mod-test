package com.ataraxii.fabricmod.database.service;

import com.ataraxii.fabricmod.database.entity.Message;
import com.ataraxii.fabricmod.database.repository.MessageRepository;

import java.util.UUID;

public class MessageService {
    private static final MessageRepository repository = new MessageRepository();

    public static void savePlayerMessage(UUID playerUuid, String text) {
        // Базовая валидация
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException("Сообщение не может быть пустым");
        }

        if (text.length() > 256) {
            throw new IllegalArgumentException("Слишком длинное сообщение");
        }

        // Сохранение
        Message message = new Message(playerUuid, text.trim());
        repository.saveMessage(message);
    }
}
