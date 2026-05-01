package ar.edu.unrc.dc.starfighter.model.factories;

/**
 * Generic factory interface for creating objects.
 * Provides methods to create instances and retrieve product metadata.
 * This is the base interface for all factory implementations in the system.
 *
 * @param <T> the type of object to create
 */
public interface Factory<T> {
    /**
     * Creates a new instance of the object.
     *
     * @return a new instance of type T
     */
    T create();

    /**
     * Gets the name of the product created by this factory.
     *
     * @return the product name
     */
    String getProductName();
}
