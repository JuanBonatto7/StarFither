package ar.edu.unrc.dc.starfighter.model.instructions;

/**
 * Enumeration of possible action instruction types in the game.
 * Represents the different kinds of actions an entity can execute.
 */
public enum ActionInstructionType {
    /** Movement instruction for changing entity position */
    MOVE,
    /** Fire instruction for attacking with projectiles */
    FIRE,
    /** Stat modifier instruction for temporary attribute changes */
    STAT_MODIFIER,
    /** Spawn instruction for creating new entities */
    SPAWN,
    /** Heal instruction for restoring health to allies */
    HEAL
}
