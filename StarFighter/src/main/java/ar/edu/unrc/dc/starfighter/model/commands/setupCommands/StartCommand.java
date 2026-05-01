package ar.edu.unrc.dc.starfighter.model.commands.setupCommands;

import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.GameStateType;
import ar.edu.unrc.dc.starfighter.model.commands.Command;
import ar.edu.unrc.dc.starfighter.model.exceptions.GameRuleException;
import ar.edu.unrc.dc.starfighter.model.factories.idGenerators.DecreasingIdGeneratorSingleton;
import ar.edu.unrc.dc.starfighter.model.factories.idGenerators.IncreasingIdGeneratorSingleton;

/**
 * Command that transitions from setup to active gameplay.
 * Validates that setup is complete and resets ID generators for a fresh game.
 */
public class StartCommand extends Command {

    /**
     * Creates a command that initiates the game after setup completion.
     *
     * @param model the game model
     */
    public StartCommand(GameModel model) {
        super(model);
    }

    /**
     * Executes game startup, validating setup completion and resetting ID generators.
     *
     * @throws GameRuleException if setup has not been completed
     */
    @Override
    public void execute() throws GameRuleException {
        if (model.getState() != GameStateType.SETUP_SUMMARY) {
            throw new GameRuleException("Cannot start game. Must complete setup first.");
        }
        
        DecreasingIdGeneratorSingleton.reset();
        IncreasingIdGeneratorSingleton.reset();
        
        model.setState(GameStateType.IN_GAME);
        model.startGame();
    }
}
