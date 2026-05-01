package ar.edu.unrc.dc.starfighter.model.commands.starfighterActCommands;

import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.GameState;
import ar.edu.unrc.dc.starfighter.model.GameStateType;
import ar.edu.unrc.dc.starfighter.model.commands.starfighterActCommands.PassCommand;
import ar.edu.unrc.dc.starfighter.model.entities.starfighter.Starfighter;
import ar.edu.unrc.dc.starfighter.model.exceptions.GameRuleException;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for PassCommand class.
 * 
 * This test suite validates that the PassCommand correctly enforces game rules
 * when the player chooses to pass their turn. The pass action allows the Starfighter
 * to skip their turn while gaining double regeneration, but it can only be executed
 * under valid game conditions.
 * 
 * The PassCommand allows the Starfighter to pass their turn, but only when:
 * - The game is actively being played (IN_GAME state)
 * - The Starfighter entity exists in the game world
 * 
 * Passing is a strategic choice - the player foregoes taking an action this turn
 * in exchange for recovering more health and energy through double regeneration.
 */
class PassCommandTest {

    @Test
    void testPassCommand_ThrowsException_WhenGameIsNotInProgress() {
        // Arrange: Player attempts to pass their turn before the game has started
        // This represents an invalid action - you cannot pass during setup phase
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        
        // The game is in the power equipment selection phase
        // No gameplay actions should be allowed during setup
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_POWER);
        
        EasyMock.replay(mockModel);
        
        PassCommand command = new PassCommand(mockModel);
        
        // Act & Assert: Attempting to pass should fail because game is not active
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        // Verify the error message clearly explains why pass is not allowed
        assertTrue(exception.getMessage().contains("Cannot pass. Game is not in progress."));
        
        EasyMock.verify(mockModel);
    }

    @Test
    void testPassCommand_ThrowsException_WhenStarfighterIsNotInitialized() {
        // Arrange: Set up a game state where the Starfighter entity is missing
        // This is a critical error - cannot pass a turn without a player entity
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        GameState mockGameState = EasyMock.createMock(GameState.class);
        
        // The game has started but the Starfighter doesn't exist
        // This could happen if there was a problem during game initialization
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.IN_GAME);
        EasyMock.expect(mockModel.getGameState()).andReturn(mockGameState);
        
        // Game state has no Starfighter - invalid state for gameplay
        EasyMock.expect(mockGameState.getStarfighter()).andReturn(null);
        
        EasyMock.replay(mockModel, mockGameState);
        
        PassCommand command = new PassCommand(mockModel);
        
        // Act & Assert: Cannot execute pass command without a Starfighter
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        // Verify the error message identifies the missing Starfighter
        assertTrue(exception.getMessage().contains("Starfighter is not initialized."));
        
        EasyMock.verify(mockModel, mockGameState);
    }
}
