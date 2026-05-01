package ar.edu.unrc.dc.starfighter.model.entities.enemies;

/**
 * Represents the statistics and state of an enemy entity.
 * Manages health, armor, regeneration, and visibility attributes.
 */
public class EnemyStats {
    private int maxHealth;
    private int currentHealth;
    private int armour;
    private int healthRegeneration;
    private final int vision;
    private boolean seenByStarfighter;
    private boolean canSeeStarfighter;
    
    /**
     * Creates enemy stats with the specified attributes.
     *
     * @param maxHealth the maximum health value
     * @param armour the armor value that reduces incoming damage
     * @param healthRegen the health regeneration rate
     * @param vision the vision range for detecting other entities
     */
    public EnemyStats(int maxHealth, int armour, int healthRegen, int vision) {
        this.maxHealth = maxHealth;
        this.currentHealth = maxHealth;
        this.armour = armour;
        this.healthRegeneration = healthRegen;
        this.vision = vision;
    }

    /**
     * Heals the enemy by the specified amount, not exceeding maximum health.
     *
     * @param amount the amount of health to restore
     */
    public void heal(int amount) {
        this.currentHealth = Math.min(this.currentHealth + amount, this.maxHealth);
    }

    /**
     * Applies damage to the enemy, reduced by armor.
     *
     * @param damage the raw damage amount
     */
    public void takeDamage(int damage) {
        int effectiveDamage = Math.max(damage - this.armour, 0);
        this.currentHealth = Math.max(this.currentHealth - effectiveDamage, 0);
    }
    
    public int getCurrentHealth() {
        return currentHealth;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getArmour() {
        return armour;
    }

    public int getVision() {
        return vision;
    }

    public boolean isSeenByStarfighter() {
        return seenByStarfighter;
    }

    public void setSeenByStarfighter(boolean seen) {
        this.seenByStarfighter = seen;
    }

    public boolean canSeeStarfighter() {
        return canSeeStarfighter;
    }

    public void setCanSeeStarfighter(boolean canSee) {
        this.canSeeStarfighter = canSee;
    }

    public int getHealthRegeneration() {
        return healthRegeneration;
    }

    public void increaseArmour(int amount) {
        this.armour += amount;
    }

    public void increaseMaxHealth(int amount) {
        this.maxHealth += amount;
    }

    public void increaseRegen(int amount) {
        this.healthRegeneration += amount;
    }

    public void setCurrentHealth(int health) {
        this.currentHealth = Math.min(health, this.maxHealth);
    }
}
