package ar.edu.unrc.dc.starfighter.model.entities.constantMoveBehaviors;

/**
 * Movement behavior that doubles speed after each movement step.
 * Used for accelerating projectiles like rockets that gain speed over time.
 */
public class ExponentialSpeedMove extends LinearGenericMove {

    /**
     * Creates an exponential speed movement behavior with initial velocities.
     *
     * @param verticalSpeed the initial vertical movement speed
     * @param horizontalSpeed the initial horizontal movement speed
     */
    public ExponentialSpeedMove(int verticalSpeed, int horizontalSpeed) {
        super(verticalSpeed, horizontalSpeed);
    }

    /**
     * Updates the speed after each movement by doubling both velocity components.
     * This creates exponential acceleration behavior.
     */
    @Override
    protected void updateSpeed() {
        verticalSpeed *= 2;
        horizontalSpeed *= 2;
    }
}
