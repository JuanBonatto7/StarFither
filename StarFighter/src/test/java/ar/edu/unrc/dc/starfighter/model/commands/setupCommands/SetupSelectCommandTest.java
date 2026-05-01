package ar.edu.unrc.dc.starfighter.model.commands.setupCommands;

import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.GameStateType;
import ar.edu.unrc.dc.starfighter.model.exceptions.GameRuleException;
import org.easymock.EasyMock;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests para SetupSelectCommand.
 * 
 * El comando "select" permite al jugador elegir su equipamiento durante la fase de setup.
 * Como una historia: el jugador está configurando su nave, seleccionando entre diferentes
 * opciones de armas, armaduras, motores y poderes especiales. El comando verifica que
 * la opción existe y la guarda para cuando comience el juego.
 */
class SetupSelectCommandTest {

    @Test
    void testSeleccionarArmaValidaGuardaLaOpcion() throws GameRuleException {
        // Arrange: El jugador está en la pantalla de selección de armas
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        int opcionArma = 2; // El jugador quiere el arma #2
        
        // El jugador está en el estado de selección de armas
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_WEAPON);
        
        // El sistema verifica que el arma #2 existe en el catálogo
        String keyArma = "2";
        EasyMock.expect(mockModel.hasWeapon(keyArma)).andReturn(true);
        
        // El sistema guarda la selección del jugador
        mockModel.setSelectedWeaponIndex(opcionArma);
        EasyMock.expectLastCall().once();
        
        EasyMock.replay(mockModel);
        
        SetupSelectCommand command = new SetupSelectCommand(mockModel, opcionArma);
        
        // Act: El jugador confirma su elección de arma
        command.execute();
        
