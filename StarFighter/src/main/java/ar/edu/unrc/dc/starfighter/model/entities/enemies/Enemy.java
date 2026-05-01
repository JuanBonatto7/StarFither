package ar.edu.unrc.dc.starfighter.model.entities.enemies;

import java.util.List;

import ar.edu.unrc.dc.starfighter.model.GameState;
import ar.edu.unrc.dc.starfighter.model.StarfighterActionType;
import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.entities.Entity;
import ar.edu.unrc.dc.starfighter.model.entities.EntityType;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.preemptiveActions.PreemptiveAction;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.regularActions.RegularAction;
import ar.edu.unrc.dc.starfighter.model.instructions.ActionInstruction;

/**
 * Represents a hostile entity on the board with combat stats and behavior patterns.
 * Enemies can perform both preemptive reactions to player actions and regular autonomous actions.
 */
public class Enemy extends Entity {
    private final String name;
    private final EnemyStats stats;
    private final PreemptiveAction preemptiveAction;
    private final RegularAction regularAction;
    private boolean turnEnded;
    private boolean justSpawned;

    /**
     * Creates an enemy with specific stats and behavior patterns.
     *
     * @param id unique entity identifier
     * @param name enemy type name
     * @param stats combat and health statistics
     * @param preemptiveAction reaction behavior to player actions
     * @param regularAction autonomous behavior during enemy turn phase
     */
    public Enemy(int id, String name, EnemyStats stats, PreemptiveAction preemptiveAction, RegularAction regularAction) {
        super(id);
        this.name = name;
        this.stats = stats;
        this.preemptiveAction = preemptiveAction;
        this.regularAction = regularAction;
        this.turnEnded = false;
        this.justSpawned = false;
    }

    public String getName() {
        return name;
    }

    /**
     * Restores health to the enemy up to its maximum health.
     *
     * @param amount health points to restore
     */
    public void heal(int amount) {
        stats.heal(amount);
    }

    /**
     * Applies incoming damage reduced by armour. Marks the enemy as destroyed if health reaches zero.
     *
     * @param damage raw damage before armour reduction
     */
    public void takeDamage(int damage) {
        stats.takeDamage(damage);
    }

    public PreemptiveAction getPreemptiveAction() {
        return preemptiveAction;
    }

    public RegularAction getRegularAction() {
        return regularAction;
    }

    public int getCurrentHealth() {
        return stats.getCurrentHealth();
    }

    @Override
    public boolean isDestroyed() {
        boolean currentEnemyState = stats.getCurrentHealth() <= 0;
        return currentEnemyState;
    }

    @Override
    public EntityType getEntityType() {
        return EntityType.ENEMY;
    }

    public int getArmour() {
        return stats.getArmour();
    }

    public int getHealthRegeneration() {
        return stats.getHealthRegeneration();
    }

    public int getVision() {
        return stats.getVision();
    }

    public boolean canSeeStarfighter() {
        return stats.canSeeStarfighter();
    }

    public void setCanSeeStarfighter(boolean canSee) {
        stats.setCanSeeStarfighter(canSee);
    }

    public boolean isSeenByStarfighter() {
        return stats.isSeenByStarfighter();
    }

    public void setSeenByStarfighter(boolean seen) {
        stats.setSeenByStarfighter(seen);
    }

    public boolean hasTurnEnded() {
        return turnEnded;
    }

    public void setTurnEnded(boolean turnEnded) {
        this.turnEnded = turnEnded;
    }

    public boolean isJustSpawned() {
        return justSpawned;
    }

    public void setJustSpawned(boolean justSpawned) {
        this.justSpawned = justSpawned;
    }

    public void setCurrentHealth(int health) {
        stats.setCurrentHealth(health);
    }

    public void increaseArmour(int amount) {
        stats.increaseArmour(amount);
    }

    public void increaseMaxHealth(int amount) {
        stats.increaseMaxHealth(amount);
    }

    public void increaseRegen(int amount) {
        stats.increaseRegen(amount);
    }

    /**
     * Generates preemptive action instructions in response to the player's action choice.
     * Provides game context to the action if required.
     *
     * @param starfighterAction the action chosen by the player this turn
     * @param gameState the current game state for context
     * @param position this enemy's position on the board
     * @return ordered list of action instructions to execute
     */
    public List<ActionInstruction> getPreemptiveActionsInstructions(StarfighterActionType starfighterAction, GameState gameState, Tuple<Integer, Integer> position) {
        boolean needsContext = preemptiveAction.needsContext();
        if (needsContext) {
            preemptiveAction.setContext(gameState, position);
        }
        return preemptiveAction.getPreemptiveActionsInstructions(starfighterAction);
    }

    /**
     * Generates regular autonomous action instructions based on whether the enemy can see the starfighter.
     *
     * @return ordered list of action instructions to execute
     */
    public List<ActionInstruction> getRegularActionsInstructions() {
        boolean canSee = canSeeStarfighter();
        return regularAction.getRegularActionsInstructions(canSee);
    }
}
