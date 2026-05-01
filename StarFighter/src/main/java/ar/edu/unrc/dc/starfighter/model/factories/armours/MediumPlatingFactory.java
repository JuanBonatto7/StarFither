package ar.edu.unrc.dc.starfighter.model.factories.armours;

import ar.edu.unrc.dc.starfighter.model.equipment.EquipmentStats;
import ar.edu.unrc.dc.starfighter.model.equipment.armours.Armour;
import ar.edu.unrc.dc.starfighter.model.equipment.armours.SimpleArmour;
import ar.edu.unrc.dc.starfighter.model.factories.EquipmentFactory;

/**
 * Factory for creating Medium Plating armor equipment.
 * Provides balanced stats across all attributes.
 */
public class MediumPlatingFactory implements EquipmentFactory<Armour> {
    /**
     * Creates a Medium Plating armor with predefined stats.
     *
     * @return a new SimpleArmour instance with medium plating stats
     */
    @Override
    public Armour create() {
        int health = 100;
        int energy = 25;
        int healthRegen = 1;
        int energyRegen = 1;
        int armour = 8;
        int vision = 1;
        int move = 2;
        int moveCost = 3;
        
        EquipmentStats stats = new EquipmentStats(
            health,
            energy,
            healthRegen,
            energyRegen,
            armour,
            vision,
            move,
            moveCost
        );
        return new SimpleArmour(stats);
    }

    /**
     * Gets the product name for this factory.
     *
     * @return "Medium Plating"
     */
    @Override
    public String getProductName() {
        return "Medium Plating";
    }
    
    /**
     * Gets the product description with stat details.
     *
     * @return a string describing the armor stats
     */
    @Override
    public String getProductDescription() {
        return "HP:100, Energy:25, Regeneration:1/1, Armour:8, Vision:1, Movement:2, Movement Cost:3";
    }
}
