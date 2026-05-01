package ar.edu.unrc.dc.starfighter.model.commands;

import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.exceptions.GameRuleException;

/**
 * Abstract base class for all game commands that encapsulate executable actions.
 * Commands operate on a game model to perform state changes and enforce game rules.
 */
public abstract class Command {
    protected final GameModel model;

    /**
     * Initializes a command with a reference to the game model.
     *
     * @param model the model that manages game state and rule enforcement
     */
    public Command(GameModel model) {
        this.model = model;
    }

    /**
     * Executes this command's action on the game model.
     *
     * @throws GameRuleException when the action violates game rules
     */
    public abstract void execute() throws GameRuleException;
}
