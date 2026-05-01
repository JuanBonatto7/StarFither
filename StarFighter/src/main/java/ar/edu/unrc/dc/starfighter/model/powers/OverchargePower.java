package ar.edu.unrc.dc.starfighter.model.powers;

import ar.edu.unrc.dc.starfighter.model.GameState;
import ar.edu.unrc.dc.starfighter.model.entities.starfighter.Starfighter;

/**
 * Power that converts Starfighter health into energy.
 * Allows up to 50 health to be converted at a 2:1 ratio (2 energy per health).
 * Starfighter always maintains at least 1 health and can exceed maximum energy.
 */
public class OverchargePower extends Power {
    private static final String NAME = "Overcharge";
    private static final int COST = 0;
    private static final int MAX_HEALTH_TO_SPEND = 50;
    private static final int ENERGY_PER_HEALTH = 2;
    private static final int MIN_HEALTH_TO_SURVIVE = 1;

    /**
     * Creates an overcharge power that costs health to execute.
     */
    public OverchargePower() {
        super(NAME, COST, CostPowerType.HEALTH);
    }

    /**
     * Executes the power by converting health to energy.
     *
     * @param gameState the current game state
     */
    @Override
    public void execute(GameState gameState) {
        Starfighter starfighter = gameState.getStarfighter();
        int healthToConvert = calculateHealthToConvert(starfighter);
        convertHealthToEnergy(starfighter, healthToConvert);
    }

    /**
     * Calculates the amount of health that can be converted to energy.
     *
     * @param starfighter the starfighter entity
     * @return the amount of health to convert
     */
    private int calculateHealthToConvert(Starfighter starfighter) {
        int currentHealth = starfighter.getCurrentHealth();
        int maxHealthToSpend = Math.min(MAX_HEALTH_TO_SPEND, currentHealth - MIN_HEALTH_TO_SURVIVE);
        return Math.max(0, maxHealthToSpend);
    }

    /**
     * Converts the specified health amount to energy.
     *
     * @param starfighter the starfighter entity
     * @param healthToConvert the amount of health to convert
     */
    private void convertHealthToEnergy(Starfighter starfighter, int healthToConvert) {
        starfighter.takeUnmitigatedDamage(healthToConvert);
        int energyToGain = healthToConvert * ENERGY_PER_HEALTH;
        starfighter.increaseEnergy(energyToGain);
    }

    @Override
    public String getDescription() {
        return "Convert up to 50 HP into 2 Energy per HP. Starfighter always survives with minimum 1 HP. Can exceed maximum energy";
    }
}
