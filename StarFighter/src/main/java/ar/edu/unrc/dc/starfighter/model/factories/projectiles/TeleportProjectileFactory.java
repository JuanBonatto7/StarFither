package ar.edu.unrc.dc.starfighter.model.factories.projectiles;

import ar.edu.unrc.dc.starfighter.model.entities.projectiles.Projectile;
import ar.edu.unrc.dc.starfighter.model.entities.constantMoveBehaviors.TeleportMove;
import ar.edu.unrc.dc.starfighter.model.factories.Factory;
import ar.edu.unrc.dc.starfighter.model.factories.idGenerators.IdGenerator;

/**
 * Factory for creating projectiles with teleport movement.
 * Produces projectiles that instantly jump to new positions rather than moving continuously.
 */
public class TeleportProjectileFactory implements Factory<Projectile> {
    private final IdGenerator idGenerator;
    private final int verticalSpeed;
    private final int horizontalSpeed;
    private final int damage;
    private final boolean isFriendly;

    /**
     * Creates a TeleportProjectileFactory with specified movement and damage parameters.
     *
     * @param idGenerator the ID generator for creating unique projectile identifiers
     * @param verticalSpeed the vertical teleport distance
     * @param horizontalSpeed the horizontal teleport distance
     * @param damage the damage value of the projectile
     * @param isFriendly whether the projectile is friendly or hostile
     */
    public TeleportProjectileFactory(IdGenerator idGenerator, int verticalSpeed, int horizontalSpeed, int damage, boolean isFriendly) {
        this.idGenerator = idGenerator;
        this.verticalSpeed = verticalSpeed;
        this.horizontalSpeed = horizontalSpeed;
        this.damage = damage;
        this.isFriendly = isFriendly;
    }
    
    /**
     * Creates a new projectile with teleport movement behavior.
     *
     * @return a new Projectile instance with the configured teleport behavior
     */
    @Override
    public Projectile create() {
        int id = idGenerator.nextId();
        TeleportMove moveBehavior = new TeleportMove(verticalSpeed, horizontalSpeed);
        return new Projectile(id, moveBehavior, damage, isFriendly);
    }

    @Override
    public String getProductName() {
        return "Teleport Projectile";
    }
}
