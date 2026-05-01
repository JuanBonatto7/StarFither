package ar.edu.unrc.dc.starfighter.model.commands.starfighterActCommands;

import ar.edu.unrc.dc.starfighter.model.Board;
import ar.edu.unrc.dc.starfighter.model.CollisionManager;
import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.GameState;
import ar.edu.unrc.dc.starfighter.model.GameStateType;
import ar.edu.unrc.dc.starfighter.model.StarfighterActionType;
import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.commands.Command;
import ar.edu.unrc.dc.starfighter.model.entities.Entity;
import ar.edu.unrc.dc.starfighter.model.entities.starfighter.Starfighter;
import ar.edu.unrc.dc.starfighter.model.exceptions.GameRuleException;
import ar.edu.unrc.dc.starfighter.model.instructions.MoveInstruction;

/**
 * Command that executes the starfighter's move action.
 * Moves the starfighter along a computed path based on delta coordinates,
 * handling collision detection and energy consumption.
 */
public class MoveCommand extends Command {
    private int deltaRow;
    private int deltaColumn;
    private GameState gameState;

    /**
     * Creates a move command for the starfighter.
     *
     * @param model the game model
     */
    public MoveCommand(GameModel model) {
        super(model);
    }

    public void setDelta(int deltaRow, int deltaColumn) {
        this.deltaRow = deltaRow;
        this.deltaColumn = deltaColumn;
    }

    /**
     * Executes the move action, validating bounds and energy, then moving step by step.
     * Applies regeneration before moving, handles collisions, and consumes energy.
     *
     * @throws GameRuleException when game is not in progress, starfighter is not initialized,
     *                           target is out of bounds, movement exceeds max, or insufficient energy
     */
    @Override
    public void execute() throws GameRuleException {
        validateGameState();
        gameState = model.getGameState();
        Starfighter starfighter = getValidatedStarfighter(gameState);
        
        starfighter.applyRegeneration();
        
        Board board = gameState.getBoard();
        Tuple<Integer, Integer> currentPosition = gameState.getStarfighterPosition();
        Tuple<Integer, Integer> targetPosition = calculateTargetPosition(currentPosition);
        
        validateTargetPositionIsWithinBounds(board, targetPosition);
        
        MoveInstruction moveInstruction = starfighter.getMoveInstruction(new Tuple<>(deltaRow, deltaColumn));
        int totalEnergyCost = calculateTotalEnergyCost(starfighter);
        validateSufficientEnergy(starfighter, totalEnergyCost);
        
        Tuple<Integer, Integer> position = currentPosition;
        
        for (Tuple<Integer, Integer> direction : moveInstruction.getDirections()) {
            Tuple<Integer, Integer> nextPosition = calculateNextPosition(position, direction);
            Entity targetEntity = board.getEntityAt(nextPosition);
            
            if (targetEntity != null) {
                resolveCollision(starfighter, targetEntity, nextPosition);
                
                if (shouldStopMovement(starfighter, targetEntity)) {
                    break;
                }
            }
            
            updatePosition(position, nextPosition);
            position = nextPosition;
        }
        
        if (!starfighter.isDestroyed()) {
            completeMovement(starfighter, currentPosition, totalEnergyCost);
            gameState.setLastStarfighterAction(StarfighterActionType.MOVE);
        }
    }
    
    /**
     * Validates that the game is currently in progress.
     *
     * @throws GameRuleException if the game is not in the IN_GAME state
     */
    private void validateGameState() throws GameRuleException {
        if (model.getState() != GameStateType.IN_GAME) {
            throw new GameRuleException("Cannot move. Game is not in progress.");
        }
    }
    
    /**
     * Retrieves and validates the starfighter from the game state.
     *
     * @param gameState the current game state
     * @return the validated starfighter instance
     * @throws GameRuleException if the starfighter is not initialized
     */
    private Starfighter getValidatedStarfighter(GameState gameState) throws GameRuleException {
        Starfighter starfighter = gameState.getStarfighter();
        if (starfighter == null) {
            throw new GameRuleException("Starfighter is not initialized.");
        }
        return starfighter;
    }
    
    /**
     * Calculates the target position by applying delta offsets to current position.
     *
     * @param currentPosition the starfighter's current position
     * @return the calculated target position
     */
    private Tuple<Integer, Integer> calculateTargetPosition(Tuple<Integer, Integer> currentPosition) {
        int targetRow = currentPosition.getFirst() + deltaRow;
        int targetCol = currentPosition.getSecond() + deltaColumn;
        return new Tuple<>(targetRow, targetCol);
    }
    
