package ar.edu.unrc.dc.starfighter.model.commands.starfighterActCommands;

import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.GameState;
import ar.edu.unrc.dc.starfighter.model.GameStateType;
import ar.edu.unrc.dc.starfighter.model.StarfighterActionType;
import ar.edu.unrc.dc.starfighter.model.commands.Command;
import ar.edu.unrc.dc.starfighter.model.entities.starfighter.Starfighter;
import ar.edu.unrc.dc.starfighter.model.exceptions.GameRuleException;

/**
 * Command that executes the pass action during the starfighter phase.
 * The starfighter skips its turn and regenerates energy and health twice.
 */
public class PassCommand extends Command {

    /**
     * Creates a pass command for the starfighter to skip its turn with double regeneration.
     *
     * @param model the game model
     */
    public PassCommand(GameModel model) {
        super(model);
    }

    /**
     * Executes the pass action, applying double regeneration to the starfighter.
     *
     * @throws GameRuleException when game is not in progress or starfighter is not initialized
     */
    @Override
    public void execute() throws GameRuleException {
        validateGameState();
        GameState gameState = model.getGameState();
        if (gameState == null) return;

        Starfighter starfighter = getValidatedStarfighter(gameState);

        starfighter.applyRegeneration();
        starfighter.applyRegeneration();

        gameState.setLastStarfighterAction(StarfighterActionType.PASS);
    }

    /**
     * Validates that the game is currently in progress.
     *
     * @throws GameRuleException if the game is not in the IN_GAME state
     */
    private void validateGameState() throws GameRuleException {
        if (model.getState() != GameStateType.IN_GAME) {
            throw new GameRuleException("Cannot pass. Game is not in progress.");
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
}
