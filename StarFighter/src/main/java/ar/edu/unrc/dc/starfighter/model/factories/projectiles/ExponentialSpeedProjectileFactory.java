package ar.edu.unrc.dc.starfighter.model.factories.projectiles;

import ar.edu.unrc.dc.starfighter.model.entities.constantMoveBehaviors.ExponentialSpeedMove;
import ar.edu.unrc.dc.starfighter.model.entities.projectiles.Projectile;
import ar.edu.unrc.dc.starfighter.model.factories.idGenerators.IdGenerator;
import ar.edu.unrc.dc.starfighter.model.factories.Factory;

/**
 * Factory for creating projectiles with exponential speed movement.
 * Produces projectiles that move with exponentially increasing velocity over time.
 */
public class ExponentialSpeedProjectileFactory implements Factory<Projectile> {
    private final IdGenerator idGenerator;
    private final int verticalSpeed;
    private final int horizontalSpeed;
    private final int damage;
    private final boolean isFriendly;

    /**
     * Creates an ExponentialSpeedProjectileFactory with specified movement and damage parameters.
     *
     * @param idGenerator the ID generator for creating unique projectile identifiers
     * @param verticalSpeed the initial vertical movement speed
     * @param horizontalSpeed the initial horizontal movement speed
     * @param damage the damage value of the projectile
     * @param isFriendly whether the projectile is friendly or hostile
     */
    public ExponentialSpeedProjectileFactory(IdGenerator idGenerator, int verticalSpeed, int horizontalSpeed, int damage, boolean isFriendly) {
        this.idGenerator = idGenerator;
        this.verticalSpeed = verticalSpeed;
        this.horizontalSpeed = horizontalSpeed;
        this.damage = damage;
        this.isFriendly = isFriendly;
    }
    
    /**
     * Creates a new projectile with exponential speed movement.
     *
     * @return a new Projectile instance with the configured exponential speed behavior
     */
    @Override
    public Projectile create() {
        int id = idGenerator.nextId();
        ExponentialSpeedMove moveBehavior = new ExponentialSpeedMove(verticalSpeed, horizontalSpeed);
        return new Projectile(id, moveBehavior, damage, isFriendly);
    }
    
    @Override
    public String getProductName() {
        return "Exponential Speed Projectile";
    }
}
