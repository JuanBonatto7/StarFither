package ar.edu.unrc.dc.starfighter.model.factories.idGenerators;

/**
 * Singleton provider for the DecreasingIdGenerator instance.
 * Ensures a single shared instance of DecreasingIdGenerator throughout the application.
 * Provides reset and custom instance setter methods for testing purposes.
 */
public class DecreasingIdGeneratorSingleton {
    private static IdGenerator instance;

    /**
     * Private constructor to prevent direct instantiation.
     */
    private DecreasingIdGeneratorSingleton() {
        // Private constructor to prevent instantiation
    }

    /**
     * Gets the singleton instance of DecreasingIdGenerator.
     * Creates the instance lazily on first call with initial value of -1.
     *
     * @return the singleton IdGenerator instance
     */
    public static IdGenerator getInstance() {
        if (instance == null) {
            instance = new DecreasingIdGenerator(-1);
        }
        return instance;
    }

    /**
     * Sets a custom IdGenerator instance for testing purposes.
     *
     * @param idGenerator the custom instance to use
     */
    public static void setInstance(IdGenerator idGenerator) {
        instance = idGenerator;
    }

    /**
     * Resets the singleton instance to null for testing purposes.
     */
    public static void reset() {
        instance = null;
    }
}
