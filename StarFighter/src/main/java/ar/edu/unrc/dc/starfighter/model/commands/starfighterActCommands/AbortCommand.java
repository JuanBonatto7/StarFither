package ar.edu.unrc.dc.starfighter.model.commands.starfighterActCommands;

import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.GameStateType;
import ar.edu.unrc.dc.starfighter.model.commands.Command;
import ar.edu.unrc.dc.starfighter.model.exceptions.GameRuleException;

/**
 * Command that aborts the current game and returns to the main menu.
 * Resets the game state to allow starting a new game.
 */
public class AbortCommand extends Command {

    /**
     * Creates an abort command that can end the current game.
     *
     * @param model the game model
     */
    public AbortCommand(GameModel model) {
        super(model);
    }

    /**
     * Executes the abort action, transitioning back to NOT_STARTED state.
     *
     * @throws GameRuleException if abort fails (not expected in current implementation)
     */
    @Override
    public void execute() throws GameRuleException {
        model.setState(GameStateType.NOT_STARTED);
    }
}
