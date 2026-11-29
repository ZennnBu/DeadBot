
package com.aimvortex.pvp;

public enum DeadBotNPCStatus {

    NOT_SPAWNED,
    SPAWNED,
    IDLE,
    WALKING,
    RUNNING,
    FOLLOWING,
    DISABLED;

    public String getDisplayName() {
        return switch (this) {
            case NOT_SPAWNED -> "Not Spawned";
            case SPAWNED -> "Spawned";
            case IDLE -> "Idle";
            case WALKING -> "Walking";
            case RUNNING -> "Running";
            case FOLLOWING -> "Following";
            case DISABLED -> "Disabled";
        };
    }

    public boolean isActive() {
        return this != NOT_SPAWNED && this != DISABLED;
    }
}
