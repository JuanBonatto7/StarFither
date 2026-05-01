package ar.edu.unrc.dc.starfighter.model.commands.starfighterActCommands;

import ar.edu.unrc.dc.starfighter.model.Board;
import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.GameState;
import ar.edu.unrc.dc.starfighter.model.GameStateType;
import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.commands.starfighterActCommands.FireCommand;
import ar.edu.unrc.dc.starfighter.model.entities.starfighter.Starfighter;
import ar.edu.unrc.dc.starfighter.model.exceptions.GameRuleException;
import ar.edu.unrc.dc.starfighter.model.instructions.FireInstruction;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for FireCommand class.
 * 
 * This test suite ensures that the FireCommand properly validates all preconditions
 * before allowing the Starfighter to fire weapons. The command must throw
 * GameRuleException when any of the firing requirements are not met.
 * 
 * The FireCommand allows the Starfighter to fire projectiles, but only when:
 * - The game is in an active gameplay state (IN_GAME)
 * - The Starfighter entity exists in the game world
 * - The Starfighter has enough energy to cover the weapon's firing cost
 */
class FireCommandTest {

    @Test
    void testFireCommand_ThrowsException_WhenGameIsNotInProgress() {
        // Arrange: Set up a scenario where the player tries to fire before the game starts
        // This could happen if the player presses the fire button during setup phase
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        
        // The game is still in the equipment setup phase
        // Players should not be able to fire weapons during setup
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_ARMOUR);
        
        EasyMock.replay(mockModel);
        
        FireCommand command = new FireCommand(mockModel);
        
        // Act & Assert: Attempting to fire should be rejected because game hasn't started
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        // Verify the error message clearly states why firing is not allowed
        assertTrue(exception.getMessage().contains("Cannot fire. Game is not in progress."));
        
        EasyMock.verify(mockModel);
    }

    @Test
    void testFireCommand_ThrowsException_WhenStarfighterIsNotInitialized() {
        // Arrange: Set up a game where the Starfighter entity doesn't exist
        // This represents an invalid game state - there's no entity to fire weapons
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        GameState mockGameState = EasyMock.createMock(GameState.class);
        
        // The game has started, but somehow the Starfighter is missing
        // This could happen due to a bug in game initialization
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.IN_GAME);
        EasyMock.expect(mockModel.getGameState()).andReturn(mockGameState);
        
        // Game state returns null for Starfighter - invalid state
        EasyMock.expect(mockGameState.getStarfighter()).andReturn(null);
        
        EasyMock.replay(mockModel, mockGameState);
        
        FireCommand command = new FireCommand(mockModel);
        
        // Act & Assert: Cannot fire without a Starfighter entity
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        // Verify the error message identifies the missing Starfighter
        assertTrue(exception.getMessage().contains("Starfighter is not initialized."));
        
        EasyMock.verify(mockModel, mockGameState);
    }

    @Test
    void testFireCommand_ThrowsException_WhenStarfighterHasInsufficientEnergy() throws GameRuleException {
        // Arrange: The player tries to fire but the Starfighter has run out of energy
        // Each weapon has an energy cost per shot, and firing requires sufficient energy
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        GameState mockGameState = EasyMock.createMock(GameState.class);
        Starfighter mockStarfighter = EasyMock.createMock(Starfighter.class);
        Board mockBoard = EasyMock.createMock(Board.class);
        FireInstruction mockFireInstruction = EasyMock.createMock(FireInstruction.class);
        
        // Game is in progress with a valid Starfighter
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.IN_GAME);
        EasyMock.expect(mockModel.getGameState()).andReturn(mockGameState);
        EasyMock.expect(mockGameState.getStarfighter()).andReturn(mockStarfighter);
        
        // At the start of the turn, Starfighter regenerates some health/energy
        mockStarfighter.applyRegeneration();
        EasyMock.expectLastCall().once();
        
        // FireCommand needs the board and Starfighter position before validation
        EasyMock.expect(mockGameState.getBoard()).andReturn(mockBoard);
        Tuple<Integer, Integer> starfighterPosition = new Tuple<>(5, 5);
        EasyMock.expect(mockGameState.getStarfighterPosition()).andReturn(starfighterPosition);
        
        // The command gets the fire instruction from the Starfighter
        EasyMock.expect(mockStarfighter.getFireInstruction()).andReturn(mockFireInstruction);
        
        // The equipped weapon requires 5 energy to fire
        EasyMock.expect(mockStarfighter.getWeaponFireCost()).andReturn(5);
        
        // But the Starfighter only has 3 energy remaining
        // The player has used most of their energy for movement or other actions
        EasyMock.expect(mockStarfighter.getCurrentEnergy()).andReturn(3);
        
        EasyMock.replay(mockModel, mockGameState, mockStarfighter, mockBoard, mockFireInstruction);
        
        FireCommand command = new FireCommand(mockModel);
        
        // Act & Assert: Firing should fail due to insufficient energy
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        // Verify the error message explains the energy shortage
        assertTrue(exception.getMessage().contains("Not enough energy to complete fire."));
        
        EasyMock.verify(mockModel, mockGameState, mockStarfighter, mockBoard, mockFireInstruction);
    }
}
