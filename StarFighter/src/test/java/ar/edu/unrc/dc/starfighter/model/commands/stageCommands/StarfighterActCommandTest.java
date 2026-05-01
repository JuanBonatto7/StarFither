package ar.edu.unrc.dc.starfighter.model.commands.stageCommands;

import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.GameState;
import ar.edu.unrc.dc.starfighter.model.GameStateType;
import ar.edu.unrc.dc.starfighter.model.commands.Command;
import ar.edu.unrc.dc.starfighter.model.entities.starfighter.Starfighter;
import ar.edu.unrc.dc.starfighter.model.exceptions.GameRuleException;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests for StarfighterActCommand.
 * 
 * This command executes a player action and then checks if the starfighter
 * was destroyed during the action (e.g., moving into an enemy). If destroyed,
 * it changes the state to GAME_OVER.
 */
class StarfighterActCommandTest {

    @Test
    void testEjecutarAccionYStarfighterEsDestruido() throws GameRuleException {
        // Arrange: The starfighter performs an action that destroys it
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        GameState mockGameState = EasyMock.createMock(GameState.class);
        Starfighter mockStarfighter = EasyMock.createMock(Starfighter.class);
        Command mockPlayerCommand = EasyMock.createMock(Command.class);
        
        // The player command is executed
        mockPlayerCommand.execute();
        EasyMock.expectLastCall().once();
        
        // Verify state after action: starfighter was destroyed
        EasyMock.expect(mockModel.getGameState()).andReturn(mockGameState).times(1);
        EasyMock.expect(mockGameState.getStarfighter()).andReturn(mockStarfighter).times(1);
        EasyMock.expect(mockStarfighter.isDestroyed()).andReturn(true);
        
        // The game ends because the starfighter was destroyed
        mockModel.setState(GameStateType.GAME_OVER);
        EasyMock.expectLastCall().once();
        
        EasyMock.replay(mockModel, mockGameState, mockStarfighter, mockPlayerCommand);
        
        StarfighterActCommand command = new StarfighterActCommand(mockModel);
        command.setPlayerCommand(mockPlayerCommand);
        
        // Act: Execute the starfighter action
        command.execute();
        
        // Assert: Destruction was correctly verified and state changed to GAME_OVER
        EasyMock.verify(mockModel, mockGameState, mockStarfighter, mockPlayerCommand);
    }

    @Test
    void testEjecutarAccionYStarfighterSobrevive() throws GameRuleException {
        // Arrange: The starfighter performs an action but survives
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        GameState mockGameState = EasyMock.createMock(GameState.class);
        Starfighter mockStarfighter = EasyMock.createMock(Starfighter.class);
        Command mockPlayerCommand = EasyMock.createMock(Command.class);
        
        // The player command is executed
        mockPlayerCommand.execute();
        EasyMock.expectLastCall().once();
        
        // Verify state after action: starfighter is still alive
        EasyMock.expect(mockModel.getGameState()).andReturn(mockGameState).times(1);
        EasyMock.expect(mockGameState.getStarfighter()).andReturn(mockStarfighter).times(1);
        EasyMock.expect(mockStarfighter.isDestroyed()).andReturn(false);
        
        // setState(GAME_OVER) is NOT called because it's still alive
        
        EasyMock.replay(mockModel, mockGameState, mockStarfighter, mockPlayerCommand);
        
        StarfighterActCommand command = new StarfighterActCommand(mockModel);
        command.setPlayerCommand(mockPlayerCommand);
        
        // Act: Execute the starfighter action
        command.execute();
        
        // Assert: Action was executed without changing to GAME_OVER
        EasyMock.verify(mockModel, mockGameState, mockStarfighter, mockPlayerCommand);
    }

    @Test
    void testEjecutarAccionConGameStateOStarfighterNull() throws GameRuleException {
        // Arrange: Test null safety branches
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        Command mockPlayerCommand = EasyMock.createMock(Command.class);
        
        // The player command is executed
        mockPlayerCommand.execute();
        EasyMock.expectLastCall().once();
        
        // GameState is null (edge case)
        EasyMock.expect(mockModel.getGameState()).andReturn(null);
        
        // setState is NOT called because the check fails on the first null
        
        EasyMock.replay(mockModel, mockPlayerCommand);
        
        StarfighterActCommand command = new StarfighterActCommand(mockModel);
        command.setPlayerCommand(mockPlayerCommand);
        
        // Act: Execute action with null gameState
        command.execute();
        
        // Assert: No exception thrown, null is handled correctly
        EasyMock.verify(mockModel, mockPlayerCommand);
    }
}
