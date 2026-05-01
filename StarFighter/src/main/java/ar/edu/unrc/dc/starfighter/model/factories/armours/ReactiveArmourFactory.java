package ar.edu.unrc.dc.starfighter.model.factories.armours;

import ar.edu.unrc.dc.starfighter.model.equipment.EquipmentStats;
import ar.edu.unrc.dc.starfighter.model.equipment.armours.Armour;
import ar.edu.unrc.dc.starfighter.model.equipment.armours.SimpleArmour;
import ar.edu.unrc.dc.starfighter.model.factories.EquipmentFactory;

/**
 * Factory for creating Reactive Armour equipment.
 * Provides high regeneration rates and good movement but higher energy cost.
 */
public class ReactiveArmourFactory implements EquipmentFactory<Armour> {
    /**
     * Creates a Reactive Armour with predefined stats.
     *
     * @return a new SimpleArmour instance with reactive armor stats
     */
    @Override
    public Armour create() {
        int health = 90;
        int energy = 40;
        int healthRegen = 3;
        int energyRegen = 3;
        int armour = 8;
        int vision = 1;
        int move = 3;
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
     * @return "Reactive Armour"
     */
    @Override
    public String getProductName() {
        return "Reactive Armour";
    }
    
    /**
     * Gets the product description with stat details.
     *
     * @return a string describing the armor stats
     */
    @Override
    public String getProductDescription() {
        return "HP:90, Energy:40, Regeneration:3/3, Armour:8, Vision:1, Movement:3, Movement Cost:4";
    }
}
