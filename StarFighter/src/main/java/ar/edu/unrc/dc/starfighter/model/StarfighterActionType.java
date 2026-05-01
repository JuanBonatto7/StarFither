package ar.edu.unrc.dc.starfighter.model;

/**
 * Enum representing all possible actions a Starfighter can perform during active gameplay.
 * Each action type corresponds to a specific command the player can execute.
 */
public enum StarfighterActionType {
    /** Do nothing, skip the turn without performing any action */
    PASS,
    /** Move the Starfighter to an adjacent position on the board */
    MOVE,
    /** Fire projectiles from the Starfighter's equipped weapon */
    FIRE,
    /** Activate the Starfighter's special power ability */
    POWER
}
