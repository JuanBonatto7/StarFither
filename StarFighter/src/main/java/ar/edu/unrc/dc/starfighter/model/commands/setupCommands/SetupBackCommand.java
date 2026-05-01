package ar.edu.unrc.dc.starfighter.model.commands.setupCommands;

import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.GameStateType;
import ar.edu.unrc.dc.starfighter.model.commands.Command;
import ar.edu.unrc.dc.starfighter.model.exceptions.GameRuleException;

/**
 * Command that moves the setup phase backward through equipment selection stages.
 * Allows the player to revisit previous setup choices or exit to main menu.
 */
public class SetupBackCommand extends Command {
    private int steps;

    /**
     * Creates a setup navigation command with default single-step backward movement.
     *
     * @param model the game model
     */
    public SetupBackCommand(GameModel model) {
        super(model);
        this.steps = 1;
    }

    public void setSteps(int steps) {
        this.steps = steps;
    }

    /**
     * Executes backward navigation, decrementing the setup state by specified steps.
     * If navigation goes below the first state, returns to NOT_STARTED.
     *
     * @throws GameRuleException if not currently in a setup phase or steps is invalid
     */
    @Override
    public void execute() throws GameRuleException {
        GameStateType state = model.getState();
        
        if (!SetupStateNavigator.isSetupState(state)) {
            throw new GameRuleException("Cannot go back in setup. Not in setup phase.");
        }
        if (steps <= 0) {
            throw new GameRuleException("Steps must be a positive number.");
        }
        
        int currentIndex = SetupStateNavigator.getSetupIndex(state);
        int nextIndex = currentIndex - steps;

        if (nextIndex < 0) {
            model.setState(GameStateType.NOT_STARTED);
        } else {
            model.setState(SetupStateNavigator.getSetupStateFromIndex(nextIndex));
        }
    }
}
