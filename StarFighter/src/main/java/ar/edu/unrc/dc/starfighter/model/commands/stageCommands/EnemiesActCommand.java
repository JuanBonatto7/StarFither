package ar.edu.unrc.dc.starfighter.model.commands.stageCommands;

import java.util.List;

import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.GameState;
import ar.edu.unrc.dc.starfighter.model.GameStateType;
import ar.edu.unrc.dc.starfighter.model.StarfighterActionType;
import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.commands.Command;
import ar.edu.unrc.dc.starfighter.model.exceptions.GameRuleException;
import ar.edu.unrc.dc.starfighter.model.services.EnemyActionProcessor;

/**
 * Stage command responsible for processing all enemy actions during Phase 5 of each turn.
 * Delegates to EnemyActionProcessor and checks for starfighter destruction.
 */
public class EnemiesActCommand extends Command {

    /**
     * Creates a command that executes the enemy action phase.
     *
     * @param model the game model
     */
    public EnemiesActCommand(GameModel model) {
        super(model);
    }

    /**
     * Executes all enemy behaviors including preemptive and regular actions.
     * Sets game state to GAME_OVER if the starfighter is destroyed.
     *
     * @throws GameRuleException when an enemy action violates game rules
     */
    @Override
    public void execute() throws GameRuleException {
        GameState gameState = model.getGameState();
        if (gameState == null) return;

        StarfighterActionType starfighterAction = gameState.getLastStarfighterAction();
        
        List<Tuple<Integer, Integer>> enemyPositions = gameState.getEnemyPositions();
        
        EnemyActionProcessor processor = new EnemyActionProcessor(gameState, enemyPositions, starfighterAction);
        processor.processAllEnemies();
        
        // Check if starfighter was destroyed during enemy actions
        if (gameState.getStarfighter().isDestroyed()) {
            model.setState(GameStateType.GAME_OVER);
        }
    }
}
