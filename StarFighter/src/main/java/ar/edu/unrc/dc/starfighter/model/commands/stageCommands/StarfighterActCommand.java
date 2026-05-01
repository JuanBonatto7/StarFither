package ar.edu.unrc.dc.starfighter.model.commands.stageCommands;

import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.GameState;
import ar.edu.unrc.dc.starfighter.model.GameStateType;
import ar.edu.unrc.dc.starfighter.model.commands.Command;
import ar.edu.unrc.dc.starfighter.model.entities.starfighter.Starfighter;
import ar.edu.unrc.dc.starfighter.model.exceptions.GameRuleException;

/**
 * Stage command that executes the player's chosen action during the starfighter phase.
 * Wraps player commands and checks for starfighter destruction after action execution.
 */
public class StarfighterActCommand extends Command {
    private Command playerCommand;

    /**
     * Creates a command that delegates to the player's action choice.
     *
     * @param model the game model
     */
    public StarfighterActCommand(GameModel model) {
        super(model);
        this.playerCommand = null;
    }

    public void setPlayerCommand(Command command) {
        this.playerCommand = command;
    }

    /**
     * Executes the player's command and checks if the starfighter is destroyed afterward.
     * Sets game state to GAME_OVER if starfighter destruction occurs.
     *
     * @throws GameRuleException when player command execution violates game rules
     */
    @Override
    public void execute() throws GameRuleException {
        playerCommand.execute();

        GameState gameState = model.getGameState();
        if (gameState != null) {
            Starfighter starfighter = gameState.getStarfighter();
            if (starfighter != null) {
                boolean starfighterDestroyed = starfighter.isDestroyed();
                if (starfighterDestroyed) {
                    model.setState(GameStateType.GAME_OVER);
                }
            }
        }

        playerCommand = null;
    }
}
