package ar.edu.unrc.dc.starfighter.model.equipment;

/**
 * Abstract base class for all equipment items.
 * Equipment provides stats that affect the starfighter's capabilities.
 */
public abstract class Equipment {
    private EquipmentStats stats;

    /**
     * Creates equipment with the specified stats.
     *
     * @param stats the stats provided by this equipment
     */
    public Equipment(EquipmentStats stats) {
        this.stats = stats;
    }

    public EquipmentStats getEquipmentStats() {
        return stats;
    }
}