        // Assert: El sistema guardó correctamente la selección
        EasyMock.verify(mockModel);
    }

    @Test
    void testSeleccionarArmaduraValidaGuardaLaOpcion() throws GameRuleException {
        // Arrange: El jugador está eligiendo su armadura
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        int opcionArmadura = 3; // El jugador quiere la armadura pesada (#3)
        
        // El jugador está en el estado de selección de armadura
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_ARMOUR);
        
        // El sistema confirma que la armadura #3 está disponible
        String keyArmadura = "3";
        EasyMock.expect(mockModel.hasArmour(keyArmadura)).andReturn(true);
        
        // El sistema registra la elección del jugador
        mockModel.setSelectedArmourIndex(opcionArmadura);
        EasyMock.expectLastCall().once();
        
        EasyMock.replay(mockModel);
        
        SetupSelectCommand command = new SetupSelectCommand(mockModel, opcionArmadura);
        
        // Act: El jugador selecciona la armadura
        command.execute();
        
        // Assert: La armadura fue guardada
        EasyMock.verify(mockModel);
    }

    @Test
    void testSeleccionarMotorValidoGuardaLaOpcion() throws GameRuleException {
        // Arrange: El jugador está seleccionando el motor de su nave
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        int opcionMotor = 1; // El jugador elige el motor estándar (#1)
        
        // El jugador está en la pantalla de motores
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_ENGINE);
        
        // El sistema verifica que el motor #1 existe
        String keyMotor = "1";
        EasyMock.expect(mockModel.hasEngine(keyMotor)).andReturn(true);
        
        // El sistema guarda la selección
        mockModel.setSelectedEngineIndex(opcionMotor);
        EasyMock.expectLastCall().once();
        
        EasyMock.replay(mockModel);
        
        SetupSelectCommand command = new SetupSelectCommand(mockModel, opcionMotor);
        
        // Act: El jugador confirma el motor
        command.execute();
        
        // Assert: El motor fue guardado
        EasyMock.verify(mockModel);
    }

    @Test
    void testSeleccionarPoderValidoGuardaLaOpcion() throws GameRuleException {
        // Arrange: El jugador está eligiendo su poder especial
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        int opcionPoder = 4; // El jugador quiere el poder #4
        
        // El jugador está en la pantalla de poderes especiales
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_POWER);
        
        // El sistema verifica que el poder #4 está disponible
        String keyPoder = "4";
        EasyMock.expect(mockModel.hasPower(keyPoder)).andReturn(true);
        
        // El sistema registra la elección
        mockModel.setSelectedPowerIndex(opcionPoder);
        EasyMock.expectLastCall().once();
        
        EasyMock.replay(mockModel);
        
        SetupSelectCommand command = new SetupSelectCommand(mockModel, opcionPoder);
        
        // Act: El jugador selecciona el poder
        command.execute();
        
        // Assert: El poder fue guardado
        EasyMock.verify(mockModel);
    }

    @Test
    void testSeleccionarArmaInexistenteLanzaExcepcion() {
        // Arrange: El jugador intenta seleccionar un arma que no existe
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        int opcionInvalida = 99; // No existe el arma #99
        
        // El jugador está en la selección de armas
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_WEAPON);
        
        // El sistema busca el arma pero no la encuentra
        String keyInvalida = "99";
        EasyMock.expect(mockModel.hasWeapon(keyInvalida)).andReturn(false);
        
        EasyMock.replay(mockModel);
        
        SetupSelectCommand command = new SetupSelectCommand(mockModel, opcionInvalida);
        
        // Act & Assert: El sistema rechaza la selección inválida
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        assertTrue(exception.getMessage().contains("Invalid weapon option: " + opcionInvalida));
        
        EasyMock.verify(mockModel);
    }

    @Test
    void testSeleccionarArmaduraInexistenteLanzaExcepcion() {
        // Arrange: El jugador intenta elegir una armadura que no está en el catálogo
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        int opcionInvalida = 10;
        
        // El jugador está seleccionando armadura
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_ARMOUR);
        
        // La armadura #10 no existe
        String keyInvalida = "10";
        EasyMock.expect(mockModel.hasArmour(keyInvalida)).andReturn(false);
        
        EasyMock.replay(mockModel);
        
        SetupSelectCommand command = new SetupSelectCommand(mockModel, opcionInvalida);
        
        // Act & Assert: El comando falla con un mensaje claro
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        assertTrue(exception.getMessage().contains("Invalid armour option: " + opcionInvalida));
        
        EasyMock.verify(mockModel);
    }

    @Test
    void testSeleccionarConOpcionNegativaLanzaExcepcion() {
        // Arrange: El jugador intenta seleccionar con un número negativo
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        int opcionNegativa = -1;
        
        // El jugador está en cualquier pantalla de setup
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_WEAPON);
        
        EasyMock.replay(mockModel);
        
        SetupSelectCommand command = new SetupSelectCommand(mockModel, opcionNegativa);
        
        // Act & Assert: Los números negativos no son opciones válidas
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        assertTrue(exception.getMessage().contains("Option must be a positive number"));
        
        EasyMock.verify(mockModel);
    }

    @Test
    void testSeleccionarConOpcionCeroLanzaExcepcion() {
        // Arrange: El jugador intenta seleccionar la opción 0
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        int opcionCero = 0;
        
        // El jugador está configurando su motor
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_ENGINE);
        
        EasyMock.replay(mockModel);
        
        SetupSelectCommand command = new SetupSelectCommand(mockModel, opcionCero);
        
        // Act & Assert: La opción 0 no es válida (las opciones empiezan en 1)
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        assertTrue(exception.getMessage().contains("Option must be a positive number"));
        
        EasyMock.verify(mockModel);
    }

    @Test
    void testSeleccionarDesdeSummaryLanzaExcepcion() {
        // Arrange: El jugador está en la pantalla de resumen (ya no puede cambiar equipamiento)
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        int opcion = 1;
        
        // El jugador está viendo el resumen final antes de empezar
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_SUMMARY);
        
        EasyMock.replay(mockModel);
        
        SetupSelectCommand command = new SetupSelectCommand(mockModel, opcion);
        
        // Act & Assert: No se puede cambiar equipamiento desde el resumen
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        assertTrue(exception.getMessage().contains("Cannot select equipment. Not in equipment selection phase"));
        
        EasyMock.verify(mockModel);
    }

    @Test
    void testSeleccionarFueraDeSetupLanzaExcepcion() {
        // Arrange: El jugador intenta seleccionar equipamiento cuando el juego ya empezó
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        int opcion = 2;
        
        // El juego ya está en curso
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.IN_GAME);
        
        EasyMock.replay(mockModel);
        
        SetupSelectCommand command = new SetupSelectCommand(mockModel, opcion);
        
        // Act & Assert: No se puede cambiar equipamiento durante el juego
        GameRuleException exception = assertThrows(GameRuleException.class, () -> {
            command.execute();
        });
        
        assertTrue(exception.getMessage().contains("Cannot select equipment. Not in equipment selection phase"));
        
        EasyMock.verify(mockModel);
    }

    @Test
    void testCambiarOpcionConSetOption() throws GameRuleException {
        // Arrange: El jugador primero elige un arma, luego cambia de opinión
        GameModel mockModel = EasyMock.createMock(GameModel.class);
        int primeraOpcion = 1;
        int segundaOpcion = 3;
        
        // Primera selección
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_WEAPON);
        EasyMock.expect(mockModel.hasWeapon("1")).andReturn(true);
        mockModel.setSelectedWeaponIndex(primeraOpcion);
        EasyMock.expectLastCall().once();
        
        // Segunda selección (cambio de opinión)
        EasyMock.expect(mockModel.getState()).andReturn(GameStateType.SETUP_WEAPON);
        EasyMock.expect(mockModel.hasWeapon("3")).andReturn(true);
        mockModel.setSelectedWeaponIndex(segundaOpcion);
        EasyMock.expectLastCall().once();
        
        EasyMock.replay(mockModel);
        
        SetupSelectCommand command = new SetupSelectCommand(mockModel, primeraOpcion);
        
        // Act: El jugador selecciona, luego cambia de opinión
        command.execute();
        
        command.setOption(segundaOpcion);
        command.execute();
        
        // Assert: Ambas selecciones fueron procesadas
        EasyMock.verify(mockModel);
    }
}
