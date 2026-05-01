package ar.edu.unrc.dc.starfighter.model.commands.stageCommands;

import java.util.List;

import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.GameState;
import ar.edu.unrc.dc.starfighter.model.GameStateType;
import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.commands.Command;
import ar.edu.unrc.dc.starfighter.model.exceptions.GameRuleException;
import ar.edu.unrc.dc.starfighter.model.services.ProjectileMovementService;

/**
 * Stage command that moves all player-fired projectiles during the board phase.
 * Handles collisions with enemies and checks for game over conditions.
 */
public class FriendlyProjectilesActCommand extends Command {

    /**
     * Creates a command that executes friendly projectile movement.
     *
     * @param gameModel the game model
     */
    public FriendlyProjectilesActCommand(GameModel gameModel) {
        super(gameModel);
    }

    /**
     * Processes movement of all player projectiles and handles collision outcomes.
     * Sets game state to GAME_OVER if the starfighter is destroyed during this phase.
     *
     * @throws GameRuleException when projectile movement violates game rules
     */
    @Override
    public void execute() throws GameRuleException {
        GameState gameState = model.getGameState();
        if (gameState == null) return;
        
        List<Tuple<Integer, Integer>> friendlyProjectilePositions = gameState.getFriendlyProjectilePositions();
        
        ProjectileMovementService moveProjectiles = new ProjectileMovementService(gameState, friendlyProjectilePositions);
        moveProjectiles.moveAllProjectiles();
        
        // Check if starfighter was destroyed during friendly projectile movement
        if (gameState.getStarfighter() != null && gameState.getStarfighter().isDestroyed()) {
            model.setState(GameStateType.GAME_OVER);
        }
    }
}
