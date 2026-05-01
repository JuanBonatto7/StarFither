package ar.edu.unrc.dc.starfighter.model.commands.setupCommands;

import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.GameStateType;
import ar.edu.unrc.dc.starfighter.model.exceptions.GameRuleException;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests para SetupNextCommand.
 * 
 * El comando "setupNext" permite al jugador avanzar en la secuencia de configuración.
 * Como una historia: el jugador va configurando su nave paso a paso, seleccionando primero
 * el arma, luego la armadura, después el motor, luego el poder especial, y finalmente
 * ve un resumen. Si avanza más allá del resumen, el juego comienza directamente.
 */
class SetupNextCommandTest {

    @Test
    void testAvanzarUnPasoDesdeWeaponArmour() throws GameRuleException {
        // Arrange: El jugador está seleccionando su arma y quiere pasar a la armadura
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        
        // El jugador está en la selección de armas (primer paso)
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_WEAPON);
        
        // El sistema avanza al siguiente paso: armadura
        mockModel.setState(GameStateType.SETUP_ARMOUR);
        EasyMock.expectLastCall().once();
        
        EasyMock.replay(mockModel);
        
        SetupNextCommand command = new SetupNextCommand(mockModel);
        
        // Act: El jugador avanza un paso
        command.execute();
        
