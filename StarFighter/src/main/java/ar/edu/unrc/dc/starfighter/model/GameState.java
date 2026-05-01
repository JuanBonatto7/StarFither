package ar.edu.unrc.dc.starfighter.model;

import java.util.LinkedList;
import java.util.List;

import ar.edu.unrc.dc.starfighter.model.entities.Entity;
import ar.edu.unrc.dc.starfighter.model.entities.EntityType;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.Enemy;
import ar.edu.unrc.dc.starfighter.model.entities.projectiles.Projectile;
import ar.edu.unrc.dc.starfighter.model.entities.starfighter.Starfighter;
import ar.edu.unrc.dc.starfighter.model.entities.starfighter.moveBehaviors.StarfighterMoveBehavior;
import ar.edu.unrc.dc.starfighter.model.entities.starfighter.moveBehaviors.VerticalBeforeHorizontalMove;
import ar.edu.unrc.dc.starfighter.model.equipment.armours.Armour;
import ar.edu.unrc.dc.starfighter.model.equipment.engines.Engine;
import ar.edu.unrc.dc.starfighter.model.equipment.weapons.StarfighterWeapon;
import ar.edu.unrc.dc.starfighter.model.powers.Power;

/**
 * Represents the runtime state of an active game session.
 * Created fully initialized when game starts ("start" command) and updated throughout gameplay.
 * Manages Starfighter instance, game board, entity positions, level/round progression, and action history.
 */
public class GameState {
    private final Starfighter starfighter;
    private final Board board;

    
    private Tuple<Integer, Integer> starfighterPosition;
    private Tuple<Integer, Integer> spawnPosition;
    private final List<Tuple<Integer, Integer>> enemyPositions;
    private final List<Tuple<Integer, Integer>> friendlyProjectilePositions;
    private final List<Tuple<Integer, Integer>> enemyProjectilePositions;
    private int level = 0;
    private int round = 0;
    
    private StarfighterActionType lastStarfighterAction;

    /**
     * Constructs a fully initialized GameState with selected equipment and board dimensions.
     * Creates Starfighter with specified weapon, armour, engine, and power at spawn position.
     * Initializes empty board and position tracking lists.
     * 
     * @param weapon Selected weapon for Starfighter
     * @param armour Selected armour for Starfighter
     * @param engine Selected engine for Starfighter
     * @param power Selected special power for Starfighter
     * @param boardRows Number of rows for game board
     * @param boardCols Number of columns for game board
     */
    public GameState(StarfighterWeapon weapon, Armour armour, Engine engine, Power power, 
                     int boardRows, int boardCols) {
        // Create movement behavior for Starfighter
        StarfighterMoveBehavior moveBehavior = new VerticalBeforeHorizontalMove();
        
        // Create Starfighter with selected equipment
        this.starfighter = new Starfighter(weapon, armour, engine, power, moveBehavior);
        
        // Create game board with specified dimensions
        this.board = new Board(boardRows, boardCols);
        
        // Calculate initial spawn position at center top of board
        this.spawnPosition = new Tuple<>(boardRows / 2, 0);
        this.starfighterPosition = spawnPosition;
        
        // Place Starfighter on the board at spawn position
        board.setEntityAt(starfighterPosition, starfighter);
        
        // Initialize position tracking lists
        this.enemyPositions = new LinkedList<>();
        this.friendlyProjectilePositions = new LinkedList<>();
        this.enemyProjectilePositions = new LinkedList<>();
    }

    

    /**
     * Constructs a minimal GameState for testing purposes without a Starfighter.
     * Used for testing projectile behavior or board mechanics in isolation.
     * @param board Pre-configured board for testing
     */
    public GameState(Board board) {
        this.board = board;
        this.starfighter = null;
        this.spawnPosition = new Tuple<>(0, 0);
        this.starfighterPosition = null;
        this.enemyPositions = new LinkedList<>();
        this.friendlyProjectilePositions = new LinkedList<>();
        this.enemyProjectilePositions = new LinkedList<>();
        this.lastStarfighterAction = StarfighterActionType.PASS;
    }

    /**
     * Retrieves the game board instance.
     * @return The Board object managing entity positions
     */
    public Board getBoard() {
        return board;
    }

    public Starfighter getStarfighter() {
        return starfighter;
    }

    public StarfighterActionType getLastStarfighterAction() {
        return lastStarfighterAction;
    }

    public void setLastStarfighterAction(StarfighterActionType action) {
        this.lastStarfighterAction = action;
    }

