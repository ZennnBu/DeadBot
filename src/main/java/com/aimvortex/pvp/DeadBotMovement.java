
package com.aimvortex.pvp;

public final class DeadBotMovement {

    public enum MovementState {
        IDLE,
        WALKING,
        RUNNING,
        JUMPING,
        STRAFING_LEFT,
        STRAFING_RIGHT,
        FOLLOWING
    }

    private MovementState state = MovementState.IDLE;

    private double walkSpeed = 0.12;
    private double runSpeed = 0.25;

    private boolean movementEnabled = true;

    public MovementState getState() {
        return state;
    }

    public void setState(MovementState state) {
        if (state != null && movementEnabled) {
            this.state = state;
        }
    }

    public double getSpeed() {
        return state == MovementState.RUNNING
            ? runSpeed
            : walkSpeed;
    }

    public void setWalkSpeed(double speed) {
        walkSpeed = Math.max(0.0, Math.min(speed, 1.0));
    }

    public void setRunSpeed(double speed) {
        runSpeed = Math.max(0.0, Math.min(speed, 1.0));
    }

    public boolean isMovementEnabled() {
        return movementEnabled;
    }

    public void setMovementEnabled(boolean enabled) {
        movementEnabled = enabled;

        if (!enabled) {
            state = MovementState.IDLE;
        }
    }

    public void idle() {
        setState(MovementState.IDLE);
    }

    public void walk() {
        setState(MovementState.WALKING);
    }

    public void run() {
        setState(MovementState.RUNNING);
    }

    public void jump() {
        setState(MovementState.JUMPING);
    }

    public void strafeLeft() {
        setState(MovementState.STRAFING_LEFT);
    }

    public void strafeRight() {
        setState(MovementState.STRAFING_RIGHT);
    }

    public void follow() {
        setState(MovementState.FOLLOWING);
    }
}
