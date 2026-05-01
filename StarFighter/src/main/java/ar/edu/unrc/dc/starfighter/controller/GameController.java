package ar.edu.unrc.dc.starfighter.controller;

import java.util.HashMap;
import java.util.Map;

import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.GameStateType;
import ar.edu.unrc.dc.starfighter.model.commands.Command;
import ar.edu.unrc.dc.starfighter.model.commands.setupCommands.PlayCommand;
import ar.edu.unrc.dc.starfighter.model.commands.setupCommands.SetupBackCommand;
import ar.edu.unrc.dc.starfighter.model.commands.setupCommands.SetupNextCommand;
import ar.edu.unrc.dc.starfighter.model.commands.setupCommands.SetupSelectCommand;
import ar.edu.unrc.dc.starfighter.model.commands.setupCommands.StartCommand;
import ar.edu.unrc.dc.starfighter.model.commands.stageCommands.TurnStagesCommand;
import ar.edu.unrc.dc.starfighter.model.commands.starfighterActCommands.AbortCommand;
import ar.edu.unrc.dc.starfighter.model.commands.starfighterActCommands.FireCommand;
import ar.edu.unrc.dc.starfighter.model.commands.starfighterActCommands.MoveCommand;
import ar.edu.unrc.dc.starfighter.model.commands.starfighterActCommands.PassCommand;
import ar.edu.unrc.dc.starfighter.model.commands.starfighterActCommands.PowerCommand;
import ar.edu.unrc.dc.starfighter.model.exceptions.GameRuleException;
import ar.edu.unrc.dc.starfighter.view.View;

/**
 * Main controller that drives the game loop, delegating rules to the model and
 * user interaction to the view. It registers and executes user commands.
 */
public class GameController {
    private final GameModel model;
    private final View view;
    private final Map<String, Command> commands;
    private final Command turnStagesCommand; 

    /**
     * Creates a controller that wires the game model with the user-facing view
     * and registers the available commands.
     *
     * @param model the model that manages game state and rule enforcement
     * @param view  user input/output interface
     */
    public GameController(GameModel model, View view) {
        this.model = model;
        this.view = view;
        this.commands = new HashMap<>();
        this.turnStagesCommand = new TurnStagesCommand(model);
        initializeCommands();
    }

    /**
     * Registers all supported user commands and their default configurations.
     */
    private void initializeCommands() {
        commands.put("play", new PlayCommand(model, 10, 30));
        commands.put("setupselect", new SetupSelectCommand(model, 1));
        commands.put("setupnext", new SetupNextCommand(model));
        commands.put("setupback", new SetupBackCommand(model));
        commands.put("start", new StartCommand(model));
        commands.put("abort", new AbortCommand(model));
        
        commands.put("move", new MoveCommand(model));
        commands.put("fire", new FireCommand(model));
        commands.put("pass", new PassCommand(model));
        commands.put("power", new PowerCommand(model));
    }

    /**
     * Runs the main game loop until the model reaches {@Code GAME_OVER}.
     */
    public void start() {
        view.printMessage("Welcome StarFighter!");
        
        while (model.getState() != GameStateType.GAME_OVER) {
            view.render(model);
            String input = view.getUserInput();
            processCommand(input);
        }
        
        handleGameOver();
    }
    
    /**
     * Processes a user command entered via the view. Exposed as public to ease
     * testing.
     *
     * @param input raw user input string
     * @throws GameRuleException when command execution violates game rules
     */
    public void processCommand(String input) {
        String[] parts = input.split("\\s+");
        Command command = buildCommand(parts);
        
        if (command == null) {
            return;
        }
        
        try {
            if (isInGame()) {
                executePlayerActionWithTurnStages(command);
            } else {
                command.execute();
            }
            
            checkGameOver();
        } catch (GameRuleException e) {
            view.showError(e.getMessage());
        }
    }
    
    /**
     * Verifies whether the model is in the {@link GameStateType#GAME_OVER} state
     * and triggers the termination flow when applicable.
     */
    private void checkGameOver() {
        if (model.getState() == GameStateType.GAME_OVER) {
            handleGameOver();
        }
    }
    
    /**
     * Renders the final game state, informs the user, and resets the model to
     * allow starting a new game.
     */
    private void handleGameOver() {
        view.render(model);
        view.printMessage("\nGame over.");
        model.setState(GameStateType.NOT_STARTED);
    }
    
    /**
     * Indicates whether the game is currently in progress.
     *
     * @return true when the model state is {@link GameStateType#IN_GAME}
     */
    private boolean isInGame() {
        return model.getState() == GameStateType.IN_GAME;
    }
    
    /**
     * Executes a player-issued command within the turn stages pipeline.
     *
     * @param playerCommand command chosen by the player for the current turn
     * @throws GameRuleException when the action violates game rules
     */
    private void executePlayerActionWithTurnStages(Command playerCommand) throws GameRuleException {
        ((TurnStagesCommand) turnStagesCommand).setPlayerCommand(playerCommand);
        turnStagesCommand.execute();
    }
    
    /**
     * Builds a command instance from the tokenized user input. Exposed as
     * public to ease testing.
     *
     * @param parts command tokens split by whitespace
     * @return the configured command, or null when the input is invalid
     * @throws NumberFormatException if parsing numeric arguments fails
     */
    public Command buildCommand(String[] parts) {
        String commandName = "";
        if(parts.length > 0 ){
            commandName = parts[0].toLowerCase();
        }

        if (!commands.containsKey(commandName)) {
            view.printMessage("Invalid command. Please try again.");
            return null;
        }
        
        Command command = commands.get(commandName);
        
        try {
            switch (commandName) {
                case "play":
                    int rows = 10;
                    if (parts.length > 1) {
                        rows = Integer.parseInt(parts[1]);
                    }
                    int cols = 30;
                    if (parts.length > 2) {
                        cols = Integer.parseInt(parts[2]);
                    }
                    ((PlayCommand) command).setRows(rows);
                    ((PlayCommand) command).setCols(cols);
                    break;
                    
                case "setupselect":
                    if (parts.length < 2) {
                        view.printMessage("Usage: setupSelect <option>");
                        return null;
                    }
                    int option = Integer.parseInt(parts[1]);
                    ((SetupSelectCommand) command).setOption(option);
                    break;
                    
                case "setupnext":
                    int stepsNext = 1;
                    if (parts.length > 1) {
                        stepsNext = Integer.parseInt(parts[1]);
                    }
                    ((SetupNextCommand) command).setSteps(stepsNext);
                    break;
                    
                case "setupback":
                    int stepsBack = 1;
                    if(parts.length > 1){
                        stepsBack = Integer.parseInt(parts[1]);
                    }
                    ((SetupBackCommand) command).setSteps(stepsBack);
                    break;
                    
                case "move":
                    if (parts.length < 3) {
                        view.printMessage("Usage: move <deltaRow> <deltaCol>");
                        return null;
                    }
                    int deltaRow = Integer.parseInt(parts[1]);
                    int deltaColumn = Integer.parseInt(parts[2]);
                    ((MoveCommand) command).setDelta(deltaRow, deltaColumn);
                    break;
            }
        } catch (NumberFormatException e) {
            view.printMessage("Invalid parameter. Please enter valid numbers.");
            return null;
        }
        
        return command;
    }
}
