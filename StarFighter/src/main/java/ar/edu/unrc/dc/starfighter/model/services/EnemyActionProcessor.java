package ar.edu.unrc.dc.starfighter.model.services;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unrc.dc.starfighter.model.CollisionManager;
import ar.edu.unrc.dc.starfighter.model.GameState;
import ar.edu.unrc.dc.starfighter.model.StarfighterActionType;
import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.entities.Entity;
import ar.edu.unrc.dc.starfighter.model.entities.EntityType;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.Enemy;
import ar.edu.unrc.dc.starfighter.model.entities.projectiles.Projectile;
import ar.edu.unrc.dc.starfighter.model.entities.starfighter.Starfighter;
import ar.edu.unrc.dc.starfighter.model.factories.Factory;
import ar.edu.unrc.dc.starfighter.model.instructions.ActionInstruction;
import ar.edu.unrc.dc.starfighter.model.instructions.FireInstruction;
import ar.edu.unrc.dc.starfighter.model.instructions.HealInstruction;
import ar.edu.unrc.dc.starfighter.model.instructions.MoveInstruction;
import ar.edu.unrc.dc.starfighter.model.instructions.SpawnInstruction;
import ar.edu.unrc.dc.starfighter.model.instructions.StatModifierInstruction;
import ar.edu.unrc.dc.starfighter.model.instructions.StatType;

/**
 * Service responsible for processing all enemy actions during Phase 5 of a game turn.
 * Handles both preemptive and regular enemy actions, including movement, firing, spawning, and healing.
 */
public class EnemyActionProcessor {
    
    private final GameState gameState;
    private final List<Tuple<Integer, Integer>> enemyPositions;
    private final StarfighterActionType starfighterAction;

    /**
     * Creates a processor for executing all enemy behaviors during a turn phase.
     *
     * @param gameState the current game state
     * @param enemyPositions positions of all active enemies
     * @param starfighterAction the action chosen by the player this turn
     */
    public EnemyActionProcessor(GameState gameState, List<Tuple<Integer, Integer>> enemyPositions, StarfighterActionType starfighterAction) {
        this.gameState = gameState;
        this.enemyPositions = enemyPositions;
        this.starfighterAction = starfighterAction;
    }

    /**
     * Orchestrates the complete enemy action phase, executing both preemptive and regular actions.
     * Checks for starfighter destruction after each phase.
     *
     * @throws GameRuleException when an enemy action violates game rules
     */
    public void processAllEnemies() {
        // Phase 5.1: Preemptive Actions
        processPreemptiveActions();
        
        // Check if starfighter is destroyed after preemptive actions
        if (isStarfighterDestroyed()) {
            return;
        }
        
        // Phase 5.2: Regular Actions
        processRegularActions();
    }

    /**
     * Processes preemptive actions from all active enemies that react to the player's chosen action.
     * Terminates early if the starfighter is destroyed.
     */
    private void processPreemptiveActions() {
        List<Tuple<Integer, Integer>> positionsToProcess = new ArrayList<>(enemyPositions);
        
        for (Tuple<Integer, Integer> position : positionsToProcess) {
            Entity entity = gameState.getEntityAt(position);
            Enemy enemy = (Enemy) entity;
            
            List<ActionInstruction> instructions = enemy.getPreemptiveActionsInstructions(starfighterAction,gameState, position);
            
            processEnemyInstructions(enemy, position, instructions);
                
            if (isStarfighterDestroyed()) {
                return;
            }
                
            // Mark enemy's turn as ended only if the preemptive action ends the turn
            if (enemy.getPreemptiveAction().endTurn()) {
                enemy.setTurnEnded(true);
            }
            
        }
    }

    /**
     * Processes regular actions for all enemies that did not use preemptive actions or did not end their turn.
     * Includes health regeneration and skips newly spawned enemies.
     */
    private void processRegularActions() {
        List<Tuple<Integer, Integer>> positionsToProcess = new ArrayList<>(enemyPositions);
        
        for (Tuple<Integer, Integer> position : positionsToProcess) {
            Entity entity = gameState.getEntityAt(position);
            Enemy enemy = (Enemy) entity;
                
            // Skip if turn already ended in preemptive phase
            if (enemy.hasTurnEnded()) {
                enemy.setTurnEnded(false); // Reset for next turn
                continue;
            }
                
            // Skip if enemy was just spawned this turn
            if (enemy.isJustSpawned()) {
                enemy.setJustSpawned(false); // Reset for next turn
                continue;
            }
                
            // Regeneration
            int regenAmount = enemy.getHealthRegeneration();
            if (regenAmount > 0) {
                enemy.heal(regenAmount);
            }
            
            // Get regular action instructions
            List<ActionInstruction> instructions = enemy.getRegularActionsInstructions();
            
            processEnemyInstructions(enemy, position, instructions);
            
            if (isStarfighterDestroyed()) {
                return;
            }
                
            // Reset turn ended flag
            enemy.setTurnEnded(false);
        }
    }

