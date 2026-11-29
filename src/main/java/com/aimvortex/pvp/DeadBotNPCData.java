
package com.aimvortex.pvp;

public final class DeadBotNPCData {

    private String name = "Wemmbu";

    private double maxHealth = 20.0;
    private double currentHealth = 20.0;

    private double movementSpeed = 0.25;

    private boolean immortal = false;
    private boolean continuousShield = false;
    private boolean spawned = false;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        }
    }

    public double getMaxHealth() {
        return maxHealth;
    }

    public double getCurrentHealth() {
        return currentHealth;
    }

    // Compatibility methods
    public double getHealth() {
        return currentHealth;
    }

    public void setHealth(double health) {
        setCurrentHealth(health);
    }

    public void setMaxHealth(double health) {
        if (health > 0) {
            maxHealth = health;
            currentHealth = Math.min(currentHealth, maxHealth);
        }
    }

    public void setCurrentHealth(double health) {
        currentHealth = Math.max(0, Math.min(health, maxHealth));
    }

    public void heal(double amount) {
        if (amount > 0) {
            setCurrentHealth(currentHealth + amount);
        }
    }

    public double getMovementSpeed() {
        return movementSpeed;
    }

    public void setMovementSpeed(double speed) {
        movementSpeed = Math.max(0.0, Math.min(speed, 1.0));
    }

    public boolean isImmortal() {
        return immortal;
    }

    public void setImmortal(boolean immortal) {
        this.immortal = immortal;
    }

    public boolean hasContinuousShield() {
        return continuousShield;
    }

    public void setContinuousShield(boolean enabled) {
        continuousShield = enabled;
    }

    public boolean isSpawned() {
        return spawned;
    }

    public void setSpawned(boolean spawned) {
        this.spawned = spawned;
    }

    public void resetHealth() {
        currentHealth = maxHealth;
    }

    public void reset() {
        currentHealth = maxHealth;
        spawned = false;
    }
}
