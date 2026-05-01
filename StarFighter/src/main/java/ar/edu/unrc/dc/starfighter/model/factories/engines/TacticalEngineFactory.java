package ar.edu.unrc.dc.starfighter.model.factories.engines;

import ar.edu.unrc.dc.starfighter.model.equipment.EquipmentStats;
import ar.edu.unrc.dc.starfighter.model.equipment.engines.Engine;
import ar.edu.unrc.dc.starfighter.model.equipment.engines.SimpleEngine;
import ar.edu.unrc.dc.starfighter.model.factories.EquipmentFactory;

/**
 * Factory for creating Tactical engine equipment.
 * Prioritizes energy efficiency and movement cost reduction with balanced defensive stats.
 */
public class TacticalEngineFactory implements EquipmentFactory<Engine> {
    private static final int HEALTH = 90;
    private static final int ENERGY = 150;
    private static final int HEALTH_REGEN = 1;
    private static final int ENERGY_REGEN = 2;
    private static final int ARMOUR = 1;
    private static final int VISION = 3;
    private static final int MOVE = 2;
    private static final int MOVE_COST = 1;
    /**
     * Creates a Tactical engine optimized for efficient energy usage.
     *
     * @return a new Tactical engine instance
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
        return "Tactical Engine";
    }

    /**
     * Returns a detailed description of the Tactical engine's specifications.
     *
     * @return a string describing the engine's stats
     */
    @Override
    public String getProductDescription() {
        return "HP:90, Energy:150, Regeneration:1/2, Armour:1, Vision:3, Movement:2, Movement Cost:1";
    }
}
