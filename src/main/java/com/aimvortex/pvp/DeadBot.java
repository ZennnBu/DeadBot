
package com.aimvortex.pvp;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommands;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

import com.mojang.brigadier.arguments.StringArgumentType;

public final class DeadBot implements ClientModInitializer {

    public static final String MOD_ID = "deadbot";

    private static boolean immortal = false;
    private static boolean continuousShield = false;
    private static boolean npcSpawned = false;

    private static String npcName = "Wemmbu";

    @Override
    public void onInitializeClient() {

        ClientCommandRegistrationCallback.EVENT.register(
            (dispatcher, registryAccess) -> {

                dispatcher.register(
                    ClientCommands.literal("deadbot")

                        .executes(context -> {
                            openGUI();
                            return 1;
                        })

                        .then(ClientCommands.literal("npc")
                            .executes(context -> {
                                openGUI();
                                return 1;
                            })
                        )

                        .then(ClientCommands.literal("spawn")
                            .executes(context -> {
                                spawnNPC();
                                return 1;
                            })
                        )

                        .then(ClientCommands.literal("remove")
                            .executes(context -> {
                                removeNPC();
                                return 1;
                            })
                        )

                        .then(ClientCommands.literal("armor")
                            .executes(context -> {
                                DeadBotEquipmentManager.equipDiamondKit();
                                return 1;
                            })
                        )

                        .then(ClientCommands.literal("immortal")
                            .executes(context -> {
                                immortal = !immortal;
                                send("§5Immortal: " + status(immortal));
                                return 1;
                            })
                        )

                        .then(ClientCommands.literal("continuous")
                            .executes(context -> {
                                continuousShield = !continuousShield;
                                send("§5Continuous Shield: " + status(continuousShield));
                                return 1;
                            })
                        )

                        .then(ClientCommands.literal("name")
                            .then(ClientCommands.argument(
                                "name",
                                StringArgumentType.greedyString()
                            ).executes(context -> {

                                String input =
                                    StringArgumentType.getString(context, "name");

                                npcName = DeadBotNameFormatter.format(input);

                                send("§dNPC Name: §f" + npcName);
                                return 1;
                            }))
                        )

                        .then(ClientCommands.literal("profiles")
                            .executes(context -> {
                                send("§5Total Profiles: §f"
                                    + DeadBotProfileStats.getTotalProfiles());
                                return 1;
                            })
                        )

                        .then(ClientCommands.literal("help")
                            .executes(context -> {
                                send(
                                    "§5§lDEADBOT COMMANDS\n" +
                                    "§d/deadbot npc §7- Open GUI\n" +
                                    "§d/deadbot spawn §7- Spawn NPC\n" +
                                    "§d/deadbot remove §7- Remove NPC\n" +
                                    "§d/deadbot armor §7- Apply Diamond Kit\n" +
                                    "§d/deadbot immortal §7- Toggle Immortal setting\n" +
                                    "§d/deadbot continuous §7- Toggle Shield setting\n" +
                                    "§d/deadbot name <name> §7- Rename NPC\n" +
                                    "§d/deadbot profiles §7- Show profile count\n"
                                );
                                return 1;
                            })
                        )
                );
            }
        );

        System.out.println("[DeadBot] Initialized!");
    }

    public static void spawnNPC() {
        if (!isInWorld()) {
            return;
        }

        runServerCommand(
            "summon minecraft:mannequin ~ ~ ~ " +
            "{CustomName:'{\"text\":\"" + npcName + "\",\"color\":\"light_purple\"}'," +
            "CustomNameVisible:1b," +
            "immovable:1b," +
            "Tags:[\"deadbot_npc\"]}"
        );

        npcSpawned = true;

        send("§aDeadBot NPC spawn command sent!");
        DeadBotEquipmentManager.equipDiamondKit();
    }

    public static void removeNPC() {
        if (!isInWorld()) {
            return;
        }

        runServerCommand(
            "kill @e[type=minecraft:mannequin,tag=deadbot_npc]"
        );

        npcSpawned = false;
        send("§cDeadBot NPC removal command sent!");
    }

    private static boolean isInWorld() {
        Minecraft client = Minecraft.getInstance();

        if (client.player == null || client.getConnection() == null) {
            send("§cYou must be in a world!");
            return false;
        }

        return true;
    }

    private static void runServerCommand(String command) {
        if (!isInWorld()) {
            return;
        }

        Minecraft.getInstance()
            .getConnection()
            .sendCommand(command);
    }

    public static void openGUI() {
        Minecraft.getInstance().gui.setScreen(new DeadBotScreen());
    }

    public static boolean isImmortal() {
        return immortal;
    }

    public static boolean hasContinuousShield() {
        return continuousShield;
    }

    public static boolean isNPCSpawned() {
        return npcSpawned;
    }

    public static String getNPCName() {
        return npcName;
    }

    public static void toggleImmortal() {
        immortal = !immortal;
    }

    public static void toggleContinuousShield() {
        continuousShield = !continuousShield;
    }

    public static String status(boolean value) {
        return value ? "§aON" : "§cOFF";
    }

    public static void send(String message) {
        Minecraft client = Minecraft.getInstance();

        if (client.player != null) {
            client.gui.hud.getChat().addClientSystemMessage(
                Component.literal(message)
            );
        }
    }
}
