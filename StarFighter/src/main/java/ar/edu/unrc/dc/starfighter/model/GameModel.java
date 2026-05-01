package ar.edu.unrc.dc.starfighter.model;

import java.util.Collection;

import ar.edu.unrc.dc.starfighter.model.equipment.armours.Armour;
import ar.edu.unrc.dc.starfighter.model.equipment.engines.Engine;
import ar.edu.unrc.dc.starfighter.model.equipment.weapons.StarfighterWeapon;
import ar.edu.unrc.dc.starfighter.model.factories.EquipmentFactory;
import ar.edu.unrc.dc.starfighter.model.powers.Power;

/**
 * Main game model following MVC pattern.
 * Manages complete game lifecycle: NOT_STARTED → SETUP → IN_GAME → GAME_OVER
 * 
 * Responsibilities:
 * - Contains GameRegistry with all available options
 * - Manages setup state (player selections)
 * - Creates and contains GameState when game starts
 * - Delegates game operations to GameState when IN_GAME
 */
public class GameModel {
    private final GameRegistry registry;
    private GameStateType state;
    private GameState gameState;  // null hasta que se ejecuta "start"
    
    // Configuración de setup
    private int boardRows = 10;
    private int boardCols = 30;
    private int selectedWeaponIndex = 1;
    private int selectedArmourIndex = 1;
    private int selectedEngineIndex = 1;
    private int selectedPowerIndex = 1;

    public GameModel() {
        this.registry = new GameRegistry();
        this.state = GameStateType.NOT_STARTED;
        this.gameState = null;
    }

    // ===== GESTIÓN DE ESTADO =====
    
    public GameStateType getState() {
        return state;
    }

    public void setState(GameStateType state) {
        this.state = state;
    }

    public boolean isInGame() {
        return state == GameStateType.IN_GAME && gameState != null;
    }

    // ===== SETUP CONFIGURATION =====
    
    public int getBoardRows() {
        return boardRows;
    }

    public int getBoardCols() {
        return boardCols;
    }

    public void setBoardDimensions(int rows, int cols) {
        this.boardRows = rows;
        this.boardCols = cols;
    }

    public int getSelectedWeaponIndex() {
        return selectedWeaponIndex;
    }

    public void setSelectedWeaponIndex(int index) {
        this.selectedWeaponIndex = index;
    }

    public int getSelectedArmourIndex() {
        return selectedArmourIndex;
    }

    public void setSelectedArmourIndex(int index) {
        this.selectedArmourIndex = index;
    }

    public int getSelectedEngineIndex() {
        return selectedEngineIndex;
    }

    public void setSelectedEngineIndex(int index) {
        this.selectedEngineIndex = index;
    }

    public int getSelectedPowerIndex() {
        return selectedPowerIndex;
    }

    public void setSelectedPowerIndex(int index) {
        this.selectedPowerIndex = index;
    }

    // ===== GAME REGISTRY ACCESS =====

    public GameRegistry getRegistry() {
        return registry;
    }

    public Collection<String> getAvailableWeapons() {
        return registry.getAvailableWeapons();
    }
    
    public Collection<String> getAvailableArmours() {
        return registry.getAvailableArmours();
    }
    
    public Collection<String> getAvailableEngines() {
        return registry.getAvailableEngines();
    }
    
    public Collection<String> getAvailablePowers() {
        return registry.getAvailablePowers();
    }
    
    public String getWeaponName(String key) {
        EquipmentFactory<StarfighterWeapon> factory = registry.getWeaponFactory(key);
        if (factory != null) {
            return factory.getProductName();
        } else {
            return "Unknown";
        }
    }
    
    public String getArmourName(String key) {
        EquipmentFactory<Armour> factory = registry.getArmourFactory(key);
        if (factory != null) {
            return factory.getProductName();
        } else {
            return "Unknown";
        }
    }
    
    public String getEngineName(String key) {
        EquipmentFactory<Engine> factory = registry.getEngineFactory(key);
        if (factory != null) {
            return factory.getProductName();
        } else {
            return "Unknown";
        }
    }
    
    public String getPowerName(String key) {
        Power power = registry.getPower(key);

        if(power == null){
            return "Unknown";
        }else{
            return power.getName();
        }
    }
    
    public String getPowerDescription(String key) {
        Power power = registry.getPower(key);
        if (power != null) {
            return power.getDescription();
        } else {
            return "";
        }
    }
    
    public String getWeaponStats(String key) {
        EquipmentFactory<StarfighterWeapon> factory = registry.getWeaponFactory(key);
        if (factory != null) {
            return factory.getProductDescription();
        } else {
            return "";
        }
    }
    
    public String getArmourStats(String key) {
        EquipmentFactory<Armour> factory = registry.getArmourFactory(key);
        if (factory != null) {
            return factory.getProductDescription();
        } else {
            return "";
        }
    }
    
    public String getEngineStats(String key) {
        EquipmentFactory<Engine> factory = registry.getEngineFactory(key);
        if (factory != null) {
            return factory.getProductDescription();
        } else {
            return "";
        }
    }
    
    public String getSelectedWeaponName() {
        return getWeaponName(String.valueOf(selectedWeaponIndex));
    }
    
    public String getSelectedArmourName() {
        return getArmourName(String.valueOf(selectedArmourIndex));
    }
    
    public String getSelectedEngineName() {
        return getEngineName(String.valueOf(selectedEngineIndex));
    }
    
    public String getSelectedPowerName() {
        return getPowerName(String.valueOf(selectedPowerIndex));
    }

    public boolean hasWeapon(String key) {
        return registry.hasWeapon(key);
    }

    public boolean hasArmour(String key) {
        return registry.hasArmour(key);
    }

    public boolean hasEngine(String key) {
        return registry.hasEngine(key);
    }

    public boolean hasPower(String key) {
        return registry.hasPower(key);
    }

    // ===== GAME INITIALIZATION =====

    /**
     * Starts the game by creating a fully initialized GameState with selected equipment.
     * Should only be called when state is SETUP_SUMMARY.
     */
    public void startGame() {
        // Obtener equipamiento del registry
        StarfighterWeapon weapon = registry.getWeaponFactory(String.valueOf(selectedWeaponIndex)).create();
        Armour armour = registry.getArmourFactory(String.valueOf(selectedArmourIndex)).create();
        Engine engine = registry.getEngineFactory(String.valueOf(selectedEngineIndex)).create();
        Power power = registry.getPower(String.valueOf(selectedPowerIndex));
        
        // Crear GameState completamente inicializado
        this.gameState = new GameState(weapon, armour, engine, power, boardRows, boardCols);
    }

    /**
     * Creates an empty GameState for testing purposes without Starfighter.
     * Used in tests that only need projectiles or enemies.
     */
    public void createEmptyGameState() {
        Board board = new Board(boardRows, boardCols);
        this.gameState = new GameState(board);
    }

    // ===== GAME STATE ACCESS =====

    /**
     * Gets the current GameState of the running game.
     * Classes that modify game state (Commands, Powers) should use this method
     * to access GameState directly.
     * 
     * @return GameState if game is running, null if not yet started
     */
    public GameState getGameState() {
        return gameState;
    }
}
