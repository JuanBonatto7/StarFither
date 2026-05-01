package ar.edu.unrc.dc.starfighter.model.commands.setupCommands;

import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.GameStateType;
import ar.edu.unrc.dc.starfighter.model.exceptions.GameRuleException;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests para SetupBackCommand.
 * 
 * El comando "setupBack" permite al jugador retroceder en la configuración.
 * Como una historia: el jugador se arrepiente de una elección y quiere volver atrás
 * para cambiar algo. Puede retroceder uno o varios pasos. Si retrocede demasiado,
 * sale del setup y vuelve al estado inicial (NOT_STARTED).
 */
class SetupBackCommandTest {

    @Test
    void testRetrocederUnPasoDesdePowerEngine() throws GameRuleException {
        // Arrange: El jugador está eligiendo su poder pero quiere revisar el motor
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        
        // El jugador está en la selección de poder
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_POWER);
        
        // El sistema retrocede a la selección de motor
        mockModel.setState(GameStateType.SETUP_ENGINE);
        EasyMock.expectLastCall().once();
        
        EasyMock.replay(mockModel);
        
        SetupBackCommand command = new SetupBackCommand(mockModel);
        
        // Act: El jugador retrocede un paso
        command.execute();
        
        // Assert: Ahora está de vuelta en la selección de motor
        EasyMock.verify(mockModel);
    }

    @Test
    void testRetrocederUnPasoDesdeSummaryPower() throws GameRuleException {
        // Arrange: El jugador está en el resumen pero quiere cambiar su poder
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        
        // El jugador está viendo el resumen
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_SUMMARY);
        
        // El sistema retrocede a la selección de poder
        mockModel.setState(GameStateType.SETUP_POWER);
        EasyMock.expectLastCall().once();
        
        EasyMock.replay(mockModel);
        
        SetupBackCommand command = new SetupBackCommand(mockModel);
        
        // Act: Retroceder para cambiar el poder
        command.execute();
        
        // Assert: El jugador volvió a la selección de poder
        EasyMock.verify(mockModel);
    }

    @Test
    void testRetrocederDosPasosDesdeEngineWeapon() throws GameRuleException {
        // Arrange: El jugador está en motores pero quiere volver a cambiar el arma
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        int pasos = 2; // Retroceder dos pasos
        
        // El jugador está seleccionando motor
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_ENGINE);
        
        // El sistema salta la armadura y vuelve al arma
        mockModel.setState(GameStateType.SETUP_WEAPON);
        EasyMock.expectLastCall().once();
        
        EasyMock.replay(mockModel);
        
        SetupBackCommand command = new SetupBackCommand(mockModel);
        command.setSteps(pasos);
        
        // Act: Retroceder dos pasos
        command.execute();
        
        // Assert: El jugador volvió a la selección de arma
        EasyMock.verify(mockModel);
    }

    @Test
    void testRetrocederTresPasosDesdePoderWeapon() throws GameRuleException {
        // Arrange: El jugador quiere volver desde el poder hasta el arma
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        int pasos = 3;
        
        // El jugador está en poder (índice 3)
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_POWER);
        
        // El sistema retrocede hasta arma (índice 0: 3 - 3 = 0)
        mockModel.setState(GameStateType.SETUP_WEAPON);
        EasyMock.expectLastCall().once();
        
        EasyMock.replay(mockModel);
        
        SetupBackCommand command = new SetupBackCommand(mockModel);
        command.setSteps(pasos);
        
        // Act: Retroceder tres pasos
        command.execute();
        
        // Assert: El jugador está en arma
        EasyMock.verify(mockModel);
    }

    @Test
    void testRetrocederDesdeWeaponSaleDelSetup() throws GameRuleException {
        // Arrange: El jugador está en el primer paso y retrocede, saliendo del setup
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        
        // El jugador está en la primera pantalla de setup (arma)
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_WEAPON);
        
        // El sistema sale del setup y vuelve al estado inicial
        mockModel.setState(GameStateType.NOT_STARTED);
        EasyMock.expectLastCall().once();
        
        EasyMock.replay(mockModel);
        
        SetupBackCommand command = new SetupBackCommand(mockModel);
        
        // Act: Retroceder desde el primer paso
        command.execute();
        
        // Assert: El jugador canceló el setup
        EasyMock.verify(mockModel);
    }

    @Test
    void testRetrocederMuchosPasosDesdeArmourSaleDelSetup() throws GameRuleException {
        // Arrange: El jugador retrocede tantos pasos que sale del setup
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        int pasosMuchos = 10; // Más pasos que estados de setup
        
        // El jugador está en armadura
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_ARMOUR);
        
        // El sistema detecta que se pasó del inicio y cancela el setup
        mockModel.setState(GameStateType.NOT_STARTED);
        EasyMock.expectLastCall().once();
        
        EasyMock.replay(mockModel);
        
        SetupBackCommand command = new SetupBackCommand(mockModel);
        command.setSteps(pasosMuchos);
        
        // Act: Retroceder demasiado
        command.execute();
        
        // Assert: El setup fue cancelado
        EasyMock.verify(mockModel);
    }

    @Test
    void testRetrocederConPasosNegativosLanzaExcepcion() {
        // Arrange: El jugador intenta retroceder con un número negativo
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        int pasosNegativos = -2;
        
        // El jugador está en cualquier estado de setup
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_ENGINE);
        
        EasyMock.replay(mockModel);
        
        SetupBackCommand command = new SetupBackCommand(mockModel);
        command.setSteps(pasosNegativos);
        
        // Act & Assert: No se puede retroceder con pasos negativos
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        assertTrue(exception.getMessage().contains("Steps must be a positive number"));
        
        EasyMock.verify(mockModel);
    }

    @Test
    void testRetrocederConPasosCeroLanzaExcepcion() {
        // Arrange: El jugador intenta retroceder cero pasos
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        int pasosCero = 0;
        
        // El jugador está en setup
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_SUMMARY);
        
        EasyMock.replay(mockModel);
        
        SetupBackCommand command = new SetupBackCommand(mockModel);
        command.setSteps(pasosCero);
        
        // Act & Assert: Retroceder cero pasos no tiene sentido
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        assertTrue(exception.getMessage().contains("Steps must be a positive number"));
        
        EasyMock.verify(mockModel);
    }

    @Test
    void testRetrocederFueraDeSetupLanzaExcepcion() {
        // Arrange: El jugador intenta retroceder cuando el juego ya empezó
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        
        // El juego ya está en curso
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.IN_GAME);
        
        EasyMock.replay(mockModel);
        
        SetupBackCommand command = new SetupBackCommand(mockModel);
        
        // Act & Assert: No se puede retroceder durante el juego
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        assertTrue(exception.getMessage().contains("Cannot go back in setup. Not in setup phase"));
        
        EasyMock.verify(mockModel);
    }

    @Test
    void testRetrocederDesdeNotStartedLanzaExcepcion() {
        // Arrange: El jugador intenta retroceder antes de empezar el setup
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        
        // El juego no ha sido iniciado
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.NOT_STARTED);
        
        EasyMock.replay(mockModel);
        
        SetupBackCommand command = new SetupBackCommand(mockModel);
        
        // Act & Assert: No se puede retroceder si no se está en setup
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        assertTrue(exception.getMessage().contains("Cannot go back in setup. Not in setup phase"));
        
        EasyMock.verify(mockModel);
    }

    @Test
    void testRetrocederUnPasoDesdeArmourWeapon() throws GameRuleException {
        // Arrange: El jugador está en armadura y quiere volver a armas
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        
        // El jugador está en la selección de armadura
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_ARMOUR);
        
        // El sistema retrocede a armas
        mockModel.setState(GameStateType.SETUP_WEAPON);
        EasyMock.expectLastCall().once();
        
        EasyMock.replay(mockModel);
        
        SetupBackCommand command = new SetupBackCommand(mockModel);
        
        // Act: Retroceder un paso
        command.execute();
        
        // Assert: El jugador está de vuelta en armas
        EasyMock.verify(mockModel);
    }

    @Test
    void testRetrocederDesdeSummaryConVariosPassos() throws GameRuleException {
        // Arrange: El jugador está en el resumen y retrocede varios pasos
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        int pasos = 4; // Retroceder 4 pasos desde el resumen
        
        // El jugador está en el resumen (índice 4)
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_SUMMARY);
        
        // El sistema retrocede al primer paso (arma, índice 0)
        mockModel.setState(GameStateType.SETUP_WEAPON);
        EasyMock.expectLastCall().once();
        
        EasyMock.replay(mockModel);
        
        SetupBackCommand command = new SetupBackCommand(mockModel);
        command.setSteps(pasos);
        
        // Act: Retroceder 4 pasos
        command.execute();
        
        // Assert: El jugador volvió al principio del setup
        EasyMock.verify(mockModel);
    }
}
