package ar.edu.unrc.dc.starfighter.model.equipment.weapons;

import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.entities.projectiles.Projectile;
import ar.edu.unrc.dc.starfighter.model.equipment.EquipmentStats;
import ar.edu.unrc.dc.starfighter.model.instructions.FireInstruction;
import java.util.List;

/**
 * Simple implementation of a starfighter weapon.
 * Fires projectiles in multiple directions based on specifications.
 */
public class SimpleWeapon extends StarfighterWeapon {

    private final List<ShootSpecifics> shootSpecifications;

    /**
     * Creates a simple weapon with stats, fire cost, and shoot specifications.
     *
     * @param stats the equipment stats
     * @param fireCost the energy cost to fire
     * @param shootSpecificationsList the list of shoot specifications
     */
    public SimpleWeapon(EquipmentStats stats, int fireCost, ShootSpecificationsList shootSpecificationsList) {
        super(stats, fireCost, shootSpecificationsList);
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
