package ar.edu.unrc.dc.starfighter.model.factories.armours;

import ar.edu.unrc.dc.starfighter.model.equipment.EquipmentStats;
import ar.edu.unrc.dc.starfighter.model.equipment.armours.Armour;
import ar.edu.unrc.dc.starfighter.model.equipment.armours.SimpleArmour;
import ar.edu.unrc.dc.starfighter.model.factories.EquipmentFactory;

/**
 * Factory for creating Heavy Plating armor equipment.
 * Provides high armor and health but reduces movement and increases energy cost.
 */
public class HeavyPlatingFactory implements EquipmentFactory<Armour> {
    /**
     * Creates a Heavy Plating armor with predefined stats.
     *
     * @return a new SimpleArmour instance with heavy plating stats
     */
    @Override
    public Armour create() {
        int health = 135;
        int energy = 20;
        int healthRegen = 2;
        int energyRegen = 1;
        int armour = 12;
        int vision = 0;
        int move = 1;
        int moveCost = 4;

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
     * @return "Heavy Plating"
     */
    @Override
    public String getProductName() {
        return "Heavy Plating";
    }
    
    /**
     * Gets the product description with stat details.
     *
     * @return a string describing the armor stats
     */
    @Override
    public String getProductDescription() {
        return "HP:135, Energy:20, Regeneration:2/1, Armour:12, Vision:0, Movement:1, Movement Cost:4";
    }
}
