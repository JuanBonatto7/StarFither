package ar.edu.unrc.dc.starfighter.model.commands.setupCommands;

import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.GameStateType;
import ar.edu.unrc.dc.starfighter.model.exceptions.GameRuleException;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests para PlayCommand.
 * 
 * El comando "play" permite iniciar la fase de setup desde el estado NOT_STARTED.
 * Como una historia: el jugador quiere comenzar un nuevo juego, entonces ejecuta
 * el comando "play" con las dimensiones del tablero, y el juego debe pasar
 * al primer estado de configuración (SETUP_WEAPON).
 */
class PlayCommandTest {

    @Test
    void testPlayIniciaNuevoJuegoCorrectamente() throws GameRuleException {
        // Arrange: Preparamos un modelo en estado NOT_STARTED con dimensiones válidas
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        int filas = 10;
        int columnas = 30;
        
        // El jugador está en el estado inicial (no ha comenzado el juego)
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.NOT_STARTED);
        
        // El jugador ingresa las dimensiones del tablero y el juego las guarda
        mockModel.setBoardDimensions(filas, columnas);
        EasyMock.expectLastCall().once();
        
        // El juego cambia al primer estado de configuración: selección de arma
        mockModel.setState(GameStateType.SETUP_WEAPON);
        EasyMock.expectLastCall().once();
        
        EasyMock.replay(mockModel);
        
        PlayCommand command = new PlayCommand(mockModel, filas, columnas);
        
        // Act: El jugador ejecuta el comando play para iniciar el juego
        command.execute();
        
        // Assert: Verificamos que se llamaron todos los métodos esperados
        EasyMock.verify(mockModel);
    }

    @Test
    void testPlayConDimensionesNegativasLanzaExcepcion() {
        // Arrange: El jugador intenta crear un tablero con filas negativas
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        int filasInvalidas = -5;
        int columnas = 30;
        
        // El juego está en el estado inicial
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.NOT_STARTED);
        
        EasyMock.replay(mockModel);
        
        PlayCommand command = new PlayCommand(mockModel, filasInvalidas, columnas);
        
        // Act & Assert: El comando debe lanzar una excepción porque las dimensiones son inválidas
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        // Verificamos que el mensaje de error explica el problema
        assertTrue(exception.getMessage().contains("Board dimensions must be positive values"));
        
        EasyMock.verify(mockModel);
    }

    @Test
    void testPlayConColumnasNegativasLanzaExcepcion() {
        // Arrange: El jugador intenta crear un tablero con columnas negativas
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        int filas = 10;
        int columnasInvalidas = -15;
        
        // El juego está en el estado inicial
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.NOT_STARTED);
        
        EasyMock.replay(mockModel);
        
        PlayCommand command = new PlayCommand(mockModel, filas, columnasInvalidas);
        
        // Act & Assert: El comando debe rechazar columnas negativas
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        assertTrue(exception.getMessage().contains("Board dimensions must be positive values"));
        
        EasyMock.verify(mockModel);
    }

    @Test
    void testPlayConDimensionesCeroLanzaExcepcion() {
        // Arrange: El jugador intenta crear un tablero sin filas ni columnas (cero)
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        int filasInvalidas = 0;
        int columnasInvalidas = 0;
        
        // El juego está en el estado inicial
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.NOT_STARTED);
        
        EasyMock.replay(mockModel);
        
        PlayCommand command = new PlayCommand(mockModel, filasInvalidas, columnasInvalidas);
        
        // Act & Assert: Un tablero de 0x0 no tiene sentido y debe ser rechazado
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        assertTrue(exception.getMessage().contains("Board dimensions must be positive values"));
        
        EasyMock.verify(mockModel);
    }

    @Test
    void testPlayCuandoJuegoYaEstaEnProgresoLanzaExcepcion() {
        // Arrange: El jugador intenta ejecutar "play" cuando ya está jugando
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        int filas = 10;
        int columnas = 30;
        
        // El juego ya está en progreso (en el estado IN_GAME)
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.IN_GAME);
        
        EasyMock.replay(mockModel);
        
        PlayCommand command = new PlayCommand(mockModel, filas, columnas);
        
        // Act & Assert: No se puede reiniciar el juego mientras está en progreso
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        assertTrue(exception.getMessage().contains("Cannot start setup. Game is already in progress"));
        
        EasyMock.verify(mockModel);
    }

    @Test
    void testPlayCuandoEstaEnSetupLanzaExcepcion() {
        // Arrange: El jugador intenta ejecutar "play" cuando ya está en fase de setup
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        int filas = 10;
        int columnas = 30;
        
        // El juego ya está en la fase de configuración de armadura
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_ARMOUR);
        
        EasyMock.replay(mockModel);
        
        PlayCommand command = new PlayCommand(mockModel, filas, columnas);
        
        // Act & Assert: No se puede volver a empezar el setup si ya estamos en él
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        assertTrue(exception.getMessage().contains("Cannot start setup. Game is already in progress"));
        
        EasyMock.verify(mockModel);
    }

    @Test
    void testPlayConDimensionesGrandesPermitidas() throws GameRuleException {
        // Arrange: El jugador quiere crear un tablero muy grande (pero válido)
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        int filasGrandes = 100;
        int columnasGrandes = 200;
        
        // El juego está listo para comenzar
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.NOT_STARTED);
        
        // El juego acepta dimensiones grandes
        mockModel.setBoardDimensions(filasGrandes, columnasGrandes);
        EasyMock.expectLastCall().once();
        
        mockModel.setState(GameStateType.SETUP_WEAPON);
        EasyMock.expectLastCall().once();
        
        EasyMock.replay(mockModel);
        
        PlayCommand command = new PlayCommand(mockModel, filasGrandes, columnasGrandes);
        
        // Act: El comando se ejecuta sin problemas
        command.execute();
        
        // Assert: El juego acepta tableros grandes
        EasyMock.verify(mockModel);
    }
}
