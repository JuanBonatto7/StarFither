package ar.edu.unrc.dc.starfighter.model.equipment;

/**
 * Represents the statistical attributes provided by equipment.
 * Stats include health, energy, regeneration rates, armor, vision, movement, and costs.
 */
public class EquipmentStats {
    private final int health;
    private final int energy;
    private final int healthRegen;
    private final int energyRegen;
    private final int armour;
    private final int vision;
    private final int move;
    private final int moveCost;

    /**
     * Creates equipment stats with the specified values.
     *
     * @param health health bonus
     * @param energy energy bonus
     * @param healthRegen health regeneration rate
     * @param energyRegen energy regeneration rate
     * @param armour armor rating
     * @param vision vision range
     * @param move movement points
     * @param moveCost energy cost per movement point
     */
    public EquipmentStats(int health, int energy, int healthRegen, int energyRegen, int armour, int vision, int move,
            int moveCost) {
        this.health = health;
        this.energy = energy;
        this.healthRegen = healthRegen;
        this.energyRegen = energyRegen;
        this.armour = armour;
        this.vision = vision;
        this.move = move;
        this.moveCost = moveCost;
    }

    public int getHealth() {
        return health;
    }

    public int getEnergy() {
        return energy;
    }

    public int getHealthRegen() {
        return healthRegen;
    }

    public int getEnergyRegen() {
        return energyRegen;
    }

    public int getArmour() {
        return armour;
    }

    public int getVision() {
        return vision;
    }

    public int getMove() {
        return move;
    }

    public int getMoveCost() {
        return moveCost;
    }

    /**
     * Combines this equipment stats with another, adding all values.
     *
     * @param other the other equipment stats to combine with
     * @return new combined equipment stats
     */
    public EquipmentStats combine(EquipmentStats other) {
        return new EquipmentStats(
                this.health + other.health,
                this.energy + other.energy,
                this.healthRegen + other.healthRegen,
                this.energyRegen + other.energyRegen,
                this.armour + other.armour,
                this.vision + other.vision,
                this.move + other.move,
                this.moveCost + other.moveCost);
    }

    /**
     * Returns a display string representation of the stats.
     *
     * @return formatted string of all stats
     */
    public String toDisplayString() {
        return "HP:" + health +
                ", Energy:" + energy +
                ", Regen:" + healthRegen + "/" + energyRegen +
                ", Armour:" + armour +
                ", Vision:" + vision +
                ", Move:" + move +
                ", Move Cost:" + moveCost;
    }
}
