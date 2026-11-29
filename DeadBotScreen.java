
package com.aimvortex.pvp;

import net.minecraft.client.gui.GuiGraphicsExtractor;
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
        int startY = this.height / 2 - 65;

        addRenderableWidget(
            Button.builder(
                Component.literal("Immortal: " + DeadBot.status(DeadBot.isImmortal())),
                button -> {
                    DeadBot.toggleImmortal();
                    this.minecraft.gui.setScreen(new DeadBotScreen());
                }
            ).bounds(center - 100, startY, 200, 20).build()
        );

        addRenderableWidget(
            Button.builder(
                Component.literal("Continuous Shield: " + DeadBot.status(DeadBot.hasContinuousShield())),
                button -> {
                    DeadBot.toggleContinuousShield();
                    this.minecraft.gui.setScreen(new DeadBotScreen());
                }
            ).bounds(center - 100, startY + 28, 200, 20).build()
        );

        addRenderableWidget(
            Button.builder(
                Component.literal("Close"),
                button -> this.onClose()
            ).bounds(center - 100, startY + 70, 200, 20).build()
        );
    }

    @Override
    public void extractRenderState(
        GuiGraphicsExtractor graphics,
        int mouseX,
        int mouseY,
        float delta
    ) {
        super.extractRenderState(graphics, mouseX, mouseY, delta);

        graphics.centeredText(
            this.font,
            "DEADBOT NPC MANAGER",
            this.width / 2,
            this.height / 2 - 95,
            0xFFAA55FF,
            true
        );

        graphics.centeredText(
            this.font,
            "AimVortex PvP Training",
            this.width / 2,
            this.height / 2 - 80,
            0xFFFFFFFF,
            true
        );
    }
}
