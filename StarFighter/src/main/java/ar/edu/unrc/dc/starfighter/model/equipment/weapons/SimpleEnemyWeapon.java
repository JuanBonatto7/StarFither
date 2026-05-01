package ar.edu.unrc.dc.starfighter.model.equipment.weapons;

import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.entities.projectiles.Projectile;
import ar.edu.unrc.dc.starfighter.model.instructions.FireInstruction;
import java.util.List;

/**
 * Simple implementation of an enemy weapon.
 * Fires projectiles in multiple directions based on specifications.
 */
public class SimpleEnemyWeapon extends EnemyWeapon {
    private final List<ShootSpecifics> shootSpecifications;

    /**
     * Creates a simple enemy weapon with shoot specifications.
     *
     * @param shootSpecificationsList the list of shoot specifications
     */
    public SimpleEnemyWeapon(ShootSpecificationsList shootSpecificationsList) {
        super(shootSpecificationsList);
        this.shootSpecifications = shootSpecificationsList.getSpecifications();
    }

    /**
     * Generates a fire instruction by creating projectiles for each shoot specification.
     *
     * @return the fire instruction with all projectiles and directions
     */
    @Override
    public FireInstruction getFireInstruction() {
        FireInstruction fireInstruction = new FireInstruction();
        for (ShootSpecifics spec : shootSpecifications) {
            Tuple<Integer, Integer> direction = spec.getDirection();
            Projectile projectile = spec.getProjectileFactory().create();
            fireInstruction.addFire(direction, projectile);
        }
        return fireInstruction;
    }
}
