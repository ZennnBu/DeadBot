
package com.aimvortex.pvp;

import java.util.UUID;

public final class DeadBotNPCController {

    private final UUID npcId;
    private final DeadBotNPCProfile profile;
    private DeadBotNPCStatus status = DeadBotNPCStatus.NOT_SPAWNED;

    public DeadBotNPCController(UUID npcId) {
        if (npcId == null) {
            throw new IllegalArgumentException("NPC UUID cannot be null");
        }

        this.npcId = npcId;
        this.profile = new DeadBotNPCProfile();
    }

    public UUID getNpcId() {
        return npcId;
    }

    public DeadBotNPCProfile getProfile() {
        return profile;
    }

    public DeadBotNPCStatus getStatus() {
        return status;
    }

    public void markSpawned() {
        profile.getData().setSpawned(true);
        status = DeadBotNPCStatus.SPAWNED;
    }

    public void markRemoved() {
        profile.getData().setSpawned(false);
        profile.getMovement().idle();
        status = DeadBotNPCStatus.NOT_SPAWNED;
    }

    public void setIdle() {
        profile.getMovement().idle();
        status = DeadBotNPCStatus.IDLE;
    }

    public void setWalking() {
        profile.getMovement().walk();
        status = DeadBotNPCStatus.WALKING;
    }

    public void setRunning() {
        profile.getMovement().run();
        status = DeadBotNPCStatus.RUNNING;
    }

    public void setFollowing() {
        if (profile.getSettings().isFollowEnabled()) {
            profile.getMovement().follow();
            status = DeadBotNPCStatus.FOLLOWING;
        }
    }

    public void disableMovement() {
        profile.getMovement().setMovementEnabled(false);
        status = DeadBotNPCStatus.DISABLED;
    }

    public void enableMovement() {
        profile.getMovement().setMovementEnabled(true);
        status = DeadBotNPCStatus.IDLE;
    }
}
