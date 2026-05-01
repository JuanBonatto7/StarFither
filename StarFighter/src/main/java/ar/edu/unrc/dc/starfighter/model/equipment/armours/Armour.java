package ar.edu.unrc.dc.starfighter.model.equipment.armours;

import ar.edu.unrc.dc.starfighter.model.equipment.Equipment;
import ar.edu.unrc.dc.starfighter.model.equipment.EquipmentStats;

/**
 * Abstract base class for armor equipment.
 * Armor provides defensive stats to the starfighter.
 */
public abstract class Armour extends Equipment{

    /**
     * Creates armor equipment with the specified stats.
     *
     * @param stats the equipment stats for this armor
     */
    public Armour(EquipmentStats stats) {
        super(stats);
    }

}
