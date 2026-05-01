package ar.edu.unrc.dc.starfighter.model.entities;

/**
 * Abstract base class for all game entities.
 * Provides common functionality like unique identification and destruction state.
 */
public abstract class Entity {
    protected final int id;

    /**
     * Creates an entity with a unique identifier.
     *
     * @param id the unique identifier for this entity
     */
    public Entity(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public abstract EntityType getEntityType();

    /**
     * Checks if this entity is destroyed.
     * Default implementation returns false; subclasses should override as needed.
     *
     * @return true if destroyed, false otherwise
     */
    public boolean isDestroyed() {
        return false;
    }

}
