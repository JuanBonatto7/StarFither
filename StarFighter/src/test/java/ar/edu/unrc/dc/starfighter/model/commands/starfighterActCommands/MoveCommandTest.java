package ar.edu.unrc.dc.starfighter.model.commands.starfighterActCommands;

import ar.edu.unrc.dc.starfighter.model.Board;
import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.GameState;
import ar.edu.unrc.dc.starfighter.model.GameStateType;
import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.commands.starfighterActCommands.MoveCommand;
import ar.edu.unrc.dc.starfighter.model.entities.starfighter.Starfighter;
import ar.edu.unrc.dc.starfighter.model.exceptions.GameRuleException;
import ar.edu.unrc.dc.starfighter.model.instructions.MoveInstruction;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for MoveCommand class.
 * 
 * This test suite validates that the MoveCommand properly enforces all game rules
 * by throwing GameRuleException when invalid conditions are detected. Each test
 * focuses on a specific exception scenario to ensure the command fails gracefully
 * when preconditions are not met.
 * 
 * The MoveCommand allows the Starfighter to move across the board, but only when:
 * - The game is in progress (IN_GAME state)
 * - The Starfighter exists and is initialized
 * - The target position is within board boundaries
 * - The movement distance doesn't exceed the Starfighter's maximum movement capability
 * - The Starfighter has sufficient energy to complete the movement
 */
class MoveCommandTest {

    @Test
    void testMoveCommand_ThrowsException_WhenGameIsNotInProgress() {
        // Arrange: Set up a game that hasn't started yet
        // The player tries to move before the game begins, which should not be allowed
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        
        // The game is still in setup phase, not yet ready for gameplay
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_WEAPON);
        
        EasyMock.replay(mockModel);
        
        MoveCommand command = new MoveCommand(mockModel);
        command.setDelta(1, 0);
        
        // Act & Assert: Attempting to move should fail because game is not in progress
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        // Verify the error message clearly explains the problem
        assertTrue(exception.getMessage().contains("Cannot move. Game is not in progress."));
        
