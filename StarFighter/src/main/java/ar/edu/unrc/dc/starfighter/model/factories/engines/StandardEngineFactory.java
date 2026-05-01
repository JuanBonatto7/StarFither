package ar.edu.unrc.dc.starfighter.model.factories.engines;

import ar.edu.unrc.dc.starfighter.model.equipment.EquipmentStats;
import ar.edu.unrc.dc.starfighter.model.equipment.engines.Engine;
import ar.edu.unrc.dc.starfighter.model.equipment.engines.SimpleEngine;
import ar.edu.unrc.dc.starfighter.model.factories.EquipmentFactory;

/**
 * Factory for creating Standard engine equipment.
 * Provides a balanced configuration with moderate stats across all attributes.
 */
public class StandardEngineFactory implements EquipmentFactory<Engine> {
    private static final int HEALTH = 100;
    private static final int ENERGY = 100;
    private static final int HEALTH_REGEN = 2;
    private static final int ENERGY_REGEN = 2;
    private static final int ARMOUR = 1;
    private static final int VISION = 3;
    private static final int MOVE = 2;
    private static final int MOVE_COST = 2;
    /**
     * Creates a Standard engine with balanced stats.
     *
     * @return a new Standard engine instance
     */
    @Override
    public Engine create() {
        EquipmentStats stats = new EquipmentStats(
            HEALTH,
            ENERGY,
            HEALTH_REGEN,
            ENERGY_REGEN,
            ARMOUR,
            VISION,
            MOVE,
            MOVE_COST
        );
        return new SimpleEngine(stats);
    }

    @Override
    public String getProductName() {
        return "Standard Engine";
    }

    /**
     * Returns a detailed description of the Standard engine's specifications.
     *
     * @return a string describing the engine's stats
     */
    @Override
    public String getProductDescription() {
        return "HP:100, Energy:100, Regeneration:2/2, Armour:1, Vision:3, Movement:2, Movement Cost:2";
    }
}
