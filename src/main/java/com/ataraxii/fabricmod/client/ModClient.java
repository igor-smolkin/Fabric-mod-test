package com.ataraxii.fabricmod.client;

import com.ataraxii.fabricmod.screen.ChatInputScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class ModClient implements ClientModInitializer {

    private static KeyBinding openChatScreenKey;

    @Override
    public void onInitializeClient() {

        // Временный лог
        System.out.println("ModClient загружен");

        // Регистрируем ключ для открытия окна
        openChatScreenKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.fabric_mod.open_chat",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_R,
                "category.fabric_mod.general"
        ));

        // Проверяем нажатие клавиши
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openChatScreenKey.wasPressed()) {
                if (client.player != null) {
                    client.setScreen(new ChatInputScreen());
                }
            }
        });
        //TODO Потом мб добавить регистрацию C2S пейлоада
    }
}
