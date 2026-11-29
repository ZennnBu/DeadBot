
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
        int startY = this.height / 2 - 95;

        addRenderableWidget(
            Button.builder(
                Component.literal("Spawn " + DeadBot.getNPCName()),
                button -> DeadBot.spawnNPC()
            ).bounds(center - 100, startY, 200, 20).build()
        );

        addRenderableWidget(
            Button.builder(
                Component.literal("Remove NPC"),
                button -> DeadBot.removeNPC()
            ).bounds(center - 100, startY + 25, 200, 20).build()
        );

        addRenderableWidget(
            Button.builder(
                Component.literal(
                    "Immortal: " + DeadBot.status(DeadBot.isImmortal())
                ),
                button -> {
                    DeadBot.toggleImmortal();
                    refresh();
                }
            ).bounds(center - 100, startY + 50, 200, 20).build()
        );

        addRenderableWidget(
            Button.builder(
                Component.literal(
                    "Continuous Shield: " +
                    DeadBot.status(DeadBot.hasContinuousShield())
                ),
                button -> {
                    DeadBot.toggleContinuousShield();
                    refresh();
                }
            ).bounds(center - 100, startY + 75, 200, 20).build()
        );

        addRenderableWidget(
            Button.builder(
                Component.literal("NPC Status: " +
                    (DeadBot.isNPCSpawned() ? "Spawned" : "Not Spawned")
                ),
                button -> refresh()
            ).bounds(center - 100, startY + 100, 200, 20).build()
        );

        addRenderableWidget(
            Button.builder(
                Component.literal("Close"),
                button -> onClose()
            ).bounds(center - 100, startY + 130, 200, 20).build()
        );
    }

    private void refresh() {
        Minecraft.getInstance().gui.setScreen(
            new DeadBotScreen()
        );
    }
}
