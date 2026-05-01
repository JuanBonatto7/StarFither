package ar.edu.unrc.dc.starfighter.view;

import java.util.Scanner;

import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.GameState;
import ar.edu.unrc.dc.starfighter.model.GameStateType;
import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.entities.Entity;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.Enemy;
import ar.edu.unrc.dc.starfighter.model.entities.projectiles.Projectile;
import ar.edu.unrc.dc.starfighter.model.entities.starfighter.Starfighter;

/**
 * Console-based view implementation for displaying game state and accepting user commands.
 * Renders different screens based on current game state: setup phases, active gameplay, and game over.
 */
public class ConsoleView implements View {
    private final Scanner scanner;
    
    /**
     * Default constructor for production use.
     * Creates a Scanner that reads from standard input.
     */
    public ConsoleView() {
        this.scanner = new Scanner(System.in);
    }
    
    /**
     * Constructor for testing purposes.
     * Allows injection of a Scanner with simulated input.
     * 
     * @param scanner Scanner instance to use for input
     */
    public ConsoleView(Scanner scanner) {
        this.scanner = scanner;
    }

    @Override
    public void printMessage(String message) {
        System.out.println(message);
    }

    @Override
    public void render(GameModel model) {
        GameStateType state = model.getState();
        
        System.out.println("\n" + "=".repeat(50));
        
        switch (state) {
            case NOT_STARTED:
                renderNotStarted();
                break;
            case SETUP_WEAPON:
                renderSetupWeapon(model);
                break;
            case SETUP_ARMOUR:
                renderSetupArmour(model);
                break;
            case SETUP_ENGINE:
                renderSetupEngine(model);
                break;
            case SETUP_POWER:
                renderSetupPower(model);
                break;
            case SETUP_SUMMARY:
                renderSetupSummary(model);
                break;
            case IN_GAME:
                renderInGame(model);
                break;
            case GAME_OVER:
                renderGameOver(model);
                break;
        }
        
        System.out.println("=".repeat(50));
    }

    @Override
    public void showError(String message) {
        System.err.println("ERROR: " + message);
    }
    
    @Override
    public String getUserInput() {
        printMessage("\nEnter command:");
        return scanner.nextLine().trim();
    }

    /** Displays initial menu with play command instructions. */
    private void renderNotStarted() {
        System.out.println("STARFIGHTER");
        System.out.println("\nCommands:");
        System.out.println("  play [rows] [cols] - Start game setup (default: 10 30)");
    }

    /** Displays weapon selection setup screen with available options. */
    private void renderSetupWeapon(GameModel model) {
        System.out.println("SETUP - Weapon Selection (1/4)");
        System.out.println("\nAvailable weapons:");
        for (String key : model.getAvailableWeapons()) {
            System.out.println("  " + key + ". " + model.getWeaponName(key));
            System.out.println("     " + model.getWeaponStats(key));
        }
        System.out.println("\nCommands:");
        System.out.println("  setupSelect <1-5> - Select weapon");
        System.out.println("  setupNext [n]     - Advance n steps (default: 1)");
        System.out.println("  abort             - Cancel setup");
    }

    /** Displays armour selection setup screen with available options. */
    private void renderSetupArmour(GameModel model) {
        System.out.println("SETUP - Armour Selection (2/4)");
        System.out.println("\nAvailable armour:");
        for (String key : model.getAvailableArmours()) {
            System.out.println("  " + key + ". " + model.getArmourName(key));
            System.out.println("     " + model.getArmourStats(key));
        }
        System.out.println("\nCommands:");
        System.out.println("  setupSelect <1-4> - Select armour");
        System.out.println("  setupNext [n]     - Advance n steps (default: 1)");
        System.out.println("  setupBack [n]     - Go back n steps (default: 1)");
        System.out.println("  abort             - Cancel setup");
    }

    /** Displays engine selection setup screen with available options. */
    private void renderSetupEngine(GameModel model) {
        System.out.println("SETUP - Engine Selection (3/4)");
        System.out.println("\nAvailable engines:");
        for (String key : model.getAvailableEngines()) {
            System.out.println("  " + key + ". " + model.getEngineName(key));
            System.out.println("     " + model.getEngineStats(key));
        }
        System.out.println("\nCommands:");
        System.out.println("  setupSelect <1-3> - Select engine");
        System.out.println("  setupNext [n]     - Advance n steps (default: 1)");
        System.out.println("  setupBack [n]     - Go back n steps (default: 1)");
        System.out.println("  abort             - Cancel setup");
    }

    /** Displays power selection setup screen with available options. */
    private void renderSetupPower(GameModel model) {
        System.out.println("SETUP - Power Selection (4/4)");
        System.out.println("\nAvailable powers:");
        for (String key : model.getAvailablePowers()) {
            System.out.println("  " + key + ". " + model.getPowerName(key));
            System.out.println("     " + model.getPowerDescription(key));
        }
        System.out.println("\nCommands:");
        System.out.println("  setupSelect <1-5> - Select power");
        System.out.println("  setupNext [n]     - Advance n steps (default: 1)");
        System.out.println("  setupBack [n]     - Go back n steps (default: 1)");
        System.out.println("  abort             - Cancel setup");
    }

    private void renderSetupSummary(GameModel model) {
        System.out.println("SETUP - Configuration Summary");
        System.out.println("\nYour Starfighter configuration:");
        System.out.println("  Weapon: " + model.getSelectedWeaponName());
        System.out.println("  Armour: " + model.getSelectedArmourName());
        System.out.println("  Engine: " + model.getSelectedEngineName());
        System.out.println("  Power:  " + model.getSelectedPowerName());
        System.out.println("\nCommands:");
        System.out.println("  start         - Start game");
        System.out.println("  setupBack [n] - Modify configuration");
        System.out.println("  abort         - Cancel");
    }