        // Assert: El jugador ahora está en la selección de armadura
        EasyMock.verify(mockModel);
    }

    @Test
    void testAvanzarUnPasoDesdeArmourEngine() throws GameRuleException {
        // Arrange: El jugador terminó de elegir su armadura y avanza al motor
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        
        // El jugador está en la selección de armadura
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_ARMOUR);
        
        // El sistema pasa a la selección de motor
        mockModel.setState(GameStateType.SETUP_ENGINE);
        EasyMock.expectLastCall().once();
        
        EasyMock.replay(mockModel);
        
        SetupNextCommand command = new SetupNextCommand(mockModel);
        
        // Act: Avanzar al siguiente paso
        command.execute();
        
        // Assert: Ahora está eligiendo motor
        EasyMock.verify(mockModel);
    }

    @Test
    void testAvanzarDosPasosDesdeWeaponEngine() throws GameRuleException {
        // Arrange: El jugador quiere saltarse la armadura y pasar directamente al motor
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        int pasos = 2; // Saltar dos pasos
        
        // El jugador está en la selección de armas
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_WEAPON);
        
        // El sistema salta la armadura y va directo al motor
        mockModel.setState(GameStateType.SETUP_ENGINE);
        EasyMock.expectLastCall().once();
        
        EasyMock.replay(mockModel);
        
        SetupNextCommand command = new SetupNextCommand(mockModel);
        command.setSteps(pasos);
        
        // Act: Avanzar dos pasos de golpe
        command.execute();
        
        // Assert: El jugador llegó directamente al motor
        EasyMock.verify(mockModel);
    }

    @Test
    void testAvanzarTresPasosDesdeWeaponPower() throws GameRuleException {
        // Arrange: El jugador salta varios pasos y va directo a la selección de poder
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        int pasos = 3;
        
        // El jugador está al principio (armas)
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_WEAPON);
        
        // El sistema salta armadura y motor, yendo directo a poder
        mockModel.setState(GameStateType.SETUP_POWER);
        EasyMock.expectLastCall().once();
        
        EasyMock.replay(mockModel);
        
        SetupNextCommand command = new SetupNextCommand(mockModel);
        command.setSteps(pasos);
        
        // Act: Saltar tres pasos
        command.execute();
        
        // Assert: Llegó a la selección de poder
        EasyMock.verify(mockModel);
    }

    @Test
    void testAvanzarDesdeSummaryIniciaElJuego() throws GameRuleException {
        // Arrange: El jugador está en el resumen y quiere empezar a jugar
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        
        // El jugador está viendo el resumen de su configuración
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_SUMMARY);
        
        // El sistema cambia al estado de juego activo
        mockModel.setState(GameStateType.IN_GAME);
        EasyMock.expectLastCall().once();
        
        // El sistema inicializa el juego con el equipamiento elegido
        mockModel.startGame();
        EasyMock.expectLastCall().once();
        
        EasyMock.replay(mockModel);
        
        SetupNextCommand command = new SetupNextCommand(mockModel);
        
        // Act: El jugador avanza desde el resumen
        command.execute();
        
        // Assert: El juego comenzó
        EasyMock.verify(mockModel);
    }

    @Test
    void testAvanzarVariosPassosMasAllaDeSummaryIniciaElJuego() throws GameRuleException {
        // Arrange: El jugador avanza tantos pasos que se salta el resumen
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        int pasosMuchos = 10; // Más pasos que estados de setup
        
        // El jugador está en armadura
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_ARMOUR);
        
        // El sistema detecta que se pasó del resumen e inicia el juego
        mockModel.setState(GameStateType.IN_GAME);
        EasyMock.expectLastCall().once();
        
        mockModel.startGame();
        EasyMock.expectLastCall().once();
        
        EasyMock.replay(mockModel);
        
        SetupNextCommand command = new SetupNextCommand(mockModel);
        command.setSteps(pasosMuchos);
        
        // Act: Avanzar muchos pasos
        command.execute();
        
        // Assert: El juego inició automáticamente
        EasyMock.verify(mockModel);
    }

    @Test
    void testAvanzarConPasosNegativosLanzaExcepcion() {
        // Arrange: El jugador intenta avanzar con un número negativo de pasos
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        int pasosNegativos = -1;
        
        // El jugador está en cualquier estado de setup
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_ENGINE);
        
        EasyMock.replay(mockModel);
        
        SetupNextCommand command = new SetupNextCommand(mockModel);
        command.setSteps(pasosNegativos);
        
        // Act & Assert: No se puede avanzar con pasos negativos
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        assertTrue(exception.getMessage().contains("Steps must be a positive number"));
        
        EasyMock.verify(mockModel);
    }

    @Test
    void testAvanzarConPasosCeroLanzaExcepcion() {
        // Arrange: El jugador intenta avanzar cero pasos (no tiene sentido)
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        int pasosCero = 0;
        
        // El jugador está en setup
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_POWER);
        
        EasyMock.replay(mockModel);
        
        SetupNextCommand command = new SetupNextCommand(mockModel);
        command.setSteps(pasosCero);
        
        // Act & Assert: Avanzar cero pasos no es válido
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        assertTrue(exception.getMessage().contains("Steps must be a positive number"));
        
        EasyMock.verify(mockModel);
    }

    @Test
    void testAvanzarFueraDeSetupLanzaExcepcion() {
        // Arrange: El jugador intenta avanzar cuando el juego ya empezó
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        
        // El juego ya está en curso
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.IN_GAME);
        
        EasyMock.replay(mockModel);
        
        SetupNextCommand command = new SetupNextCommand(mockModel);
        
        // Act & Assert: No se puede usar setupNext durante el juego
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        assertTrue(exception.getMessage().contains("Cannot advance setup. Not in setup phase"));
        
        EasyMock.verify(mockModel);
    }

    @Test
    void testAvanzarDesdeNotStartedLanzaExcepcion() {
        // Arrange: El jugador intenta avanzar antes de ejecutar "play"
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        
        // El juego no ha sido iniciado todavía
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.NOT_STARTED);
        
        EasyMock.replay(mockModel);
        
        SetupNextCommand command = new SetupNextCommand(mockModel);
        
        // Act & Assert: No se puede avanzar si no se ha empezado el setup
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        assertTrue(exception.getMessage().contains("Cannot advance setup. Not in setup phase"));
        
        EasyMock.verify(mockModel);
    }

    @Test
    void testAvanzarDesdePowerSummary() throws GameRuleException {
        // Arrange: El jugador terminó de seleccionar su poder y avanza al resumen
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        
        // El jugador está en la última selección (poder)
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_POWER);
        
        // El sistema muestra el resumen final
        mockModel.setState(GameStateType.SETUP_SUMMARY);
        EasyMock.expectLastCall().once();
        
        EasyMock.replay(mockModel);
        
        SetupNextCommand command = new SetupNextCommand(mockModel);
        
        // Act: Avanzar al resumen
        command.execute();
        
        // Assert: El jugador está en el resumen
        EasyMock.verify(mockModel);
    }
}
