package ar.edu.unrc.dc.starfighter.model.commands.starfighterActCommands;

import java.util.List;

import ar.edu.unrc.dc.starfighter.model.Board;
import ar.edu.unrc.dc.starfighter.model.CollisionManager;
import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.GameState;
import ar.edu.unrc.dc.starfighter.model.GameStateType;
import ar.edu.unrc.dc.starfighter.model.StarfighterActionType;
import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.commands.Command;
import ar.edu.unrc.dc.starfighter.model.entities.Entity;
import ar.edu.unrc.dc.starfighter.model.entities.projectiles.Projectile;
import ar.edu.unrc.dc.starfighter.model.entities.starfighter.Starfighter;
import ar.edu.unrc.dc.starfighter.model.exceptions.GameRuleException;
import ar.edu.unrc.dc.starfighter.model.instructions.FireInstruction;

/**
 * Command that executes the starfighter's fire action.
 * Fires projectiles according to the equipped weapon's fire instruction,
 * handling collision detection and energy consumption.
 */
public class FireCommand extends Command {

    /**
     * Creates a fire command for the starfighter to shoot its weapon.
     *
     * @param model the game model
     */
    public FireCommand(GameModel model) {
        super(model);
    }

    /**
     * Executes the fire action, validating energy and spawning projectiles.
     * Applies regeneration before firing, handles collisions on spawn, and consumes energy.
     *
     * @throws GameRuleException when game is not in progress, starfighter is not initialized, or insufficient energy
     */
    @Override
    public void execute() throws GameRuleException {
        validateGameState();
        GameState gameState = model.getGameState();
        Starfighter starfighter = getValidatedStarfighter(gameState);

        starfighter.applyRegeneration();

        Board board = gameState.getBoard();
        Tuple<Integer, Integer> currentStarfighterPosition = gameState.getStarfighterPosition();

        FireInstruction fireInstruction = starfighter.getFireInstruction();
        int fireCost = starfighter.getWeaponFireCost();
        validateSufficientEnergy(starfighter,fireCost);

        List<Tuple<Integer, Integer>> directions = fireInstruction.getDirections();
        List<Projectile> projectiles = fireInstruction.getProjectiles();
        
        for (int i = 0; i < directions.size() && i < projectiles.size(); i++) {
            Tuple<Integer, Integer> direction = directions.get(i);
            Projectile projectile = projectiles.get(i);

            Tuple<Integer, Integer> projectileSpawnPosition = calculateSpawnProjectilePosition(currentStarfighterPosition, direction);
            
            // Skip projectile creation if spawn position is out of bounds
            if (!board.isValidPosition(projectileSpawnPosition)) {
                continue;
            }
            
            Entity targetEntity = board.getEntityAt(projectileSpawnPosition);

            CollisionManager.solveCollision(projectile, targetEntity);
            if(targetEntity != null){
                if (targetEntity.isDestroyed()) {
                    gameState.destroyEntityAt(projectileSpawnPosition);
                }
            }
            
            if(!projectile.isDestroyed()){
                gameState.addFriendlyProjectile(projectile, projectileSpawnPosition);
            }
        }

        if (!starfighter.isDestroyed()) {
            starfighter.consumeEnergy(fireCost);
            gameState.setLastStarfighterAction(StarfighterActionType.FIRE);
        }
    }

    

    /**
     * Validates that the game is currently in progress.
     *
     * @throws GameRuleException if the game is not in the IN_GAME state
     */
    private void validateGameState() throws GameRuleException {
        if (model.getState() != GameStateType.IN_GAME) {
            throw new GameRuleException("Cannot fire. Game is not in progress.");
        }
    }

    /**
     * Retrieves and validates the starfighter from the game state.
     *
     * @param gameState the current game state
     * @return the validated starfighter instance
     * @throws GameRuleException if the starfighter is not initialized
     */
    private Starfighter getValidatedStarfighter(GameState gameState) throws GameRuleException {
        Starfighter starfighter = gameState.getStarfighter();
        if (starfighter == null) {
            throw new GameRuleException("Starfighter is not initialized.");
        }
        return starfighter;
    }

    /**
     * Calculates the spawn position for a projectile based on starfighter position and fire direction.
     *
     * @param starfighterPosition the current position of the starfighter
     * @param direction the direction offset for projectile spawn
     * @return the calculated spawn position for the projectile
     */
    private Tuple<Integer, Integer> calculateSpawnProjectilePosition(Tuple<Integer, Integer> starfighterPosition, Tuple<Integer, Integer> direction) {
        int spawnRow = starfighterPosition.getFirst() + direction.getFirst();
        int spawnColumn = starfighterPosition.getSecond() + direction.getSecond();
        return new Tuple<>(spawnRow, spawnColumn);
    }

    /**
     * Validates that the starfighter has sufficient energy to fire its weapon.
     *
     * @param starfighter the starfighter attempting to fire
     * @param fireCost the energy cost of firing
     * @throws GameRuleException if current energy is less than the fire cost
     */
    private void validateSufficientEnergy(Starfighter starfighter, int fireCost) throws GameRuleException {
        int currentEnergy = starfighter.getCurrentEnergy();
        if(currentEnergy < fireCost){
            throw new GameRuleException("Not enough energy to complete fire.");
        }

    }
}
