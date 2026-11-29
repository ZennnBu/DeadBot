
package com.aimvortex.pvp;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class DeadBotScreen extends Screen {

    public DeadBotScreen() {
        super(Component.literal("DeadBot NPC Manager"));
    }

    @Override
    protected void init() {

        int center = this.width / 2;
        int startY = this.height / 2 - 45;

        addRenderableWidget(
            Button.builder(
                Component.literal(
                    "Immortal: " + DeadBot.status(DeadBot.isImmortal())
                ),
                button -> {
                    DeadBot.toggleImmortal();
                    Minecraft.getInstance().gui.setScreen(
                        new DeadBotScreen()
                    );
                }
            ).bounds(center - 100, startY, 200, 20).build()
        );

        addRenderableWidget(
            Button.builder(
                Component.literal(
                    "Continuous Shield: " +
                    DeadBot.status(DeadBot.hasContinuousShield())
                ),
                button -> {
                    DeadBot.toggleContinuousShield();
                    Minecraft.getInstance().gui.setScreen(
                        new DeadBotScreen()
                    );
                }
            ).bounds(center - 100, startY + 28, 200, 20).build()
        );

        addRenderableWidget(
            Button.builder(
                Component.literal("Close"),
                button -> this.onClose()
            ).bounds(center - 100, startY + 65, 200, 20).build()
        );
    }
}
