package ar.edu.unrc.dc.starfighter.model.factories.engines;

import ar.edu.unrc.dc.starfighter.model.equipment.EquipmentStats;
import ar.edu.unrc.dc.starfighter.model.equipment.engines.Engine;
import ar.edu.unrc.dc.starfighter.model.equipment.engines.SimpleEngine;
import ar.edu.unrc.dc.starfighter.model.factories.EquipmentFactory;

/**
 * Factory for creating Boost engine equipment.
 * Emphasizes mobility and energy regeneration over defensive capabilities.
 */
public class BoostEngineFactory implements EquipmentFactory<Engine> {
    private static final int HEALTH = 60;
    private static final int ENERGY = 70;
    private static final int HEALTH_REGEN = 1;
    private static final int ENERGY_REGEN = 3;
    private static final int ARMOUR = 1;
    private static final int VISION = 2;
    private static final int MOVE = 4;
    private static final int MOVE_COST = 0;
    /**
     * Creates a Boost engine optimized for speed and mobility.
     *
     * @return a new Boost engine instance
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
        return "Boost Engine";
    }

    /**
     * Returns a detailed description of the Boost engine's specifications.
     *
     * @return a string describing the engine's stats
     */
    @Override
    public String getProductDescription() {
        return "HP:60, Energy:70, Regeneration:1/3, Armour:1, Vision:2, Movement:4, Movement Cost:0";
    }
}
