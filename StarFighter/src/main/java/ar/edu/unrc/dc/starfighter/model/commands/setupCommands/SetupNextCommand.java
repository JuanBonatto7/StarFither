package ar.edu.unrc.dc.starfighter.model.commands.setupCommands;

import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.GameStateType;
import ar.edu.unrc.dc.starfighter.model.commands.Command;
import ar.edu.unrc.dc.starfighter.model.exceptions.GameRuleException;

/**
 * Command that advances the setup phase forward through equipment selection stages.
 * Transitions to IN_GAME when advancing beyond the summary stage.
 */
public class SetupNextCommand extends Command {
    private int steps;

    /**
     * Creates a setup navigation command with default single-step forward movement.
     *
     * @param model the game model
     */
    public SetupNextCommand(GameModel model) {
        super(model);
        this.steps = 1;
    }

    public void setSteps(int steps) {
        this.steps = steps;
    }

    /**
     * Executes forward navigation, incrementing the setup state by specified steps.
     * Starts the game if navigation goes beyond the summary state.
     *
     * @throws GameRuleException if not currently in a setup phase or steps is invalid
     */
    @Override
    public void execute() throws GameRuleException {
        GameStateType state = model.getState();
        
        if (!SetupStateNavigator.isSetupState(state)) {
            throw new GameRuleException("Cannot advance setup. Not in setup phase.");
        }
        if (steps <= 0) {
            throw new GameRuleException("Steps must be a positive number.");
        }
        
        int currentIndex = SetupStateNavigator.getSetupIndex(state);
        int nextIndex = currentIndex + steps;

        int summaryIndex = SetupStateNavigator.getSetupIndex(GameStateType.SETUP_SUMMARY);

        if (nextIndex > summaryIndex) {
            model.setState(GameStateType.IN_GAME);
            model.startGame();
        } else {
            model.setState(SetupStateNavigator.getSetupStateFromIndex(nextIndex));
        }
    }
}
