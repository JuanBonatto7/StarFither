package ar.edu.unrc.dc.starfighter.model.commands.starfighterActCommands;

import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.GameState;
import ar.edu.unrc.dc.starfighter.model.GameStateType;
import ar.edu.unrc.dc.starfighter.model.StarfighterActionType;
import ar.edu.unrc.dc.starfighter.model.commands.Command;
import ar.edu.unrc.dc.starfighter.model.entities.starfighter.Starfighter;
import ar.edu.unrc.dc.starfighter.model.exceptions.GameRuleException;

/**
 * Command that executes the starfighter's equipped special power ability.
 * Handles energy validation and consumption for energy-based powers.
 */
public class PowerCommand extends Command {

    /**
     * Creates a power command to activate the starfighter's special ability.
     *
     * @param model the game model
     */
    public PowerCommand(GameModel model) {
        super(model);
    }

    /**
     * Executes the starfighter's power, validating state, energy cost, and applying effects.
     * Applies regeneration before power execution.
     *
     * @throws GameRuleException when game state is invalid, no power is equipped, or insufficient energy
     */
    @Override
    public void execute() throws GameRuleException {

        GameState gameState = model.getGameState();
        if (gameState == null) {
            throw new GameRuleException("Game state is not initialized.");
        }
        Starfighter starfighter = gameState.getStarfighter();
        if (starfighter == null) {
            throw new GameRuleException("Starfighter is not initialized.");
        }
        starfighter.applyRegeneration();

        if (model.getState() != GameStateType.IN_GAME) {
            throw new GameRuleException("Cannot use power. Game is not in progress.");
        }

        if (starfighter.isPowerNull()) {
            throw new GameRuleException("Starfighter has no power equipped.");
        }

        if (starfighter.isPowerEnergyBased()) {
            int powerCost = starfighter.getPowerCost();
            int currentEnergy = starfighter.getCurrentEnergy();
            if (currentEnergy < powerCost) {
                throw new GameRuleException("Not enough energy to use power.");
            }
            starfighter.consumeEnergy(powerCost);
        }
        
        starfighter.executePower(gameState);
        gameState.setLastStarfighterAction(StarfighterActionType.POWER);
    }
}
