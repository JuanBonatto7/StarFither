package ar.edu.unrc.dc.starfighter.model.equipment.engines;

import ar.edu.unrc.dc.starfighter.model.equipment.Equipment;
import ar.edu.unrc.dc.starfighter.model.equipment.EquipmentStats;

/**
 * Abstract base class for engine equipment.
 * Engines provide movement and energy-related stats to the starfighter.
 */
public abstract class Engine extends Equipment{

    /**
     * Creates engine equipment with the specified stats.
     *
     * @param stats the equipment stats for this engine
     */
    public Engine(EquipmentStats stats) {
        super(stats);
    }

}
