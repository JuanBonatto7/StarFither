package ar.edu.unrc.dc.starfighter.model.equipment.weapons;

import ar.edu.unrc.dc.starfighter.model.equipment.Equipment;
import ar.edu.unrc.dc.starfighter.model.equipment.EquipmentStats;
import ar.edu.unrc.dc.starfighter.model.instructions.FireInstruction;

/**
 * Abstract base class for starfighter weapons.
 * Provides equipment stats and fire cost, with shoot specifications.
 */
public abstract class StarfighterWeapon extends Equipment implements Weapon {

    protected int fireCost;
    

    /**
     * Creates a starfighter weapon with stats, fire cost, and shoot specifications.
     *
     * @param stats the equipment stats
     * @param fireCost the energy cost to fire this weapon
     * @param ShootSpecificationsList the list of shoot specifications (unused in base class)
     */
    public StarfighterWeapon(EquipmentStats stats, int fireCost, ShootSpecificationsList ShootSpecificationsList) {
        super(stats);
        this.fireCost = fireCost;
    }

    public int getFireCost() {
        return fireCost;
    }

    public abstract FireInstruction getFireInstruction();
    
}
