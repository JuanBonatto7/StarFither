package ar.edu.unrc.dc.starfighter.model.factories;

/**
 * Factory interface for creating equipment instances.
 * Extends the generic Factory interface to add equipment-specific functionality.
 * Implementations should provide descriptions of the created equipment.
 *
 * @param <T> the type of equipment to create
 */
public interface EquipmentFactory<T> extends Factory<T> {
    /**
     * Gets the description of the product created by this factory.
     *
     * @return a detailed description of the equipment's stats and properties
     */
    String getProductDescription();
}
