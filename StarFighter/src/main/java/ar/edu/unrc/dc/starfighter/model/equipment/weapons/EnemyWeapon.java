package ar.edu.unrc.dc.starfighter.model.equipment.weapons;

import ar.edu.unrc.dc.starfighter.model.instructions.FireInstruction;

/**
 * Abstract base class for enemy weapons.
 * Enemy weapons implement the Weapon interface and use shoot specifications.
 */
public abstract class EnemyWeapon implements Weapon{
    
    /**
     * Creates an enemy weapon with shoot specifications.
     *
     * @param ShootSpecificationsList the list of shoot specifications (unused in base class)
     */
    public EnemyWeapon(ShootSpecificationsList ShootSpecificationsList) {
        
    }

    /**
     * Gets the fire instruction for this enemy weapon.
     *
     * @return the fire instruction
     */
    public abstract FireInstruction getFireInstruction();
}
