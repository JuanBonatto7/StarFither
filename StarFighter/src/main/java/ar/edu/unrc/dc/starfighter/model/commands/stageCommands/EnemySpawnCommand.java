package ar.edu.unrc.dc.starfighter.model.commands.stageCommands;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import ar.edu.unrc.dc.starfighter.model.Board;
import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.GameState;
import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.commands.Command;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.Enemy;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.EnemyDifficultyType;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.EnemyRegistry;
import ar.edu.unrc.dc.starfighter.model.exceptions.GameRuleException;
import ar.edu.unrc.dc.starfighter.model.factories.Factory;
import ar.edu.unrc.dc.starfighter.model.factories.idGenerators.IncreasingIdGeneratorSingleton;

/**
 * Stage command responsible for random enemy spawning during Phase 7 of each turn.
 * Spawn probability and enemy type depend on the current game level.
 */
public class EnemySpawnCommand extends Command {
    private final Random random;
    private EnemyRegistry enemyRegistry;

    /**
     * Creates a spawn command for production use with unseeded randomness.
     *
     * @param model the game model
     */
    public EnemySpawnCommand(GameModel model) {
        this(model, new Random(), createDefaultRegistry());
    }

    /**
     * Creates a spawn command for testing with injectable Random and enemy registry.
     *
     * @param model the game model
     * @param random the randomness generator (can use fixed seed for deterministic tests)
     * @param enemyRegistry the registry of available enemy types
     */
    public EnemySpawnCommand(GameModel model, Random random, EnemyRegistry enemyRegistry) {
        super(model);
        this.random = random;
        this.enemyRegistry = enemyRegistry;
    }

    /**
     * Creates the default enemy registry for production gameplay.
     *
     * @return a new EnemyRegistry with the global ID generator
     */
    private static EnemyRegistry createDefaultRegistry() {
        return new EnemyRegistry(IncreasingIdGeneratorSingleton.getInstance());
    }
    
    @Override
    public void execute() throws GameRuleException {
        GameState gameState = model.getGameState();
        int level = gameState.getLevel();
        
        // Calculate the number of enemies that will appear based on the level (0 to maxEnemies)
        int maxEnemies = Math.min(10, level + 1);
        int enemiesToSpawn = random.nextInt(maxEnemies + 1);
        
        for (int i = 0; i < enemiesToSpawn; i++) {
            Tuple<Integer, Integer> spawnPosition = findFreePositionOnRightSide(gameState.getBoard());
            
            if (spawnPosition == null) {
                break;
            }
            
            Enemy enemy = createEnemyBasedOnLevel(level);
            
            gameState.getBoard().setEntityAt(spawnPosition, enemy);
            gameState.getEnemyPositions().add(spawnPosition);
        }
    }

    /**
     * Searches for an available spawn position on the rightmost board column.
     * Checks rows in random order without repetition.
     *
     * @param board the game board
     * @return a free position on the right edge, or null if all positions are occupied
     */
    private Tuple<Integer, Integer> findFreePositionOnRightSide(Board board) {
        int rightColumn = board.getColumns() - 1;
        
        // Create a list of all rows and shuffle them randomly
        List<Integer> rows = new ArrayList<>();
        for (int i = 0; i < board.getRows(); i++) {
            rows.add(i);
        }
        Collections.shuffle(rows, random);
        
        // Go through the rows in random order
        for (int row : rows) {
            Tuple<Integer, Integer> position = new Tuple<>(row, rightColumn);
            
            if (board.getEntityAt(position) == null) {
                return position;
            }
        }
        
        return null;
    }

    /**
     * Creates an enemy appropriate for the current game level.
     * Enemy difficulty distribution adjusts based on level progression.
     *
     * @param level the current game level
     * @return a new enemy instance from the registry
     */
    private Enemy createEnemyBasedOnLevel(int level) {
        // Build a pool of factories with their probabilities according to level
        List<Factory<Enemy>> pool = new ArrayList<>();
        
        // Level 0-5: Mostly easy (75%), some medium (25%)
        if (level < 5) {
            addFactories(pool, enemyRegistry.getByDifficulty(EnemyDifficultyType.EASY), 75);
            addFactories(pool, enemyRegistry.getByDifficulty(EnemyDifficultyType.MEDIUM), 25);
        }
        // Level 5-10: Balance (easy 40%, medium 35%, difficult 25%)
        else if (level < 10) {
            addFactories(pool, enemyRegistry.getByDifficulty(EnemyDifficultyType.EASY), 40);
            addFactories(pool, enemyRegistry.getByDifficulty(EnemyDifficultyType.MEDIUM), 35);
            addFactories(pool, enemyRegistry.getByDifficulty(EnemyDifficultyType.HARD), 25);
        }
        // Level 10-20: More difficult (easy 25%, medium 35%, difficult 40%)
        else if (level < 20) {
            addFactories(pool, enemyRegistry.getByDifficulty(EnemyDifficultyType.EASY), 25);
            addFactories(pool, enemyRegistry.getByDifficulty(EnemyDifficultyType.MEDIUM), 35);
            addFactories(pool, enemyRegistry.getByDifficulty(EnemyDifficultyType.HARD), 40);
        }
        // Level 20+: Maximum difficulty (easy 15%, medium 30%, hard 55%)
        else {
            addFactories(pool, enemyRegistry.getByDifficulty(EnemyDifficultyType.EASY), 15);
            addFactories(pool, enemyRegistry.getByDifficulty(EnemyDifficultyType.MEDIUM), 30);
            addFactories(pool, enemyRegistry.getByDifficulty(EnemyDifficultyType.HARD), 55);
        }
        
        // Select a random factory from the pool and create the enemy
        Factory<Enemy> selectedFactory = pool.get(random.nextInt(pool.size()));
        return selectedFactory.create();
    }

    /**
     * Adds factories to the pool with specified weight representing spawn probability.
     * For example, weight=70 adds the factory 70 times to increase selection likelihood.
     *
     * @param pool the factory selection pool
     * @param factories the factories to add
     * @param weight the number of copies to add (probability multiplier)
     */
    private void addFactories(List<Factory<Enemy>> pool, List<Factory<Enemy>> factories, int weight) {
        for (Factory<Enemy> factory : factories) {
            for (int i = 0; i < weight; i++) {
                pool.add(factory);
            }
        }
    }


}