    /**
     * Validates that the target position is within the board boundaries.
     *
     * @param board the game board
     * @param targetPosition the intended final position
     * @throws GameRuleException if the target position is out of bounds
     */
    private void validateTargetPositionIsWithinBounds(Board board, Tuple<Integer, Integer> targetPosition) throws GameRuleException {
        if (!board.isValidPosition(targetPosition)) {
            throw new GameRuleException("Cannot move. Target position is out of board bounds.");
        }
    }
    
    /**
     * Calculates the total energy cost for the movement after validating movement distance.
     *
     * @param starfighter the starfighter performing the move
     * @return the total energy cost for the movement
     * @throws GameRuleException if movement distance exceeds maximum allowed
     */
    private int calculateTotalEnergyCost(Starfighter starfighter) throws GameRuleException {
        int totalSteps = Math.abs(deltaRow) + Math.abs(deltaColumn);
        validateSufficientMovement(starfighter, totalSteps);
        return totalSteps * starfighter.getMoveCost();
    }
    
    /**
     * Validates that the movement distance does not exceed the starfighter's maximum movement.
     *
     * @param starfighter the starfighter performing the move
     * @param totalSteps the total Manhattan distance to move
     * @throws GameRuleException if total steps exceed the starfighter's movement capacity
     */
    private void validateSufficientMovement(Starfighter starfighter, int totalSteps) throws GameRuleException {
        if (totalSteps > starfighter.getMove()) {
            throw new GameRuleException("Cannot move. Movement distance (" + totalSteps + ") exceeds maximum allowed movement (" + starfighter.getMove() + ").");
        }
    }
    
    /**
     * Validates that the starfighter has sufficient energy to complete the movement.
     *
     * @param starfighter the starfighter performing the move
     * @param totalEnergyCost the total energy required for the movement
     * @throws GameRuleException if current energy is less than the total cost
     */
    private void validateSufficientEnergy(Starfighter starfighter, int totalEnergyCost) throws GameRuleException {
        if (starfighter.getCurrentEnergy() < totalEnergyCost) {
            throw new GameRuleException("Not enough energy to complete move.");
        }
    }
    
    /**
     * Calculates the next position by applying a single direction step.
     *
     * @param current the current position
     * @param directionStep the direction offset to apply
     * @return the next position after applying the direction step
     */
    private Tuple<Integer, Integer> calculateNextPosition(Tuple<Integer, Integer> current, Tuple<Integer, Integer> directionStep) {
        return new Tuple<>(
            current.getFirst() + directionStep.getFirst(),
            current.getSecond() + directionStep.getSecond()
        );
    }
    
    /**
     * Resolves collision between starfighter and target entity, destroying target if necessary.
     *
     * @param starfighter the starfighter involved in the collision
     * @param targetEntity the entity colliding with the starfighter
     * @param position the position where the collision occurs
     */
    private void resolveCollision(Starfighter starfighter, Entity targetEntity, Tuple<Integer, Integer> position) {
        CollisionManager.solveCollision(starfighter, targetEntity);
        
        if (targetEntity.isDestroyed()) {
            gameState.destroyEntityAt(position);
        }
    }
    
    /**
     * Determines if movement should stop due to starfighter destruction.
     *
     * @param starfighter the starfighter performing the move
     * @param targetEntity the entity that was collided with (unused but kept for potential extension)
     * @return true if the starfighter is destroyed, false otherwise
     */
    private boolean shouldStopMovement(Starfighter starfighter, Entity targetEntity) {
        if (starfighter.isDestroyed()) {
            return true;
        }
        return false;
    }
    
    /**
     * Updates the starfighter's position on the board and in the game state.
     *
     * @param oldPosition the previous position of the starfighter
     * @param newPosition the new position of the starfighter
     */
    private void updatePosition(Tuple<Integer, Integer> oldPosition, Tuple<Integer, Integer> newPosition) {
        gameState.moveEntity(oldPosition, newPosition);
        gameState.updateStarfighterPosition(newPosition);
    }
    
    /**
     * Completes the movement by consuming the calculated energy cost.
     *
     * @param starfighter the starfighter that completed the move
     * @param startPosition the starting position (unused but kept for consistency)
     * @param energyCost the energy to consume
     */
    private void completeMovement(Starfighter starfighter, Tuple<Integer, Integer> startPosition, int energyCost) {
        starfighter.consumeEnergy(energyCost);
    }
    

}
