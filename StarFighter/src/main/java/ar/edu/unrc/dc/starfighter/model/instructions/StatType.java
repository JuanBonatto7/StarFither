package ar.edu.unrc.dc.starfighter.model.instructions;

/**
 * Enumeration of entity stat types that can be modified by instructions.
 * Represents the different attributes of an entity that can be changed.
 */
public enum StatType {
    /** Current health points */
    CURRENT_HEALTH,
    /** Maximum health points */
    MAX_HEALTH,
    /** Armor/defence rating */
    ARMOUR,
    /** Energy points */
    ENERGY,
    /** Health regeneration per turn */
    REGEN
}
