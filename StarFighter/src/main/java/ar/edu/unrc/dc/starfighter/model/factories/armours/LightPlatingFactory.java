package ar.edu.unrc.dc.starfighter.model.factories.armours;

import ar.edu.unrc.dc.starfighter.model.equipment.EquipmentStats;
import ar.edu.unrc.dc.starfighter.model.equipment.armours.Armour;
import ar.edu.unrc.dc.starfighter.model.equipment.armours.SimpleArmour;
import ar.edu.unrc.dc.starfighter.model.factories.EquipmentFactory;

/**
 * Factory for creating Light Plating armor equipment.
 * Provides balanced stats with good movement and energy but lower armor.
 */
public class LightPlatingFactory implements EquipmentFactory<Armour> {
    /**
     * Creates a Light Plating armor with predefined stats.
     *
     * @return a new SimpleArmour instance with light plating stats
     */
    @Override
    public Armour create() {
        int health = 80;
        int energy = 30;
        int healthRegen = 1;
        int energyRegen = 2;
        int armour = 5;
        int vision = 2;
        int move = 3;
        int moveCost = 1;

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
     * @return "Light Plating"
     */
    @Override
    public String getProductName() {
        return "Light Plating";
    }
    
    /**
     * Gets the product description with stat details.
     *
     * @return a string describing the armor stats
     */
    @Override
    public String getProductDescription() {
        return "HP:80, Energy:30, Regeneration:1/2, Armour:5, Vision:2, Movement:3, Movement Cost:1";
    }
}
