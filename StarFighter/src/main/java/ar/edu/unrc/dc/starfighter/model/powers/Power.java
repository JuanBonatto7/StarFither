package ar.edu.unrc.dc.starfighter.model.powers;

import ar.edu.unrc.dc.starfighter.model.GameState;

/**
 * Abstract base class for Starfighter powers.
 * All powers have a name, a cost (energy or health), and execute effects on the game state.
 */
public abstract class Power {
    private final String name;
    private final int cost;
    private final CostPowerType costType;

    /**
     * Creates a power with the specified attributes.
     *
     * @param name the name of this power
     * @param cost the resource cost to execute this power
     * @param costType whether the cost is energy or health
     */
    public Power(String name, int cost, CostPowerType costType) {
        this.name = name;
        this.cost = cost;
        this.costType = costType;
    }

    /**
     * Executes this power's effect on the game state.
     *
     * @param gameState the current game state to modify
     */
    public abstract void execute(GameState gameState);

    /**
     * Gets a description of this power's effect.
     *
     * @return a descriptive string of what this power does
     */
    public abstract String getDescription();

    public String getName() {
        return name;
    }

    public int getCost() {
        return cost;
    }

    public CostPowerType getCostType() {
        return costType;
    }
}