    public Tuple<Integer, Integer> getStarfighterPosition() {
        return starfighterPosition;
    }

    public Tuple<Integer, Integer> getSpawnPosition() {
        return spawnPosition;
    }

    public void setSpawnPosition(Tuple<Integer, Integer> position) {
        this.spawnPosition = position;
    }

    public void updateStarfighterPosition(Tuple<Integer, Integer> newPosition) {
        this.starfighterPosition = newPosition;
    }

    public List<Tuple<Integer, Integer>> getEnemyPositions() {
        return enemyPositions;
    }

    public List<Tuple<Integer, Integer>> getFriendlyProjectilePositions() {
        return friendlyProjectilePositions;
    }

    public List<Tuple<Integer, Integer>> getEnemyProjectilePositions() {
        return enemyProjectilePositions;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getRound() {
        return round;
    }

    public void setRound(int round) {
        this.round = round;
    }

    /**
     * Moves an entity from one position to another on the board and updates position tracking lists.
     */
    /**
     * Moves an entity from one position to another and updates tracking lists.
     * @param from Source position on the board
     * @param to Destination position on the board
     */
    public void moveEntity(Tuple<Integer, Integer> from, Tuple<Integer, Integer> to) {
        Entity entity = board.getEntityAt(from);
        board.setEntityAt(from, null);
        board.setEntityAt(to, entity);
        
        // Update position tracking lists while maintaining creation order
        // Only update if the entity type matches the list
        if (entity != null) {
            EntityType entityType = entity.getEntityType();
            
            if (entityType == EntityType.PROJECTILE) {
                int index = friendlyProjectilePositions.indexOf(from);
                if (index != -1) {
                    friendlyProjectilePositions.set(index, to);
                } else {
                    index = enemyProjectilePositions.indexOf(from);
                    if (index != -1) {
                        enemyProjectilePositions.set(index, to);
                    }
                }
            } else if (entityType == EntityType.ENEMY) {
                int index = enemyPositions.indexOf(from);
                if (index != -1) {
                    enemyPositions.set(index, to);
                }
            }
            // Starfighter position is tracked separately, not in these lists
        }
    }

    /**
     * Adds an enemy to the game at the specified position.
     * @param enemy The Enemy entity to add
     * @param position The position on the board where enemy will be placed
     */
    public void addEnemy(Enemy enemy, Tuple<Integer, Integer> position) {
        board.setEntityAt(position, enemy);
        enemyPositions.add(position);
    }

    /**
     * Adds a friendly projectile to the game at the specified position.
     * @param projectile The Projectile fired by Starfighter
     * @param position The position on the board where projectile will be placed
     */
    public void addFriendlyProjectile(Projectile projectile, Tuple<Integer, Integer> position) {
        board.setEntityAt(position, projectile);
        friendlyProjectilePositions.add(position);
    }

    /**
     * Adds an enemy projectile to the game at the specified position.
     * @param projectile The Projectile fired by an enemy
     * @param position The position on the board where projectile will be placed
     */
    public void addEnemyProjectile(Projectile projectile, Tuple<Integer, Integer> position) {
        board.setEntityAt(position, projectile);
        enemyProjectilePositions.add(position);
    }

    public Entity getEntityAt(Tuple<Integer, Integer> position) {
        return board.getEntityAt(position);
    }
    
    public void setEntityAt(Tuple<Integer, Integer> position, Entity entity) {
        board.setEntityAt(position, entity);
    }
    
    public boolean isValidPosition(Tuple<Integer, Integer> position) {
        return board.isValidPosition(position);
    }
    
    public int getBoardColumns() {
        return board.getColumns();
    }
    
    /**
     * Destroys an entity at a position and cleans up position tracking lists.
     * Starfighter is not removed from board to maintain visual indicator of death position.
     * @param position The board coordinates of the entity to destroy
     */
    public void destroyEntityAt(Tuple<Integer, Integer> position) {
        Entity entity = board.getEntityAt(position);
        
        // Don't remove Starfighter from board when destroyed - keep it to show X
        if (entity != null && entity.getEntityType() != EntityType.STARFIGHTER) {
            board.removeEntityAt(position);
        }
        
        enemyPositions.remove(position);
        friendlyProjectilePositions.remove(position);
        enemyProjectilePositions.remove(position);
        // Don't set starfighterPosition to null - keep the death position
    }

    /**
     * Advances the game to the next round.
     * When a level completes 5 rounds, automatically advances to next level.
     */
    public void advanceToNextRound() {
        round++;
        if (round >= 5) {
            round = 0;
            level++;
        }
    }
}