        EasyMock.verify(mockModel);
    }

    @Test
    void testMoveCommand_ThrowsException_WhenStarfighterIsNotInitialized() {
        // Arrange: Set up a game state where the Starfighter hasn't been created yet
        // This represents a critical error - movement cannot occur without a player entity
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        GameState mockGameState = EasyMock.createMock(GameState.class);
        
        // Game is running, but somehow the Starfighter is missing
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.IN_GAME);
        EasyMock.expect(mockModel.getGameState()).andReturn(mockGameState);
        
        // The game state has no Starfighter - this is an invalid state
        EasyMock.expect(mockGameState.getStarfighter()).andReturn(null);
        
        EasyMock.replay(mockModel, mockGameState);
        
        MoveCommand command = new MoveCommand(mockModel);
        command.setDelta(0, 1);
        
        // Act & Assert: Movement should fail due to missing Starfighter
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        // Verify the error message identifies the missing Starfighter
        assertTrue(exception.getMessage().contains("Starfighter is not initialized."));
        
        EasyMock.verify(mockModel, mockGameState);
    }

    @Test
    void testMoveCommand_ThrowsException_WhenTargetPositionIsOutOfBounds() throws GameRuleException {
        // Arrange: The player tries to move outside the board boundaries
        // For example, trying to move right when already at the rightmost column
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        GameState mockGameState = EasyMock.createMock(GameState.class);
        Starfighter mockStarfighter = EasyMock.createMock(Starfighter.class);
        Board mockBoard = EasyMock.createMock(Board.class);
        
        // Game is in progress and Starfighter exists
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.IN_GAME);
        EasyMock.expect(mockModel.getGameState()).andReturn(mockGameState);
        EasyMock.expect(mockGameState.getStarfighter()).andReturn(mockStarfighter);
        
        // Starfighter regenerates health/energy at the start of their turn
        mockStarfighter.applyRegeneration();
        EasyMock.expectLastCall().once();
        
        // Starfighter is currently at position (5, 28) on a 10x30 board
        EasyMock.expect(mockGameState.getBoard()).andReturn(mockBoard);
        Tuple<Integer, Integer> currentPosition = new Tuple<>(5, 28);
        EasyMock.expect(mockGameState.getStarfighterPosition()).andReturn(currentPosition);
        
        // Player attempts to move 3 columns to the right, which would go out of bounds
        Tuple<Integer, Integer> targetPosition = new Tuple<>(5, 31); // Column 31 is beyond the 30-column board
        EasyMock.expect(mockBoard.isValidPosition(targetPosition)).andReturn(false);
        
        EasyMock.replay(mockModel, mockGameState, mockStarfighter, mockBoard);
        
        MoveCommand command = new MoveCommand(mockModel);
        command.setDelta(0, 3); // Try to move 3 columns right
        
        // Act & Assert: Movement should fail because target is outside board
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        // Verify the error message explains the boundary violation
        assertTrue(exception.getMessage().contains("Cannot move. Target position is out of board bounds."));
        
        EasyMock.verify(mockModel, mockGameState, mockStarfighter, mockBoard);
    }

    @Test
    void testMoveCommand_ThrowsException_WhenMovementExceedsMaximumAllowed() throws GameRuleException {
        // Arrange: The player tries to move farther than their Starfighter's movement capability
        // For example, a Starfighter with movement=3 trying to move 5 spaces
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        GameState mockGameState = EasyMock.createMock(GameState.class);
        Starfighter mockStarfighter = EasyMock.createMock(Starfighter.class);
        Board mockBoard = EasyMock.createMock(Board.class);
        MoveInstruction mockMoveInstruction = EasyMock.createMock(MoveInstruction.class);
        
        // Game is in progress with a valid Starfighter
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.IN_GAME);
        EasyMock.expect(mockModel.getGameState()).andReturn(mockGameState);
        EasyMock.expect(mockGameState.getStarfighter()).andReturn(mockStarfighter);
        
        mockStarfighter.applyRegeneration();
        EasyMock.expectLastCall().once();
        
        // Starfighter is at position (5, 5) on the board
        EasyMock.expect(mockGameState.getBoard()).andReturn(mockBoard);
        Tuple<Integer, Integer> currentPosition = new Tuple<>(5, 5);
        EasyMock.expect(mockGameState.getStarfighterPosition()).andReturn(currentPosition);
        
        // Target position (8, 7) is valid and within bounds
        Tuple<Integer, Integer> targetPosition = new Tuple<>(8, 7);
        EasyMock.expect(mockBoard.isValidPosition(targetPosition)).andReturn(true);
        
        // The command gets the move instruction from the Starfighter
        EasyMock.expect(mockStarfighter.getMoveInstruction(EasyMock.anyObject())).andReturn(mockMoveInstruction);
        
        // But the Starfighter can only move 3 spaces per turn
        // The attempted move (3 down + 2 right = 5 total) exceeds this limit
        // getMove() is called twice: once for validation and once for the error message
        EasyMock.expect(mockStarfighter.getMove()).andReturn(3).times(2);
        
        EasyMock.replay(mockModel, mockGameState, mockStarfighter, mockBoard, mockMoveInstruction);
        
        MoveCommand command = new MoveCommand(mockModel);
        command.setDelta(3, 2); // Try to move 5 total spaces (3+2)
        
        // Act & Assert: Movement should fail because distance exceeds maximum
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        // Verify the error message shows both the attempted and allowed distances
        assertTrue(exception.getMessage().contains("Cannot move. Movement distance"));
        assertTrue(exception.getMessage().contains("exceeds maximum allowed movement"));
        
        EasyMock.verify(mockModel, mockGameState, mockStarfighter, mockBoard, mockMoveInstruction);
    }

    @Test
    void testMoveCommand_ThrowsException_WhenStarfighterHasInsufficientEnergy() throws GameRuleException {
        // Arrange: The Starfighter tries to move but doesn't have enough energy
        // Each movement step costs energy, and the total cost must not exceed current energy
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        GameState mockGameState = EasyMock.createMock(GameState.class);
        Starfighter mockStarfighter = EasyMock.createMock(Starfighter.class);
        Board mockBoard = EasyMock.createMock(Board.class);
        MoveInstruction mockMoveInstruction = EasyMock.createMock(MoveInstruction.class);
        
        // Game is in progress with initialized Starfighter
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.IN_GAME);
        EasyMock.expect(mockModel.getGameState()).andReturn(mockGameState);
        EasyMock.expect(mockGameState.getStarfighter()).andReturn(mockStarfighter);
        
        mockStarfighter.applyRegeneration();
        EasyMock.expectLastCall().once();
        
        // Starfighter is at position (5, 5)
        EasyMock.expect(mockGameState.getBoard()).andReturn(mockBoard);
        Tuple<Integer, Integer> currentPosition = new Tuple<>(5, 5);
        EasyMock.expect(mockGameState.getStarfighterPosition()).andReturn(currentPosition);
        
        // Target position (6, 7) is valid and within bounds
        Tuple<Integer, Integer> targetPosition = new Tuple<>(6, 7);
        EasyMock.expect(mockBoard.isValidPosition(targetPosition)).andReturn(true);
        
        // The command gets the move instruction from the Starfighter
        EasyMock.expect(mockStarfighter.getMoveInstruction(EasyMock.anyObject())).andReturn(mockMoveInstruction);
        
        // The move distance (1 + 2 = 3 spaces) is within the allowed movement range
        EasyMock.expect(mockStarfighter.getMove()).andReturn(5);
        
        // However, the Starfighter only has 2 energy remaining
        // Moving 3 spaces at 1 energy per space requires 3 total energy
        EasyMock.expect(mockStarfighter.getMoveCost()).andReturn(1);
        EasyMock.expect(mockStarfighter.getCurrentEnergy()).andReturn(2);
        
        EasyMock.replay(mockModel, mockGameState, mockStarfighter, mockBoard, mockMoveInstruction);
        
        MoveCommand command = new MoveCommand(mockModel);
        command.setDelta(1, 2); // Try to move 3 spaces total
        
        // Act & Assert: Movement should fail due to insufficient energy
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        // Verify the error message explains the energy shortage
        assertTrue(exception.getMessage().contains("Not enough energy to complete move."));
        
        EasyMock.verify(mockModel, mockGameState, mockStarfighter, mockBoard, mockMoveInstruction);
    }
}
