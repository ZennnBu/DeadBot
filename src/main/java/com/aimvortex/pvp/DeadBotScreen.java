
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
        int startY = this.height / 2 - 85;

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
            ).bounds(center - 100, startY + 24, 200, 20).build()
        );

        addRenderableWidget(
            Button.builder(
                Component.literal("Equip Diamond Kit"),
                button -> DeadBotEquipmentManager.equipDiamondKit()
            ).bounds(center - 100, startY + 48, 200, 20).build()
        );

        addRenderableWidget(
            Button.builder(
                Component.literal("Immortal: " +
                    DeadBot.status(DeadBot.isImmortal())),
                button -> {
                    DeadBot.toggleImmortal();
                    refresh();
                }
            ).bounds(center - 100, startY + 72, 200, 20).build()
        );

        addRenderableWidget(
            Button.builder(
                Component.literal("Continuous Shield: " +
                    DeadBot.status(DeadBot.hasContinuousShield())),
                button -> {
                    DeadBot.toggleContinuousShield();
                    refresh();
                }
            ).bounds(center - 100, startY + 96, 200, 20).build()
        );

        addRenderableWidget(
            Button.builder(
                Component.literal("NPC Status: " +
                    (DeadBot.isNPCSpawned() ? "Spawned" : "Not Spawned")),
                button -> refresh()
            ).bounds(center - 100, startY + 120, 200, 20).build()
        );

        addRenderableWidget(
            Button.builder(
                Component.literal("Close"),
                button -> onClose()
            ).bounds(center - 100, startY + 144, 200, 20).build()
        );
    }

    private void refresh() {
        Minecraft.getInstance().gui.setScreen(new DeadBotScreen());
    }
}
