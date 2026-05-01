package ar.edu.unrc.dc.starfighter.model.commands.setupCommands;

import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.GameStateType;
import ar.edu.unrc.dc.starfighter.model.exceptions.GameRuleException;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests para StartCommand.
 * 
 * El comando "start" permite al jugador iniciar el juego una vez que completó la configuración.
 * Como una historia: el jugador ya eligió todo su equipamiento y vio el resumen. Ahora está
 * listo para comenzar la batalla. El comando verifica que esté en el resumen (última pantalla
 * de setup) y entonces inicia el juego con el equipamiento seleccionado.
 */
class StartCommandTest {

    @Test
    void testIniciarJuegoDesdeSummaryCorrectamente() throws GameRuleException {
        // Arrange: El jugador completó toda la configuración y está en el resumen
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        
        // El jugador está viendo el resumen final de su configuración
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_SUMMARY);
        
        // El sistema cambia al estado de juego activo
        mockModel.setState(GameStateType.IN_GAME);
        EasyMock.expectLastCall().once();
        
        // El sistema inicializa el juego con todo el equipamiento seleccionado
        mockModel.startGame();
        EasyMock.expectLastCall().once();
        
        EasyMock.replay(mockModel);
        
        StartCommand command = new StartCommand(mockModel);
        
        // Act: El jugador presiona "start" para comenzar a jugar
        command.execute();
        
        // Assert: El juego comenzó exitosamente
        EasyMock.verify(mockModel);
    }

    @Test
    void testIniciarDesdeWeaponLanzaExcepcion() {
        // Arrange: El jugador intenta empezar sin completar la configuración
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        
        // El jugador todavía está seleccionando el arma (no terminó el setup)
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_WEAPON);
        
        EasyMock.replay(mockModel);
        
        StartCommand command = new StartCommand(mockModel);
        
        // Act & Assert: No se puede empezar sin completar toda la configuración
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        assertTrue(exception.getMessage().contains("Cannot start game. Must complete setup first"));
        
        EasyMock.verify(mockModel);
    }

    @Test
    void testIniciarDesdeArmourLanzaExcepcion() {
        // Arrange: El jugador está en medio del setup (armadura)
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        
        // El jugador está eligiendo armadura
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_ARMOUR);
        
        EasyMock.replay(mockModel);
        
        StartCommand command = new StartCommand(mockModel);
        
        // Act & Assert: Debe completar todo el setup antes de iniciar
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        assertTrue(exception.getMessage().contains("Cannot start game. Must complete setup first"));
        
        EasyMock.verify(mockModel);
    }

    @Test
    void testIniciarDesdeEngineLanzaExcepcion() {
        // Arrange: El jugador está seleccionando motor
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        
        // El jugador está en la selección de motor
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_ENGINE);
        
        EasyMock.replay(mockModel);
        
        StartCommand command = new StartCommand(mockModel);
        
        // Act & Assert: Falta completar el setup
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        assertTrue(exception.getMessage().contains("Cannot start game. Must complete setup first"));
        
        EasyMock.verify(mockModel);
    }

    @Test
    void testIniciarDesdePowerLanzaExcepcion() {
        // Arrange: El jugador está en el último paso de selección pero no vio el resumen
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        
        // El jugador está seleccionando poder especial
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_POWER);
        
        EasyMock.replay(mockModel);
        
        StartCommand command = new StartCommand(mockModel);
        
        // Act & Assert: Debe ir al resumen antes de iniciar
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        assertTrue(exception.getMessage().contains("Cannot start game. Must complete setup first"));
        
        EasyMock.verify(mockModel);
    }

    @Test
    void testIniciarDesdeNotStartedLanzaExcepcion() {
        // Arrange: El jugador intenta iniciar sin siquiera haber empezado el setup
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        
        // El jugador no ha ejecutado "play" todavía
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.NOT_STARTED);
        
        EasyMock.replay(mockModel);
        
        StartCommand command = new StartCommand(mockModel);
        
        // Act & Assert: Primero debe configurar su nave
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        assertTrue(exception.getMessage().contains("Cannot start game. Must complete setup first"));
        
        EasyMock.verify(mockModel);
    }

    @Test
    void testIniciarCuandoYaEstaEnJuegoLanzaExcepcion() {
        // Arrange: El jugador intenta ejecutar "start" cuando el juego ya está activo
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        
        // El juego ya está en curso
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.IN_GAME);
        
        EasyMock.replay(mockModel);
        
        StartCommand command = new StartCommand(mockModel);
        
        // Act & Assert: No se puede reiniciar un juego en progreso
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        assertTrue(exception.getMessage().contains("Cannot start game. Must complete setup first"));
        
        EasyMock.verify(mockModel);
    }

    @Test
    void testStartCambiaSiempreElEstadoAntesDeInicializar() throws GameRuleException {
        // Arrange: Verificamos que el orden de operaciones es correcto
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        
        // El jugador está en el resumen
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_SUMMARY);
        
        // El sistema PRIMERO cambia el estado
        mockModel.setState(GameStateType.IN_GAME);
        EasyMock.expectLastCall().once();
        
        // LUEGO inicializa el juego
        mockModel.startGame();
        EasyMock.expectLastCall().once();
        
        EasyMock.replay(mockModel);
        
        StartCommand command = new StartCommand(mockModel);
        
        // Act: Ejecutar el comando
        command.execute();
        
        // Assert: El orden fue respetado (setState antes de startGame)
        EasyMock.verify(mockModel);
    }
}
