package ar.edu.unrc.dc.starfighter.model.commands.stageCommands;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.GameStateType;
import ar.edu.unrc.dc.starfighter.model.commands.Command;
import ar.edu.unrc.dc.starfighter.model.exceptions.GameRuleException;

/**
 * Composite command that orchestrates all turn phases in the correct sequence.
 * Manages the complete turn lifecycle including projectile movement, enemy actions, and vision updates.
 */
public class TurnStagesCommand extends Command {
    private final List<Command> turnStages;
    private final StarfighterActCommand starfighterActCommand;

    /**
     * Creates a command that sequences all seven turn stages in proper order.
     *
     * @param model the game model
     */
    public TurnStagesCommand(GameModel model) {
        super(model);
        this.starfighterActCommand = new StarfighterActCommand(model);
        this.turnStages = buildTurnStages(model, starfighterActCommand);
    }

    public void setPlayerCommand(Command playerCommand) {
        starfighterActCommand.setPlayerCommand(playerCommand);
    }

    /**
     * Executes all turn stages in sequence, stopping early if game state becomes GAME_OVER.
     *
     * @throws GameRuleException when any stage violates game rules
     */
    @Override
    public void execute() throws GameRuleException {
        for (Command stage : turnStages) {
            stage.execute();
            if (model.getState() == GameStateType.GAME_OVER) {
                break;
            }
        }
        
        // Advance to next round after completing all stages
        if (model.getState() != GameStateType.GAME_OVER) {
            model.getGameState().advanceToNextRound();
        }
    }

    /**
     * Builds the ordered list of turn stages composing a full turn lifecycle.
     * The sequence is: friendly projectiles, enemy projectiles, starfighter action,
     * vision update, enemy actions, vision update, and enemy spawn.
     *
     * @param model the game model used by each stage
     * @param starfighterActCommand the stage that executes the player's action
     * @return an immutable-ownership list of the stages in execution order
     */
    private List<Command> buildTurnStages(GameModel model, StarfighterActCommand starfighterActCommand) {
        List<Command> stages = new ArrayList<>();
        stages.add(new FriendlyProjectilesActCommand(model));
        stages.add(new EnemyProjectilesActCommand(model));
        stages.add(starfighterActCommand);
        stages.add(new EnemyVisionUpdateCommand(model));
        stages.add(new EnemiesActCommand(model));
        stages.add(new EnemyVisionUpdateCommand(model));
        stages.add(new EnemySpawnCommand(model));
        return stages;
    }
}
