package ar.edu.unrc.dc.starfighter.model.entities.starfighter;

import ar.edu.unrc.dc.starfighter.model.GameState;
import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.entities.Entity;
import ar.edu.unrc.dc.starfighter.model.entities.EntityType;
import ar.edu.unrc.dc.starfighter.model.entities.starfighter.moveBehaviors.StarfighterMoveBehavior;
import ar.edu.unrc.dc.starfighter.model.equipment.EquipmentStats;
import ar.edu.unrc.dc.starfighter.model.equipment.armours.Armour;
import ar.edu.unrc.dc.starfighter.model.equipment.engines.Engine;
import ar.edu.unrc.dc.starfighter.model.equipment.weapons.StarfighterWeapon;
import ar.edu.unrc.dc.starfighter.model.instructions.FireInstruction;
import ar.edu.unrc.dc.starfighter.model.instructions.MoveInstruction;
import ar.edu.unrc.dc.starfighter.model.powers.CostPowerType;
import ar.edu.unrc.dc.starfighter.model.powers.Power;

/**
 * Represents the player's starfighter entity with equipment, stats, and combat capabilities.
 * Combines weapon, armor, engine, and power equipment to determine overall performance.
 */
public class Starfighter extends Entity {
    private StarfighterWeapon weapon;
    private Armour armourEquipment;
    private Engine engine;
    private StarfighterMoveBehavior moveBehavior;
    private int maxEnergy;
    private int maxHealth;
    private int armour;
    private int healthRegen;
    private int energyRegen;
    private int vision;
    private int move;
    private int moveCost;

    private Power power;
    private int currentEnergy;
    private int currentHealth;

    /**
     * Creates a starfighter with the specified equipment and movement behavior.
     * Stats are computed by combining equipment stats.
     *
     * @param weapon the starfighter's weapon equipment
     * @param armour the starfighter's armor equipment
     * @param engine the starfighter's engine equipment
     * @param power the starfighter's special power
     * @param moveBehavior the movement behavior strategy
     */
    public Starfighter(StarfighterWeapon weapon, Armour armour, Engine engine, Power power, StarfighterMoveBehavior moveBehavior) {
        super(0);
        this.weapon = weapon;
        this.armourEquipment = armour;
        this.engine = engine;
        this.power = power;
        this.moveBehavior = moveBehavior;

        EquipmentStats combinedStats = computeCombinedStats(weapon, armour, engine);
        this.maxHealth = combinedStats.getHealth();
        this.armour = combinedStats.getArmour();
        this.maxEnergy = combinedStats.getEnergy();
        this.healthRegen = combinedStats.getHealthRegen();
        this.energyRegen = combinedStats.getEnergyRegen();
        this.vision = combinedStats.getVision();
        this.move = combinedStats.getMove();
        this.moveCost = combinedStats.getMoveCost();

        this.currentHealth = this.maxHealth;
        this.currentEnergy = this.maxEnergy;
    }

    /**
     * Computes the combined stats from weapon, armor, and engine equipment.
     *
     * @param weapon the weapon equipment
     * @param armour the armor equipment
     * @param engine the engine equipment
     * @return the combined equipment stats
     */
    private static EquipmentStats computeCombinedStats(StarfighterWeapon weapon, Armour armour, Engine engine) {
        EquipmentStats weaponStats = weapon.getEquipmentStats();
        EquipmentStats armourStats = armour.getEquipmentStats();
        EquipmentStats engineStats = engine.getEquipmentStats();
        
        return weaponStats.combine(armourStats).combine(engineStats);
    }

    public void recomputeCombinedStats() {
        EquipmentStats weaponStats = weapon.getEquipmentStats();
        EquipmentStats armourStats = armourEquipment.getEquipmentStats();
        EquipmentStats engineStats = engine.getEquipmentStats();
        


        EquipmentStats combinedStats = weaponStats.combine(armourStats).combine(engineStats);
        this.maxHealth = combinedStats.getHealth();
        this.armour = combinedStats.getArmour();
        this.maxEnergy = combinedStats.getEnergy();
        this.healthRegen = combinedStats.getHealthRegen();
        this.energyRegen = combinedStats.getEnergyRegen();
        this.vision = combinedStats.getVision();
        this.move = combinedStats.getMove();
        this.moveCost = combinedStats.getMoveCost();

        this.currentHealth = this.maxHealth;
        this.currentEnergy = this.maxEnergy;
    }

