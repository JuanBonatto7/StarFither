package ar.edu.unrc.dc.starfighter.model.factories.projectiles;

import ar.edu.unrc.dc.starfighter.model.entities.projectiles.Projectile;
import ar.edu.unrc.dc.starfighter.model.entities.constantMoveBehaviors.ConstantSpeedMove;
import ar.edu.unrc.dc.starfighter.model.factories.idGenerators.IdGenerator;
import ar.edu.unrc.dc.starfighter.model.factories.Factory;

/**
 * Factory for creating projectiles with constant speed movement.
 * Produces projectiles that move at a fixed velocity in both vertical and horizontal directions.
 */
public class ConstantSpeedProjectileFactory implements Factory<Projectile> {
    private final IdGenerator idGenerator;
    private final int verticalSpeed;
    private final int horizontalSpeed;
    private final int damage;
    private final boolean isFriendly;

    /**
     * Creates a ConstantSpeedProjectileFactory with specified movement and damage parameters.
     *
     * @param idGenerator the ID generator for creating unique projectile identifiers
     * @param verticalSpeed the vertical movement speed
     * @param horizontalSpeed the horizontal movement speed
     * @param damage the damage value of the projectile
     * @param isFriendly whether the projectile is friendly or hostile
     */
    public ConstantSpeedProjectileFactory(IdGenerator idGenerator, int verticalSpeed, int horizontalSpeed, int damage, boolean isFriendly) {
        this.idGenerator = idGenerator;
        this.verticalSpeed = verticalSpeed;
        this.horizontalSpeed = horizontalSpeed;
        this.damage = damage;
        this.isFriendly = isFriendly;
    }
    
    /**
     * Creates a new projectile with constant speed movement.
     *
     * @return a new Projectile instance with the configured constant speed behavior
     */
    @Override
    public Projectile create() {
        int id = idGenerator.nextId();
        ConstantSpeedMove moveBehavior = new ConstantSpeedMove(verticalSpeed, horizontalSpeed);
        return new Projectile(id, moveBehavior, damage, isFriendly);
    }
    
    @Override
    public String getProductName() {
        return "Constant Speed Projectile";
    }
}
