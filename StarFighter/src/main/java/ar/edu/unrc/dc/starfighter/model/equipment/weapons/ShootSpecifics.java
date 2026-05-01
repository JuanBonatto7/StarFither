package ar.edu.unrc.dc.starfighter.model.equipment.weapons;

import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.entities.projectiles.Projectile;
import ar.edu.unrc.dc.starfighter.model.factories.Factory;

/**
 * Defines the specifications for a single shot from a weapon.
 * Includes the direction of the shot and the factory to create the projectile.
 */
public class ShootSpecifics {
    private final Tuple<Integer, Integer> direction;
    private final Factory<Projectile> projectileFactory;

    /**
     * Creates shoot specifications with direction and projectile factory.
     *
     * @param direction the direction vector for the shot
     * @param projectileFactory the factory to create the projectile
     */
    public ShootSpecifics(Tuple<Integer, Integer> direction, Factory<Projectile> projectileFactory) {
        this.direction = direction;
        this.projectileFactory = projectileFactory;
    }

    public Tuple<Integer, Integer> getDirection() {
        return direction;
    }

    public Factory<Projectile> getProjectileFactory() {
        return projectileFactory;
    }
}
