package ar.edu.unrc.dc.stepdefinitions.parser;

import java.util.HashMap;
import java.util.Map;

import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.GameState;
import ar.edu.unrc.dc.starfighter.model.GameStateType;
import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.Enemy;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.EnemyRegistry;
import ar.edu.unrc.dc.starfighter.model.entities.starfighter.Starfighter;
import ar.edu.unrc.dc.starfighter.model.factories.Factory;
import ar.edu.unrc.dc.starfighter.model.factories.idGenerators.IncreasingIdGeneratorSingleton;

/**
 * Parser for board state strings in Cucumber tests.
 * Converts board representation strings into GameModel objects with entities.
 * 
 * Uses EnemyRegistry for flexible enemy creation - adding new enemy types
 * only requires registering them in EnemyRegistry and updating the symbol mapping.
 */
public class BoardParser {
    
    // Board symbols - constants for clarity
    private static final String EMPTY_CELL = "_";
    private static final String STARFIGHTER = "S";
    private static final String FRIENDLY_PROJECTILE = "*";
    private static final String ENEMY_PROJECTILE = "<";
    private static final String DESTROYED_STARFIGHTER = "X";
    
    private final EnemyRegistry enemyRegistry;
    private final Map<String, String> symbolToEnemyKey;
    
    public BoardParser() {
        this.enemyRegistry = new EnemyRegistry(IncreasingIdGeneratorSingleton.getInstance());
        this.symbolToEnemyKey = initializeSymbolMapping();
    }
    
    /**
     * Initialize the mapping between board symbols and enemy registry keys.
     * To add a new enemy type, register it in EnemyRegistry and add the mapping here.
     */
    private Map<String, String> initializeSymbolMapping() {
        Map<String, String> mapping = new HashMap<>();
        mapping.put("G", "grunt");
        mapping.put("F", "fighter");
        mapping.put("C", "carrier");
        mapping.put("I", "interceptor");
        mapping.put("P", "pylon");
        return mapping;
    }

    /**
     * Parses a board state string and creates a GameModel with all entities.
     * 
     * Symbol mapping:
     * _ : Empty cell
     * G : Grunt enemy
     * F : Fighter enemy
     * C : Carrier enemy
     * I : Interceptor enemy
     * P : Pylon enemy
     * S : Starfighter with default equipment
     * * : Friendly projectile (created separately)
     * < : Enemy projectile (created separately)
     * X : Destroyed starfighter marker
     * 
     * @param boardString The string representation of the board state
     * @return A GameModel object with parsed entities
     */
    public GameModel parse(String boardString) {
        // Parse the board string
        String[] lines = boardString.trim().split("\n");
        int rows = lines.length;
        int cols = lines[0].split(" ").length;

        // Check if board contains a Starfighter
        boolean hasStarfighter = boardString.contains("S");

        // Create GameModel
        GameModel gameModel = new GameModel();
        gameModel.setBoardDimensions(rows, cols);
        gameModel.setState(GameStateType.IN_GAME);
        
        // Initialize GameState: with or without Starfighter
        if (hasStarfighter) {
            gameModel.startGame();  // Creates Starfighter with default equipment
        } else {
            gameModel.createEmptyGameState();  // Creates empty board 
        }
        
        // Parse each position and create entities
        for (int i = 0; i < rows; i++) {
            String[] cells = lines[i].trim().split(" ");
            for (int j = 0; j < cols; j++) {
                Tuple<Integer, Integer> position = new Tuple<>(i, j);
                String symbol = cells[j];
                
                createEntityForSymbol(gameModel, position, symbol);
            }
        }
        
        return gameModel;
    }

    /**
     * Creates the appropriate entity for a given symbol and places it on the board.
     * Uses EnemyRegistry for enemy creation to support easy extensibility.
     * 
     * @param gameModel The game model to place the entity in
     * @param position The position to place the entity at
     * @param symbol The symbol representing the entity type
     */
    private void createEntityForSymbol(GameModel gameModel, Tuple<Integer, Integer> position, String symbol) {
        if (EMPTY_CELL.equals(symbol) || DESTROYED_STARFIGHTER.equals(symbol)) {
            // Empty cells and destroyed markers - no action needed
            return;
        }
        
        if (STARFIGHTER.equals(symbol)) {
            relocateStarfighter(gameModel, position);
            return;
        }
        
        if (FRIENDLY_PROJECTILE.equals(symbol) || ENEMY_PROJECTILE.equals(symbol)) {
            // Projectiles are visual markers only - created separately via step definitions
            return;
        }
        
        // Handle enemy symbols
        if (symbolToEnemyKey.containsKey(symbol)) {
            createEnemy(gameModel, position, symbol);
        } else {
            throw new IllegalArgumentException("Unknown board symbol: " + symbol);
        }
    }

    /**
     * Creates an enemy using the EnemyRegistry based on the symbol.
     * This method delegates enemy creation to the registry, making it easy
     * to add new enemy types without modifying the parser.
     * 
     * @param gameModel The game model to add the enemy to
     * @param position The position to place the enemy at
     * @param symbol The symbol representing the enemy type
     */
    private void createEnemy(GameModel gameModel, Tuple<Integer, Integer> position, String symbol) {
        String enemyKey = symbolToEnemyKey.get(symbol);
        Factory<Enemy> enemyFactory = enemyRegistry.get(enemyKey);
        
        if (enemyFactory != null) {
            Enemy enemy = enemyFactory.create();
            gameModel.getGameState().addEnemy(enemy, position);
        } else {
            throw new IllegalStateException("Enemy factory not found for key: " + enemyKey);
        }
    }

    /**
     * Relocates the Starfighter to the specified position.
     * Note: Starfighter is already created by startGame(), this only moves it.
     * 
     * @param gameModel The game model containing the Starfighter
     * @param position The new position for the Starfighter
     */
    private void relocateStarfighter(GameModel gameModel, Tuple<Integer, Integer> position) {
        GameState gameState = gameModel.getGameState();
        Starfighter starfighter = gameState.getStarfighter();
        
        if (starfighter == null) {
            return;
        }
        
        // Remove from original spawn position
        Tuple<Integer, Integer> oldPosition = gameState.getStarfighterPosition();
        if (oldPosition != null) {
            gameState.setEntityAt(oldPosition, null);
        }
        
        // Place at new position
        gameState.updateStarfighterPosition(position);
        gameState.setEntityAt(position, starfighter);
    }
}
