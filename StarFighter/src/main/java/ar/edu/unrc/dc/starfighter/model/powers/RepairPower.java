package ar.edu.unrc.dc.starfighter.model.powers;

import ar.edu.unrc.dc.starfighter.model.GameState;
import ar.edu.unrc.dc.starfighter.model.entities.starfighter.Starfighter;

/**
 * Power that restores health to the Starfighter.
 * Heals a fixed amount of health and can exceed the maximum health value.
 */
public class RepairPower extends Power {
    private static final String NAME = "Repair";
    private static final int ENERGY_COST = 20;
    private static final int HEALTH_RESTORED = 50;

    /**
     * Creates a repair power with fixed energy cost.
     */
    public RepairPower() {
        super(NAME, ENERGY_COST, CostPowerType.ENERGY);
    }

    /**
     * Executes the power by restoring health to Starfighter.
     *
     * @param gameState the current game state
     */
    @Override
    public void execute(GameState gameState) {
        Starfighter starfighter = gameState.getStarfighter();
        starfighter.increaseHealth(HEALTH_RESTORED);
    }

    @Override
    public String getDescription() {
        return "Restore 50 HP, even exceeding maximum health";
    }
}
