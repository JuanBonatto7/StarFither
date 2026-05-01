package ar.edu.unrc.dc.starfighter.model.commands.setupCommands;

import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.GameStateType;
import ar.edu.unrc.dc.starfighter.model.commands.Command;
import ar.edu.unrc.dc.starfighter.model.exceptions.GameRuleException;

/**
 * Command to initialize game setup by specifying board dimensions.
 * Validates that game is not already running and board dimensions are positive.
 * Transitions game state from NOT_STARTED to SETUP_WEAPON.
 */
public class PlayCommand extends Command {
    private int rows;
    private int cols;

    /**
     * Constructs play command with board dimensions.
     * @param model The game model to operate on
     * @param rows Number of rows for the game board
     * @param cols Number of columns for the game board
     */
    public PlayCommand(GameModel model, int rows, int cols) {
        super(model);
        this.rows = rows;
        this.cols = cols;
    }

    /** Sets the number of board rows. */
    public void setRows(int rows){
        this.rows = rows;
    }

    /** Sets the number of board columns. */
    public void setCols(int cols){
        this.cols = cols;
    }

    /**
     * Executes setup initialization with validation.
     * Verifies game is not already running and dimensions are valid.
     * Sets board dimensions and advances to weapon selection phase.
     * @throws GameRuleException if game state invalid or dimensions non-positive
     */
    @Override
    public void execute() throws GameRuleException {
        // Validate state and dimensions
        if (model.getState() != GameStateType.NOT_STARTED) {
            throw new GameRuleException("Cannot start setup. Game is already in progress.");
        }
        if (rows <= 0 || cols <= 0) {
            throw new GameRuleException("Board dimensions must be positive values.");
        }
        
        // Initialize board and advance to weapon selection
        model.setBoardDimensions(rows, cols);
        model.setState(GameStateType.SETUP_WEAPON);
    }
}
