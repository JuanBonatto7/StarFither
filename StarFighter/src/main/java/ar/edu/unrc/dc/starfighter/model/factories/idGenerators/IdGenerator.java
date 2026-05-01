package ar.edu.unrc.dc.starfighter.model.factories.idGenerators;

/**
 * Interface for generating unique identifiers.
 * Implementations can provide different strategies for ID generation.
 */
public interface IdGenerator {
    /**
     * Generates and returns the next identifier.
     *
     * @return the next generated identifier
     */
    int nextId();
}