    /**
     * Executes all action instructions for a given enemy in sequence.
     *
     * @param enemy the enemy executing actions
     * @param currentPosition the enemy's current position on the board
     * @param instructions ordered list of actions to execute
     */
    private void processEnemyInstructions(Enemy enemy, Tuple<Integer, Integer> currentPosition, List<ActionInstruction> instructions) {
        for (int i = 0; i < instructions.size(); i++) {
            ActionInstruction instruction = instructions.get(i);
            
            switch (instruction.getInstructionType()) {
                case STAT_MODIFIER:
                    processStatModifier(enemy, currentPosition, (StatModifierInstruction) instruction);
                    break;
                case MOVE:
                    Tuple<Integer, Integer> newPosition = processMove(enemy, currentPosition, (MoveInstruction) instruction);
                    if (newPosition == null) {
                        // Enemy escaped off board - processMove already destroyed entity
                        // Stop processing remaining instructions per consigna
                        return;
                    }
                    currentPosition = newPosition;
                    break;
                case FIRE:
                    processFire(enemy, currentPosition, (FireInstruction) instruction);
                    break;
                case SPAWN:
                    processSpawn(enemy, currentPosition, (SpawnInstruction) instruction);
                    break;
                case HEAL:
                    processHeal(enemy, currentPosition, (HealInstruction) instruction);
                    break;
            }
        }
    }

    /**
     * Applies a stat modification to an enemy (armour, max health, regeneration, or current health).
     *
     * @param enemy the target enemy
     * @param position the enemy's position (unused, retained for consistency)
     * @param instruction the stat modification to apply
     */
    private void processStatModifier(Enemy enemy, Tuple<Integer, Integer> position, StatModifierInstruction instruction) {
        StatType statType = instruction.getStatType();
        int amount = instruction.getAmount();
        
        switch (statType) {
            case ARMOUR:
                enemy.increaseArmour(amount);
                break;
            case MAX_HEALTH:
                enemy.increaseMaxHealth(amount);
                break;
            case REGEN:
                enemy.increaseRegen(amount);
                break;
            case CURRENT_HEALTH:
                enemy.heal(amount);
                break;
            default:
                break;
        }
    }

    /**
     * Moves an enemy according to movement directions, detecting collisions and board boundaries.
     *
     * @param enemy the enemy to move
     * @param currentPosition starting position of the enemy
     * @param moveInstruction ordered directions for movement
     * @return the final position after movement, or null if the enemy escaped the board
     */
    private Tuple<Integer, Integer> processMove(Enemy enemy, Tuple<Integer, Integer> currentPosition, MoveInstruction moveInstruction) {
        for (Tuple<Integer, Integer> direction : moveInstruction.getDirections()) {
            Tuple<Integer, Integer> newPosition = new Tuple<>(
                currentPosition.getFirst() + direction.getFirst(),
                currentPosition.getSecond() + direction.getSecond()
            );

            if (!gameState.isValidPosition(newPosition)) {
                gameState.destroyEntityAt(currentPosition);
                return null; // Enemy escaped
            }

            Entity targetEntity = gameState.getEntityAt(newPosition);
            
            // Check if blocked by another enemy
            if (targetEntity != null && targetEntity.getEntityType() == EntityType.ENEMY) {
                // Stop 1 space before the blocking enemy
                break;
            }
            CollisionManager.solveCollision(enemy, targetEntity);
            
            // Check and remove destroyed target entity first
            if (targetEntity != null && targetEntity.isDestroyed()) {
                gameState.destroyEntityAt(newPosition);
            }
            
            if (enemy.isDestroyed()) {
                gameState.destroyEntityAt(currentPosition);
                return null;
            }

            gameState.moveEntity(currentPosition, newPosition);
            currentPosition = newPosition;
        }
        
        return currentPosition;
    }