    /**
     * Gets the move instruction based on the movement behavior and input deltas.
     *
     * @param moves a tuple of vertical and horizontal movement amounts
     * @return the move instruction to execute
     */
    public MoveInstruction getMoveInstruction(Tuple<Integer, Integer> moves) {
        return moveBehavior.getMoveInstruction(moves);
    }

    /**
     * Gets the fire instruction from the equipped weapon.
     *
     * @return the fire instruction
     */
    public FireInstruction getFireInstruction(){
        return weapon.getFireInstruction();
    }

    public int getCurrentEnergy() {
        return currentEnergy;
    }

    public int getCurrentHealth() {
        return currentHealth;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getMaxEnergy() {
        return maxEnergy;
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

    public int getHealthRegen() {
        return healthRegen;
    }

    public int getEnergyRegen() {
        return energyRegen;
    }

    public int getWeaponFireCost() {
        return weapon.getFireCost();
    }

    public Armour getArmourEquipment(){
        return armourEquipment;
    }

    public void setArmourEquipment(Armour armourEquipment){
        this.armourEquipment = armourEquipment;
    }

    public Engine getEngine(){
        return engine;
    }
    
    public void setEngine(Engine engine){
        this.engine = engine;
    }

    /**
     * Applies health and energy regeneration each turn.
     * Health regenerates only if current health is less than maximum.
     * Energy regenerates only if current energy is less than maximum.
     */
    public void applyRegeneration() {
        regenHealth();
        regenEnergy();
    }

    private void regenHealth() {
        if (currentHealth < maxHealth) {
            int healthToRecover = Math.min(healthRegen, maxHealth - currentHealth);
            currentHealth += healthToRecover;
        }
    }

    private void regenEnergy() {
        if (currentEnergy < maxEnergy) {
            int energyToRecover = Math.min(energyRegen, maxEnergy - currentEnergy);
            currentEnergy += energyToRecover;
        }
    }

    /**
     * Consumes a specified amount of energy from the starfighter.
     * Energy cannot go below 0.
     *
     * @param amount the amount of energy to consume
     */
    public void consumeEnergy(int amount) {
        currentEnergy = Math.max(0, currentEnergy - amount);
    }

    /**
     * Applies damage to the starfighter mitigated by armor.
     * Effective damage is max(damage - armor, 0).
     * Health cannot go below 0.
     *
     * @param damage the raw damage amount received
     */
    public void takeDamage(int damage) {
        int effectiveDamage = Math.max(damage - armour, 0);
        reducedHealth(effectiveDamage);
    }

    /**
     * Applies direct damage to the starfighter ignoring armor.
     * Health cannot go below 0.
     *
     * @param amount the direct damage amount to receive
     */
    public void takeUnmitigatedDamage(int amount) {
        reducedHealth(amount);
    }

    private void reducedHealth(int damageAmount) {
        currentHealth = Math.max(0, currentHealth - damageAmount);
    }

    /**
     * Increases the current energy of the starfighter.
     * Can exceed maxEnergy (for Overcharge).
     *
     * @param amount the amount of energy to increase
     */
    public void increaseEnergy(int amount) {
        currentEnergy += amount;
    }

    /**
     * Increases the current health of the starfighter.
     * Can exceed maxHealth (for Repair).
     *
     * @param amount the amount of health to increase
     */
    public void increaseHealth(int amount) {
        currentHealth += amount;
    }

    
    public Power getPower() {
        return power;
    }

    public void setPower(Power power) {
        this.power = power;
    }

    public void setCurrentHealth(int health) {
        this.currentHealth = health;
    }

    public void setCurrentEnergy(int energy) {
        this.currentEnergy = energy;
    }

    public void setArmour(int armour) {
        this.armour = armour;
    }

    public void setWeapon(StarfighterWeapon weapon) {
        this.weapon = weapon;
    }

    /**
     * Executes the equipped power using the current game state.
     *
     * @param gameState the current game state
     */
    public void executePower(GameState gameState) {
        power.execute(gameState);
    }

    public boolean isPowerNull() {
        return power == null;
    }

    public boolean isPowerEnergyBased() {
        return power.getCostType() == CostPowerType.ENERGY;
    }

    public int getPowerCost() {
        return power.getCost();
    }

    /**
     * Gets the entity type classification.
     *
     * @return {@link EntityType#STARFIGHTER}
     */
    @Override
    public EntityType getEntityType() {
        return EntityType.STARFIGHTER;
    }

    /**
     * Checks if the starfighter is destroyed based on health.
     *
     * @return true if health is zero or less, false otherwise
     */
    @Override
    public boolean isDestroyed() {
        return currentHealth <= 0;
    }
}
