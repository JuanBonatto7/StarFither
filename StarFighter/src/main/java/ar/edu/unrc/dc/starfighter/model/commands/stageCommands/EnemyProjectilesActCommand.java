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
 * Stage command that moves all enemy projectiles during the board phase.
 * Handles collisions and checks for starfighter destruction from projectile impact.
 */
public class EnemyProjectilesActCommand extends Command {

    /**
     * Creates a command that executes enemy projectile movement.
     *
     * @param gameModel the game model
     */
    public EnemyProjectilesActCommand(GameModel gameModel) {
        super(gameModel);
    }

    /**
     * Processes movement of all active enemy projectiles and handles collision outcomes.
     * Sets game state to GAME_OVER if the starfighter is destroyed.
     *
     * @throws GameRuleException when projectile movement violates game rules
     */
    @Override
    public void execute() throws GameRuleException {
        GameState gameState = model.getGameState();
        if (gameState == null) return;

        List<Tuple<Integer, Integer>> enemyProjectilePositions = gameState.getEnemyProjectilePositions();
        
        ProjectileMovementService moveProjectiles = new ProjectileMovementService(gameState, enemyProjectilePositions);
        moveProjectiles.moveAllProjectiles();
        
        // Check if starfighter was destroyed by enemy projectiles
        if (gameState.getStarfighter() != null && gameState.getStarfighter().isDestroyed()) {
            model.setState(GameStateType.GAME_OVER);
        }
    }
}
