
package com.aimvortex.pvp;

public final class DeadBotNPCSettings {

    private boolean showName = true;
    private boolean showHealth = true;
    private boolean showStatus = true;
    private boolean showEquipment = true;
    private boolean followEnabled = false;
    private boolean movementEnabled = true;

    private double followDistance = 3.0;
    private double stopDistance = 2.0;

    public boolean isShowName() {
        return showName;
    }

    public void setShowName(boolean value) {
        showName = value;
    }

    public boolean isShowHealth() {
        return showHealth;
    }

    public void setShowHealth(boolean value) {
        showHealth = value;
    }

    public boolean isShowStatus() {
        return showStatus;
    }

    public void setShowStatus(boolean value) {
        showStatus = value;
    }

    public boolean isShowEquipment() {
        return showEquipment;
    }

    public void setShowEquipment(boolean value) {
        showEquipment = value;
    }

    public boolean isFollowEnabled() {
        return followEnabled;
    }

    public void setFollowEnabled(boolean value) {
        followEnabled = value;
    }

    public boolean isMovementEnabled() {
        return movementEnabled;
    }

    public void setMovementEnabled(boolean value) {
        movementEnabled = value;
    }

    public double getFollowDistance() {
        return followDistance;
    }

    public void setFollowDistance(double value) {
        followDistance = Math.max(1.0, Math.min(value, 16.0));
    }

    public double getStopDistance() {
        return stopDistance;
    }

    public void setStopDistance(double value) {
        stopDistance = Math.max(1.0, Math.min(value, 8.0));
    }

    public void reset() {
        showName = true;
        showHealth = true;
        showStatus = true;
        showEquipment = true;
        followEnabled = false;
        movementEnabled = true;
        followDistance = 3.0;
        stopDistance = 2.0;
    }
}
