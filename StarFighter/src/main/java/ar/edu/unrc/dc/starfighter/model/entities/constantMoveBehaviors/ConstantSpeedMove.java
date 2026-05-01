package ar.edu.unrc.dc.starfighter.model.entities.constantMoveBehaviors;

/**
 * Movement behavior that maintains constant speed throughout the entity's lifetime.
 * Used for standard projectiles that do not accelerate or decelerate.
 */
public class ConstantSpeedMove extends LinearGenericMove {

    /**
     * Creates a constant speed movement behavior with specified velocities.
     *
     * @param verticalSpeed the vertical movement speed (positive down, negative up)
     * @param horizontalSpeed the horizontal movement speed (positive right, negative left)
     */
    public ConstantSpeedMove(int verticalSpeed, int horizontalSpeed) {
        super(verticalSpeed, horizontalSpeed);
    }

    /**
     * Updates the speed after each movement.
     * For constant speed, no changes are applied.
     */
    @Override
    protected void updateSpeed() {
        // Standard projectiles maintain constant speed
    }
}
