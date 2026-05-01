package ar.edu.unrc.dc.starfighter.model.commands.starfighterActCommands;

import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.GameState;
import ar.edu.unrc.dc.starfighter.model.GameStateType;
import ar.edu.unrc.dc.starfighter.model.commands.starfighterActCommands.PowerCommand;
import ar.edu.unrc.dc.starfighter.model.entities.starfighter.Starfighter;
import ar.edu.unrc.dc.starfighter.model.exceptions.GameRuleException;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for PowerCommand class.
 * 
 * This test suite validates that the PowerCommand properly enforces all game rules
 * when the player attempts to use their special power. Special powers are unique
 * abilities that can turn the tide of battle, but they require specific conditions
 * to be met before they can be activated.
 * 
 * The PowerCommand allows the Starfighter to use their special power, but only when:
 * - The game state has been properly initialized
 * - The Starfighter entity exists in the game world
 * - The game is actively being played (IN_GAME state)
 * - The Starfighter has a power equipped (powers are optional equipment)
 * - If the power requires energy, the Starfighter has sufficient energy to activate it
 * 
 * Powers can be game-changing abilities like teleportation, orbital strikes, or
 * shield deployment. Some powers cost energy to use, while others may have different
 * costs (like health-based powers).
 */
class PowerCommandTest {

    @Test
    void testPowerCommand_ThrowsException_WhenGameStateIsNotInitialized() {
        // Arrange: Attempt to use power when the game state doesn't exist yet
        // This represents a fundamental error - the game world hasn't been created
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        
        // The model returns null for game state - the game hasn't been initialized
        // This could happen if someone tries to use a power before calling the play command
        EasyMock.expect(mockModel.getGameState()).andReturn(null);
        
        EasyMock.replay(mockModel);
        
        PowerCommand command = new PowerCommand(mockModel);
        
        // Act & Assert: Using power should fail because game state doesn't exist
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        // Verify the error message explains that game state is missing
        assertTrue(exception.getMessage().contains("Game state is not initialized."));
        
        EasyMock.verify(mockModel);
    }

    @Test
    void testPowerCommand_ThrowsException_WhenStarfighterIsNotInitialized() {
        // Arrange: The game state exists, but the Starfighter entity is missing
        // This is an invalid state - cannot use powers without a player entity
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        GameState mockGameState = EasyMock.createMock(GameState.class);
        
        // Game state exists but has no Starfighter
        EasyMock.expect(mockModel.getGameState()).andReturn(mockGameState);
        EasyMock.expect(mockGameState.getStarfighter()).andReturn(null);
        
        EasyMock.replay(mockModel, mockGameState);
        
        PowerCommand command = new PowerCommand(mockModel);
        
        // Act & Assert: Cannot activate power without a Starfighter entity
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        // Verify the error message identifies the missing Starfighter
        assertTrue(exception.getMessage().contains("Starfighter is not initialized."));
        
        EasyMock.verify(mockModel, mockGameState);
    }

    @Test
    void testPowerCommand_ThrowsException_WhenGameIsNotInProgress() throws GameRuleException {
        // Arrange: Player tries to use power during the game setup phase
        // Powers can only be used during active gameplay, not during setup
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        GameState mockGameState = EasyMock.createMock(GameState.class);
        Starfighter mockStarfighter = EasyMock.createMock(Starfighter.class);
        
        // Game state and Starfighter exist, but game hasn't started yet
        EasyMock.expect(mockModel.getGameState()).andReturn(mockGameState);
        EasyMock.expect(mockGameState.getStarfighter()).andReturn(mockStarfighter);
        
        // Starfighter regenerates at the start of their turn (even during invalid action attempts)
        mockStarfighter.applyRegeneration();
        EasyMock.expectLastCall().once();
        
        // The game is still in the engine selection phase
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_ENGINE);
        
        EasyMock.replay(mockModel, mockGameState, mockStarfighter);
        
        PowerCommand command = new PowerCommand(mockModel);
        
        // Act & Assert: Using power should fail during setup phase
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        // Verify the error message explains why power cannot be used yet
        assertTrue(exception.getMessage().contains("Cannot use power. Game is not in progress."));
        
        EasyMock.verify(mockModel, mockGameState, mockStarfighter);
    }

    @Test
    void testPowerCommand_ThrowsException_WhenNoPowerIsEquipped() throws GameRuleException {
        // Arrange: The player tries to use a power but hasn't equipped one
        // Powers are optional equipment - not all Starfighters have them equipped
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        GameState mockGameState = EasyMock.createMock(GameState.class);
        Starfighter mockStarfighter = EasyMock.createMock(Starfighter.class);
        
        // Game state is valid and Starfighter exists
        EasyMock.expect(mockModel.getGameState()).andReturn(mockGameState);
        EasyMock.expect(mockGameState.getStarfighter()).andReturn(mockStarfighter);
        
        mockStarfighter.applyRegeneration();
        EasyMock.expectLastCall().once();
        
        // Game is in progress - gameplay is active
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.IN_GAME);
        
        // But the Starfighter has no power equipped (player chose not to equip one)
        EasyMock.expect(mockStarfighter.isPowerNull()).andReturn(true);
        
        EasyMock.replay(mockModel, mockGameState, mockStarfighter);
        
        PowerCommand command = new PowerCommand(mockModel);
        
        // Act & Assert: Cannot use a power that doesn't exist
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        // Verify the error message explains that no power is equipped
        assertTrue(exception.getMessage().contains("Starfighter has no power equipped."));
        
        EasyMock.verify(mockModel, mockGameState, mockStarfighter);
    }

    @Test
    void testPowerCommand_ThrowsException_WhenInsufficientEnergyForEnergyBasedPower() throws GameRuleException {
        // Arrange: The player tries to use an energy-based power but lacks sufficient energy
        // Some powers require energy to activate (like Recall or Orbital Strike)
        // The player has used most of their energy for movement and firing
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        GameState mockGameState = EasyMock.createMock(GameState.class);
        Starfighter mockStarfighter = EasyMock.createMock(Starfighter.class);
        
        // Valid game state with Starfighter
        EasyMock.expect(mockModel.getGameState()).andReturn(mockGameState);
        EasyMock.expect(mockGameState.getStarfighter()).andReturn(mockStarfighter);
        
        mockStarfighter.applyRegeneration();
        EasyMock.expectLastCall().once();
        
        // Game is in progress
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.IN_GAME);
        
        // Starfighter has a power equipped
        EasyMock.expect(mockStarfighter.isPowerNull()).andReturn(false);
        
        // The equipped power requires energy to use (not health-based like Overcharge)
        EasyMock.expect(mockStarfighter.isPowerEnergyBased()).andReturn(true);
        
        // The power costs 8 energy to activate
        EasyMock.expect(mockStarfighter.getPowerCost()).andReturn(8);
        
        // But the Starfighter only has 5 energy remaining
        // They don't have enough energy to activate this power
        EasyMock.expect(mockStarfighter.getCurrentEnergy()).andReturn(5);
        
        EasyMock.replay(mockModel, mockGameState, mockStarfighter);
        
        PowerCommand command = new PowerCommand(mockModel);
        
        // Act & Assert: Power activation should fail due to insufficient energy
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        // Verify the error message explains the energy shortage
        assertTrue(exception.getMessage().contains("Not enough energy to use power."));
        
        EasyMock.verify(mockModel, mockGameState, mockStarfighter);
    }
}
