package ar.edu.unrc.dc.starfighter.model.equipment.armours;

import ar.edu.unrc.dc.starfighter.model.equipment.EquipmentStats;

/**
 * Basic armor equipment implementation.
 * Provides standard defensive capabilities.
 */
public class SimpleArmour extends Armour {

    /**
     * Creates a simple armor with the specified stats.
     *
     * @param stats the equipment stats for this armor
     */
    public SimpleArmour(EquipmentStats stats) {
        super(stats);
    }
    
}