    /** Displays active game state with board and Starfighter status. */
    private void renderInGame(GameModel model) {
        System.out.println("IN GAME");
        
        GameState gameState = model.getGameState();
        if (gameState == null) return;
        
        Starfighter starfighter = gameState.getStarfighter();
        
        renderGameProgress(gameState);
        
        if (gameState.getBoard() != null) {
            System.out.println("\nBoard:");
            renderBoard(gameState);
        }
        
        if (starfighter != null && !starfighter.isDestroyed()) {
            renderStarfighterStatus(starfighter, gameState.getStarfighterPosition());
        }
        
        renderGameCommands();
    }
    
    /** Displays Starfighter health, energy, and other status information. */
    private void renderStarfighterStatus(Starfighter starfighter, Tuple<Integer, Integer> position) {
        System.out.println("\nStarfighter status:");
        System.out.println("  Position: (" + position.getFirst() + ", " + position.getSecond() + ")");
        System.out.println("  Health:   " + starfighter.getCurrentHealth() + "/" + starfighter.getMaxHealth() + 
                           "  |  Armour: " + starfighter.getArmour() + 
                           "  |  Health Regen: " + starfighter.getHealthRegen());
        System.out.println("  Energy:   " + starfighter.getCurrentEnergy() + "/" + starfighter.getMaxEnergy() + 
                           "  |  Energy Regen: " + starfighter.getEnergyRegen());
        System.out.println("  Movement: " + starfighter.getMove() + 
                           "  |  Move Cost: " + starfighter.getMoveCost() + 
                           "  |  Vision: " + starfighter.getVision());
    }
    
    /** Displays game progress information. */
    private void renderGameProgress(GameState gameState) {
        System.out.println("\nGame Progress:");
        System.out.println("  Level: " + gameState.getLevel() + 
                           "  |  Round: " + gameState.getRound() + "/4");
    }
    
    /** Displays available in-game commands. */
    private void renderGameCommands() {
        System.out.println("\nCommands:");
        System.out.println("  move <row> <col> - Vertical movement. Horizontal movement");
        System.out.println("  fire             - Fire weapon");
        System.out.println("  pass             - Pass turn");
        System.out.println("  power            - Use special power");
        System.out.println("  abort            - End game");
    }
    
    /** Renders the game board with entities visible within Starfighter vision range. */
    private void renderBoard(GameState gameState) {
        Starfighter starfighter = gameState.getStarfighter();
        Tuple<Integer, Integer> starfighterPosition = gameState.getStarfighterPosition();
        int vision = starfighter.getVision();
        
        for (int row = 0; row < gameState.getBoard().getRows(); row++) {
            StringBuilder line = new StringBuilder();
            for (int col = 0; col < gameState.getBoardColumns(); col++) {
                String symbol = getCellSymbol(gameState, starfighterPosition, vision, row, col);
                line.append(symbol).append(" ");
            }
            System.out.println(line.toString().trim());
        }
    }
    
    /** Returns symbol for a single cell based on visibility and entity at that position. */
    private String getCellSymbol(GameState gameState, Tuple<Integer, Integer> starfighterPosition, int vision, int row, int col) {
        if (isOutsideVision(starfighterPosition, row, col, vision)) {
            return "?";
        }
        
        Entity entity = gameState.getEntityAt(new Tuple<>(row, col));
        return getEntitySymbol(entity);
    }
    
    /** Checks if cell is outside Starfighter's vision range using Manhattan distance. */
    private boolean isOutsideVision(Tuple<Integer, Integer> starfighterPosition, int row, int col, int vision) {
        int verticalDistance = Math.abs(starfighterPosition.getFirst() - row);
        int horizontalDistance = Math.abs(starfighterPosition.getSecond() - col);
        int manhattanDistance = verticalDistance + horizontalDistance;
        return manhattanDistance > vision;
    }
    
    /** Returns display symbol for any entity type. */
    private String getEntitySymbol(Entity entity) {
        if (entity == null) {
            return "_";
        }
        
        switch (entity.getEntityType()) {
            case STARFIGHTER:
                return getStarfighterSymbol((Starfighter) entity);
            case ENEMY:
                return getEnemySymbol((Enemy) entity);
            case PROJECTILE:
                return getProjectileSymbol((Projectile) entity);
            default:
                return "?";
        }
    }
    
    /** Returns symbol for Starfighter: 'S' if alive, 'X' if destroyed. */
    private String getStarfighterSymbol(Starfighter starfighter) {
        return starfighter.isDestroyed() ? "X" : "S";
    }
    
    /** Returns single-character symbol based on enemy type. */
    private String getEnemySymbol(Enemy enemy) {
        String name = enemy.getName();
        switch (name) {
            case "Grunt": return "G";
            case "Fighter": return "F";
            case "Carrier": return "C";
            case "Interceptor": return "I";
            case "Pylon": return "P";
            default: return "E";
        }
    }
    
    /** Returns symbol for projectile: '*' if friendly, '<' if enemy. */
    private String getProjectileSymbol(Projectile projectile) {
        return projectile.isFriendly() ? "*" : "<";
    }

    /** Displays final board state showing destroyed Starfighter. */
    private void renderGameOver(GameModel model) {
        System.out.println("GAME OVER");
        
        // Show the final board state with the destroyed Starfighter (X)
        GameState gameState = model.getGameState();
        if (gameState != null && gameState.getBoard() != null) {
            System.out.println("\nFinal board state:");
            renderBoard(gameState);
        }
    }
}
