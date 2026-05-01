package ar.edu.unrc.dc.starfighter.model.equipment.engines;

import ar.edu.unrc.dc.starfighter.model.equipment.EquipmentStats;

/**
 * Basic engine equipment implementation.
 * Provides standard movement and energy capabilities.
 */
public class SimpleEngine extends Engine {

    /**
     * Creates a simple engine with the specified stats.
     *
     * @param stats the equipment stats for this engine
     */
    public SimpleEngine(EquipmentStats stats) {
        super(stats);
    }
    
}
