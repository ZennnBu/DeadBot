
package com.aimvortex.pvp;

public final class DeadBotNPCProfile {

    private final DeadBotNPCData data = new DeadBotNPCData();
    private final DeadBotMovement movement = new DeadBotMovement();
    private final DeadBotEquipment equipment = new DeadBotEquipment();
    private final DeadBotNPCSettings settings = new DeadBotNPCSettings();

    public DeadBotNPCProfile() {
        data.setName("Wemmbu");
        data.setMaxHealth(20.0);
        data.resetHealth();
        equipment.resetDiamondKit();
    }

    public DeadBotNPCData getData() {
        return data;
    }

    public DeadBotMovement getMovement() {
        return movement;
    }

    public DeadBotEquipment getEquipment() {
        return equipment;
    }

    public DeadBotNPCSettings getSettings() {
        return settings;
    }

    public void resetProfile() {
        data.reset();
        movement.idle();
        equipment.resetDiamondKit();
        settings.reset();
    }
}
