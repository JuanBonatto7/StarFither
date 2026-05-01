package ar.edu.unrc.dc.starfighter.model.equipment.weapons;

import ar.edu.unrc.dc.starfighter.model.instructions.FireInstruction;

/**
 * Interface for weapon equipment that can generate fire instructions.
 * Weapons define how projectiles are fired in different directions.
 */
public interface Weapon {
    
    /**
     * Gets the fire instruction for this weapon.
     * The instruction contains all the projectiles to be fired and their directions.
     *
     * @return the fire instruction
     */
    public abstract FireInstruction getFireInstruction();
}