    /**
     * Fires projectiles in specified directions with collision handling.
     *
     * @param enemy the enemy firing
     * @param currentPosition the firing position
     * @param fireInstruction contains directions and projectiles to fire
     */
    private void processFire(Enemy enemy, Tuple<Integer, Integer> currentPosition, FireInstruction fireInstruction) {
        List<Tuple<Integer, Integer>> directions = fireInstruction.getDirections();
        List<Projectile> projectiles = fireInstruction.getProjectiles();
        
        for (int i = 0; i < directions.size() && i < projectiles.size(); i++) {
            Tuple<Integer, Integer> direction = directions.get(i);
            Projectile projectile = projectiles.get(i);
            
            Tuple<Integer, Integer> spawnPosition = new Tuple<>(
                currentPosition.getFirst() + direction.getFirst(),
                currentPosition.getSecond() + direction.getSecond()
            );
            
            if (gameState.isValidPosition(spawnPosition)) {
                Entity entityAtSpawn = gameState.getEntityAt(spawnPosition);
                
                if (entityAtSpawn == null) {
                    gameState.addEnemyProjectile(projectile, spawnPosition);
                } else {
                    // Collision on spawn
                    CollisionManager.solveCollision(projectile, entityAtSpawn);
                    
                    if (entityAtSpawn.isDestroyed()) {
                        gameState.destroyEntityAt(spawnPosition);
                    }
                    
                    if (!projectile.isDestroyed()) {
                        gameState.addEnemyProjectile(projectile, spawnPosition);
                    }
                }
            }
            // If spawn position is out of bounds, projectile gets an ID but is not tracked
        }
    }

    /**
     * Spawns new enemies at relative positions with collision handling.
     * Does not spawn enemies where another enemy already occupies the position.
     *
     * @param enemy the enemy performing the spawn
     * @param currentPosition the spawn reference position
     * @param spawnInstruction contains spawn locations and enemy factories
     */
    private void processSpawn(Enemy enemy, Tuple<Integer, Integer> currentPosition, SpawnInstruction spawnInstruction) {
        List<Tuple<Integer, Integer>> spawnPositions = spawnInstruction.getSpawnPositions();
        List<Factory<Enemy>> enemyFactories = spawnInstruction.getEnemyFactories();
        
        for (int i = 0; i < spawnPositions.size() && i < enemyFactories.size(); i++) {
            Tuple<Integer, Integer> relativePosition = spawnPositions.get(i);
            Factory<Enemy> enemyFactory = enemyFactories.get(i);
            
            Tuple<Integer, Integer> spawnPosition = new Tuple<>(
                currentPosition.getFirst() + relativePosition.getFirst(),
                currentPosition.getSecond() + relativePosition.getSecond()
            );
            
            Enemy newEnemy = enemyFactory.create();
            
            if (gameState.isValidPosition(spawnPosition)) {
                
                Entity entityAtSpawn = gameState.getEntityAt(spawnPosition);
                
                // Don't spawn if another enemy occupies the position
                if (entityAtSpawn == null || entityAtSpawn.getEntityType() != EntityType.ENEMY) {
                    if (entityAtSpawn != null) {
                        // Collision on spawn
                        CollisionManager.solveCollision(newEnemy, entityAtSpawn);
                        
                        if (entityAtSpawn.isDestroyed()) {
                            gameState.destroyEntityAt(spawnPosition);
                        }
                    }
                    
                    if (!newEnemy.isDestroyed()) {
                        newEnemy.setJustSpawned(true);
                        gameState.addEnemy(newEnemy, spawnPosition);
                    }
                }
            }
            
        }
    }

    /**
     * Heals allied enemies within a vision range.
     *
     * @param enemy the enemy performing the heal action
     * @param currentPosition the center of the healing area
     * @param healInstruction contains heal amount and vision range
     */
    private void processHeal(Enemy enemy, Tuple<Integer, Integer> currentPosition, HealInstruction healInstruction) {
        int healAmount = healInstruction.getHealAmount();
        int visionRange = healInstruction.getVisionRange();
        
        // Find all enemies within vision range
        List<Tuple<Integer, Integer>> allEnemyPositions = gameState.getEnemyPositions();
        
        for (Tuple<Integer, Integer> otherPosition : allEnemyPositions) {
            int distance = Math.abs(currentPosition.getFirst() - otherPosition.getFirst()) +
                          Math.abs(currentPosition.getSecond() - otherPosition.getSecond());
            
            if (distance <= visionRange) {
                Entity entity = gameState.getEntityAt(otherPosition);
                if (entity != null && entity.getEntityType() == EntityType.ENEMY) {
                    Enemy ally = (Enemy) entity;
                    ally.heal(healAmount);
                }
            }
        }
    }

    /**
     * Checks if the starfighter has been destroyed.
     *
     * @return true if the starfighter exists and is in a destroyed state
     */
    private boolean isStarfighterDestroyed() {
        Starfighter starfighter = gameState.getStarfighter();
        return starfighter != null && starfighter.isDestroyed();
    }

}
