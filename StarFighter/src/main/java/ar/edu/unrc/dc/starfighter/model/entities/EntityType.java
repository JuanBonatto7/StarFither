package ar.edu.unrc.dc.starfighter.model.entities;

/**
 * Enumeration of different entity types in the game for classification and collision handling.
 */
public enum EntityType {
    /** The player's starfighter entity. */
    STARFIGHTER,
    /** Projectile entities that can deal damage. */
    PROJECTILE,
    /** Hostile enemy entities. */
    ENEMY
}
