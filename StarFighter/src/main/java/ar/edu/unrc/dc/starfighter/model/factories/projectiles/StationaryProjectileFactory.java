package ar.edu.unrc.dc.starfighter.model.factories.projectiles;

import ar.edu.unrc.dc.starfighter.model.entities.projectiles.Projectile;
import ar.edu.unrc.dc.starfighter.model.entities.constantMoveBehaviors.NoMove;
import ar.edu.unrc.dc.starfighter.model.factories.Factory;
import ar.edu.unrc.dc.starfighter.model.factories.idGenerators.IdGenerator;

/**
 * Factory for creating stationary projectiles.
 * Produces projectiles that remain fixed in place without movement.
 */
public class StationaryProjectileFactory implements Factory<Projectile> {
    private final IdGenerator idGenerator;
    private final int damage;
    private final boolean isFriendly;

    /**
     * Creates a StationaryProjectileFactory with specified damage parameters.
     *
     * @param idGenerator the ID generator for creating unique projectile identifiers
     * @param damage the damage value of the projectile
     * @param isFriendly whether the projectile is friendly or hostile
     */
    public StationaryProjectileFactory(IdGenerator idGenerator, int damage, boolean isFriendly) {
        this.idGenerator = idGenerator;
        this.damage = damage;
        this.isFriendly = isFriendly;
    }
    
    /**
     * Creates a new stationary projectile that does not move.
     *
     * @return a new Projectile instance with no-move behavior
     */
    @Override
    public Projectile create() {
        int id = idGenerator.nextId();
        NoMove moveBehavior = new NoMove();
        return new Projectile(id, moveBehavior, damage, isFriendly);
    }

    @Override
    public String getProductName() {
        return "Stationary Projectile";
    }
}
