package com.ataraxii.fabricmod.screen;

import com.ataraxii.fabricmod.network.ChatMessagePayload;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

public class ChatInputScreen extends Screen {
    private TextFieldWidget textField;

    public ChatInputScreen() {
        super(Text.literal("Chat Input"));
    }

    @Override
    protected void init() {
        super.init();

        this.textField = new TextFieldWidget(
                this.textRenderer,
                this.width / 2 - 100,
                this.height / 2 - 20,
                200,
                20,
                Text.literal("Enter message")
        );
        this.addSelectableChild(this.textField);
        this.setInitialFocus(this.textField);

        // Кнопка отправки
        this.addDrawableChild(ButtonWidget.builder(
                Text.literal("Send"),
                button -> this.sendMessage()
        ).dimensions(
                this.width / 2 - 100,
                this.height / 2 + 10,
                200,
                20
        ).build());
    }

    private void sendMessage() {
        String message = this.textField.getText().trim();
        if (!message.isEmpty() && this.client != null && this.client.player != null) {
            // Создание и отправка payload
            ChatMessagePayload payload = new ChatMessagePayload(message);
            ClientPlayNetworking.send(payload);
            this.close();
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {

        context.drawCenteredTextWithShadow(
                this.textRenderer,
                this.title,
                this.width / 2,
                this.height / 2 - 40,
                0xFFFFFF
        );

        this.textField.render(context, mouseX, mouseY, delta);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
