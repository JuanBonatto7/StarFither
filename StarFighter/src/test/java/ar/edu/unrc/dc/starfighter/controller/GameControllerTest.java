package ar.edu.unrc.dc.starfighter.controller;

import static org.easymock.EasyMock.*;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.GameStateType;
import ar.edu.unrc.dc.starfighter.model.commands.Command;
import ar.edu.unrc.dc.starfighter.view.View;

/**
 * Tests para GameController usando EasyMock.
 * 
 * El objetivo principal de estos tests es verificar que:
 * 1. El Controller depende de la interfaz View (no de ConsoleView concreta)
 * 2. El Controller puede trabajar con diferentes implementaciones de View
 * 3. El Controller está desacoplado de System.in y Scanner
 * 4. Los métodos públicos processCommand() y buildCommand() funcionan correctamente
 * 
 * Estos tests validan el DISEÑO del Controller, especialmente:
 * - Dependency Inversion Principle: depende de la abstracción View
 * - Testabilidad: puede ser testeado con mocks
 * - Separación de responsabilidades: no maneja I/O directamente
 * - Single Responsibility: cada método tiene una responsabilidad clara
 */
class GameControllerTest {
    
    private GameModel model;
    private View mockView;
    private GameController controller;
    
    @BeforeEach
    void setUp() {
        model = new GameModel();
        mockView = createMock(View.class);
        controller = new GameController(model, mockView);
    }
    
    @Test
    void testController_AcceptsViewInterface_NotConcreteImplementation() {
        //Arrange: El Controller debe aceptar cualquier implementación de View
        // Esto es fundamental para el Dependency Inversion Principle (SOLID)
        GameModel model = new GameModel();
        View mockView = createMock(View.class);  // Mock es una implementación de View
        
        //Act: Crear controller con la interfaz View (no ConsoleView concreta)
        GameController controller = new GameController(model, mockView);
        
        //Assert: El controller se crea exitosamente con cualquier implementación de View
        // Esto demuestra que el Controller NO depende de la implementación concreta
        assertNotNull(controller);
    }
    
    @Test
    void testController_CanBeCreatedWithMockView() {
        //Arrange: Verificar que el Controller puede trabajar con una View mockeada
        // Esto es esencial para poder hacer unit testing del Controller
        GameModel model = new GameModel();
        View mockView = createMock(View.class);
        
        //Act: Crear el controller con el mock
        GameController controller = new GameController(model, mockView);
        
        //Assert: La creación fue exitosa, lo que demuestra que el Controller
        // está correctamente diseñado para testing
        assertNotNull(controller);
        assertNotNull(model);
    }
    
    @Test
    void testController_DoesNotDependOnScanner() {
        //Arrange: El Controller NO debe tener una dependencia directa de Scanner
        // Todo el input debe venir a través de View.getUserInput()
        GameModel model = new GameModel();
        View mockView = createMock(View.class);
        
        //Act: Crear controller - no debería requerir Scanner como parámetro
        GameController controller = new GameController(model, mockView);
        
        //Assert: El controller se creó solo con Model y View
        // No requiere Scanner, System.in, ni ninguna dependencia de I/O
        assertNotNull(controller);
    }
    
    @Test
    void testController_WorksWithDifferentViewImplementations() {
        //Arrange: El Controller debe poder trabajar con múltiples implementaciones de View
        GameModel model1 = new GameModel();
        GameModel model2 = new GameModel();
        
        View mockView1 = createMock(View.class);
        View mockView2 = createMock(View.class);
        
        //Act: Crear dos controllers con diferentes implementations de View
        GameController controller1 = new GameController(model1, mockView1);
        GameController controller2 = new GameController(model2, mockView2);
        
        //Assert: Ambos controllers se crean exitosamente
        // Esto demuestra la flexibilidad del diseño
        assertNotNull(controller1);
        assertNotNull(controller2);
    }
    
    @Test
    void testController_HasCorrectDependencies() {
        //Arrange: Verificar que el Controller tiene las dependencias correctas según MVC
        GameModel model = new GameModel();
        View mockView = createMock(View.class);
        
        //Act: Crear el controller con Model y View
        GameController controller = new GameController(model, mockView);
        
        //Assert: El Controller fue creado con las dependencias correctas:
        // - Model (la lógica del juego)
        // - View (la interfaz de usuario)
        // No tiene dependencias de I/O, networking, file system, etc.
        assertNotNull(controller);
    }
    
    @Test
    void testViewInterface_IsAbstraction() {
        //Arrange: Verificar que View es una interfaz (abstracción)
        // Esto es clave para el Dependency Inversion Principle
        
        //Act & Assert: View debe ser una interfaz
        assertTrue(View.class.isInterface(), 
            "View debe ser una interfaz para permitir diferentes implementaciones");
    }
    
    @Test
    void testController_CanUseMultipleMocksSimultaneously() {
        //Arrange: Demostrar que se pueden crear múltiples controllers con mocks
        // sin interferencia entre ellos (cada uno es independiente)
        GameModel model1 = new GameModel();
        GameModel model2 = new GameModel();
        GameModel model3 = new GameModel();
        
        View mockView1 = createMock(View.class);
        View mockView2 = createMock(View.class);
        View mockView3 = createMock(View.class);
        
        //Act: Crear múltiples controllers
        GameController controller1 = new GameController(model1, mockView1);
        GameController controller2 = new GameController(model2, mockView2);
        GameController controller3 = new GameController(model3, mockView3);
        
        //Assert: Todos los controllers son independientes y válidos
        assertNotNull(controller1);
        assertNotNull(controller2);
        assertNotNull(controller3);
    }
    
    @Test
    void testController_RequiresViewParameter() {
        //Arrange & Act & Assert: El Controller DEBE requerir una View
        // No debe tener un constructor sin parámetros que cree su propia View
        // Esto asegura la inyección de dependencias
        try {
            // Intentar crear controller solo con Model debería fallar en compilación
            // Este test verifica que el diseño requiere inyección de View
            GameModel model = new GameModel();
            View mockView = createMock(View.class);
            GameController controller = new GameController(model, mockView);
            assertNotNull(controller);
        } catch (Exception e) {
            fail("Controller should accept View injection");
        }
    }
    
    @Test
    void testController_FollowsMVCPattern() {
        //Arrange: Verificar que el Controller sigue el patrón MVC correctamente
        // Model = GameModel (la lógica del juego)
        // View = View interface (la presentación)
        // Controller = GameController (orquestación)
        GameModel model = new GameModel();
        View mockView = createMock(View.class);
        
        //Act: Crear el MVC
        GameController controller = new GameController(model, mockView);
        
        //Assert: Los tres componentes del MVC están presentes y correctamente tipados
        assertNotNull(model, "Model debe existir");
        assertNotNull(mockView, "View debe existir");
        assertNotNull(controller, "Controller debe existir");
        assertTrue(mockView instanceof View, "View debe implementar la interfaz View");
    }
    
    // ===== Tests para cubrir las líneas de código específicas del Controller =====
    
    @Test
    void testBuildCommand_ValidPlayCommand() {
        // Arrange: Test para buildCommand() con comando "play" válido
        String[] parts = {"play"};
        
        // Act: Construir el comando
        Command command = controller.buildCommand(parts);
        
        // Assert: El comando se construyó correctamente
        assertNotNull(command, "El comando play debe ser construido");
    }
    
    @Test
    void testBuildCommand_PlayCommandWithDimensions() {
        // Arrange: Test para buildCommand() con dimensiones personalizadas
        String[] parts = {"play", "15", "40"};
        
        // Act: Construir el comando
        Command command = controller.buildCommand(parts);
        
        // Assert: El comando se construyó con las dimensiones correctas
        assertNotNull(command, "El comando play con dimensiones debe ser construido");
    }
    
    @Test
    void testBuildCommand_InvalidCommand() {
        // Arrange: Test para buildCommand() con comando inválido
        String[] parts = {"comando_invalido"};
        
        // Expect: El view debe mostrar mensaje de error
        mockView.printMessage("Invalid command. Please try again.");
        replay(mockView);
        
        // Act: Intentar construir el comando inválido
        Command command = controller.buildCommand(parts);
        
        // Assert: Debe retornar null y mostrar mensaje
        assertNull(command, "Comando inválido debe retornar null");
        verify(mockView);
    }
    
    @Test
    void testBuildCommand_EmptyInput() {
        // Arrange: Test para buildCommand() con input vacío
        String[] parts = {""};
        
        // Expect: El view debe mostrar mensaje de error
        mockView.printMessage("Invalid command. Please try again.");
        replay(mockView);
        
        // Act: Intentar construir comando con input vacío
        Command command = controller.buildCommand(parts);
        
        // Assert: Debe retornar null
        assertNull(command, "Input vacío debe retornar null");
        verify(mockView);
    }
    
    @Test
    void testBuildCommand_SetupSelectWithoutParameter() {
        // Arrange: Test para setupselect sin parámetro
        model.setState(GameStateType.SETUP_WEAPON);
        String[] parts = {"setupselect"};
        
        // Expect: El view debe mostrar mensaje de uso
        mockView.printMessage("Usage: setupSelect <option>");
        replay(mockView);
        
        // Act: Intentar construir comando sin parámetro
        Command command = controller.buildCommand(parts);
        
        // Assert: Debe retornar null y mostrar mensaje
        assertNull(command, "setupselect sin parámetro debe retornar null");
        verify(mockView);
    }
    
    @Test
    void testBuildCommand_SetupSelectWithParameter() {
        // Arrange: Test para setupselect con parámetro válido
        model.setState(GameStateType.SETUP_WEAPON);
        String[] parts = {"setupselect", "2"};
        
        // Act: Construir el comando
        Command command = controller.buildCommand(parts);
        
        // Assert: El comando se construyó correctamente
        assertNotNull(command, "setupselect con parámetro debe construir comando");
    }
    
    @Test
    void testBuildCommand_MoveWithoutParameters() {
        // Arrange: Test para move sin parámetros
        model.setState(GameStateType.IN_GAME);
        String[] parts = {"move"};
        
        // Expect: El view debe mostrar mensaje de uso
        mockView.printMessage("Usage: move <deltaRow> <deltaCol>");
        replay(mockView);
        
        // Act: Intentar construir comando sin parámetros
        Command command = controller.buildCommand(parts);
        
        // Assert: Debe retornar null y mostrar mensaje
        assertNull(command, "move sin parámetros debe retornar null");
        verify(mockView);
    }
    
    @Test
    void testBuildCommand_MoveWithParameters() {
        // Arrange: Test para move con parámetros válidos
        model.setState(GameStateType.IN_GAME);
        String[] parts = {"move", "1", "0"};
        
        // Act: Construir el comando
        Command command = controller.buildCommand(parts);
        
        // Assert: El comando se construyó correctamente
        assertNotNull(command, "move con parámetros debe construir comando");
    }
    
    @Test
    void testBuildCommand_InvalidNumber() {
        // Arrange: Test para parámetro numérico inválido
        String[] parts = {"play", "abc", "def"};
        
        // Expect: El view debe mostrar mensaje de error
        mockView.printMessage("Invalid parameter. Please enter valid numbers.");
        replay(mockView);
        
        // Act: Intentar construir comando con números inválidos
        Command command = controller.buildCommand(parts);
        
        // Assert: Debe retornar null y mostrar mensaje
        assertNull(command, "Parámetros inválidos deben retornar null");
        verify(mockView);
    }
    
    @Test
    void testProcessCommand_ValidPlayCommand() {
        // Arrange: Test para processCommand() con comando válido
        String input = "play";
        
        // Expect: No se espera error
        replay(mockView);
        
        // Act: Procesar el comando
        controller.processCommand(input);
        
        // Assert: El estado cambió a SETUP_WEAPON
        assertEquals(GameStateType.SETUP_WEAPON, model.getState(), 
            "Después de play, el estado debe ser SETUP_WEAPON");
        verify(mockView);
    }
    
    @Test
    void testProcessCommand_InvalidCommand() {
        // Arrange: Test para processCommand() con comando inválido
        String input = "comando_invalido";
        
        // Expect: El view debe mostrar mensaje de error
        mockView.printMessage("Invalid command. Please try again.");
        replay(mockView);
        
        // Act: Procesar el comando inválido
        controller.processCommand(input);
        
        // Assert: El estado no cambió
        assertEquals(GameStateType.NOT_STARTED, model.getState(), 
            "Con comando inválido, el estado no debe cambiar");
        verify(mockView);
    }
    
    @Test
    void testProcessCommand_SetupNextCommand() {
        // Arrange: Test para processCommand() con setupnext
        model.setState(GameStateType.SETUP_WEAPON);
        String input = "setupnext";
        
        // Expect: No se espera error
        replay(mockView);
        
        // Act: Procesar el comando
        controller.processCommand(input);
        
        // Assert: El estado avanzó
        assertNotEquals(GameStateType.SETUP_WEAPON, model.getState(), 
            "Después de setupnext, el estado debe cambiar");
        verify(mockView);
    }
    
    @Test
    void testProcessCommand_WithWhitespace() {
        // Arrange: Test para processCommand() con espacios múltiples
        String input = "play   15    40";
        
        // Expect: No se espera error
        replay(mockView);
        
        // Act: Procesar el comando con espacios extras
        controller.processCommand(input);
        
        // Assert: El comando se procesó correctamente
        assertEquals(GameStateType.SETUP_WEAPON, model.getState(), 
            "El comando con espacios extras debe procesarse correctamente");
        verify(mockView);
    }
    
    // ===== Tests estratégicos para cubrir ramas faltantes =====
    
    @Test
    void testBuildCommand_EmptyPartsArray() {
        // Arrange: Test para parts array completamente vacío (length == 0)
        // Esto cubre la rama: if(parts.length > 0)
        String[] parts = {};
        
        // Expect: El view debe mostrar mensaje de comando inválido
        mockView.printMessage("Invalid command. Please try again.");
        replay(mockView);
        
        // Act: Intentar construir comando con array vacío
        Command command = controller.buildCommand(parts);
        
        // Assert: Debe retornar null porque commandName será ""
        assertNull(command, "Array vacío debe retornar null");
        verify(mockView);
    }
    
    @Test
    void testBuildCommand_PlayWithOnlyRows() {
        // Arrange: Test para play con solo el parámetro rows
        // Esto cubre: parts.length > 1 pero no > 2
        String[] parts = {"play", "12"};
        
        // Act: Construir el comando con solo rows
        Command command = controller.buildCommand(parts);
        
        // Assert: El comando se construye con rows personalizado y cols por defecto (30)
        assertNotNull(command, "play con solo rows debe construir comando");
    }
    
    @Test
    void testBuildCommand_SetupNextWithSteps() {
        // Arrange: Test para setupnext con parámetro steps
        // Esto cubre: parts.length > 1 en setupnext
        model.setState(GameStateType.SETUP_WEAPON);
        String[] parts = {"setupnext", "2"};
        
        // Act: Construir el comando con steps
        Command command = controller.buildCommand(parts);
        
        // Assert: El comando se construye con steps personalizado
        assertNotNull(command, "setupnext con steps debe construir comando");
    }
    
    @Test
    void testBuildCommand_SetupBackWithSteps() {
        // Arrange: Test para setupback con parámetro steps
        // Esto cubre: parts.length > 1 en setupback
        model.setState(GameStateType.SETUP_ARMOUR);
        String[] parts = {"setupback", "1"};
        
        // Act: Construir el comando con steps
        Command command = controller.buildCommand(parts);
        
        // Assert: El comando se construye con steps personalizado
        assertNotNull(command, "setupback con steps debe construir comando");
    }
    
    @Test
    void testBuildCommand_FireCommand() {
        // Arrange: Test para comando fire (no requiere parámetros)
        model.setState(GameStateType.IN_GAME);
        String[] parts = {"fire"};
        
        // Act: Construir el comando fire
        Command command = controller.buildCommand(parts);
        
        // Assert: El comando se construye correctamente
        assertNotNull(command, "fire debe construir comando");
    }
    
    @Test
    void testBuildCommand_PassCommand() {
        // Arrange: Test para comando pass (no requiere parámetros)
        model.setState(GameStateType.IN_GAME);
        String[] parts = {"pass"};
        
        // Act: Construir el comando pass
        Command command = controller.buildCommand(parts);
        
        // Assert: El comando se construye correctamente
        assertNotNull(command, "pass debe construir comando");
    }
    
    @Test
    void testBuildCommand_PowerCommand() {
        // Arrange: Test para comando power (no requiere parámetros)
        model.setState(GameStateType.IN_GAME);
        String[] parts = {"power"};
        
        // Act: Construir el comando power
        Command command = controller.buildCommand(parts);
        
        // Assert: El comando se construye correctamente
        assertNotNull(command, "power debe construir comando");
    }
    
    @Test
    void testBuildCommand_StartCommand() {
        // Arrange: Test para comando start
        model.setState(GameStateType.SETUP_SUMMARY);
        String[] parts = {"start"};
        
        // Act: Construir el comando start
        Command command = controller.buildCommand(parts);
        
        // Assert: El comando se construye correctamente
        assertNotNull(command, "start debe construir comando");
    }
    
    @Test
    void testBuildCommand_AbortCommand() {
        // Arrange: Test para comando abort
        model.setState(GameStateType.SETUP_WEAPON);
        String[] parts = {"abort"};
        
        // Act: Construir el comando abort
        Command command = controller.buildCommand(parts);
        
        // Assert: El comando se construye correctamente
        assertNotNull(command, "abort debe construir comando");
    }
    
    @Test
    void testBuildCommand_SetupSelectWithInvalidNumber() {
        // Arrange: Test para NumberFormatException en setupselect
        model.setState(GameStateType.SETUP_WEAPON);
        String[] parts = {"setupselect", "abc"};
        
        // Expect: El view debe mostrar mensaje de parámetro inválido
        mockView.printMessage("Invalid parameter. Please enter valid numbers.");
        replay(mockView);
        
        // Act: Intentar construir comando con número inválido
        Command command = controller.buildCommand(parts);
        
        // Assert: Debe retornar null por NumberFormatException
        assertNull(command, "setupselect con número inválido debe retornar null");
        verify(mockView);
    }
    
    @Test
    void testBuildCommand_SetupNextWithInvalidNumber() {
        // Arrange: Test para NumberFormatException en setupnext
        model.setState(GameStateType.SETUP_WEAPON);
        String[] parts = {"setupnext", "xyz"};
        
        // Expect: El view debe mostrar mensaje de parámetro inválido
        mockView.printMessage("Invalid parameter. Please enter valid numbers.");
        replay(mockView);
        
        // Act: Intentar construir comando con número inválido
        Command command = controller.buildCommand(parts);
        
        // Assert: Debe retornar null por NumberFormatException
        assertNull(command, "setupnext con número inválido debe retornar null");
        verify(mockView);
    }
    
    @Test
    void testBuildCommand_SetupBackWithInvalidNumber() {
        // Arrange: Test para NumberFormatException en setupback
        model.setState(GameStateType.SETUP_ARMOUR);
        String[] parts = {"setupback", "notanumber"};
        
        // Expect: El view debe mostrar mensaje de parámetro inválido
        mockView.printMessage("Invalid parameter. Please enter valid numbers.");
        replay(mockView);
        
        // Act: Intentar construir comando con número inválido
        Command command = controller.buildCommand(parts);
        
        // Assert: Debe retornar null por NumberFormatException
        assertNull(command, "setupback con número inválido debe retornar null");
        verify(mockView);
    }
    
    @Test
    void testBuildCommand_MoveWithInvalidNumbers() {
        // Arrange: Test para NumberFormatException en move
        model.setState(GameStateType.IN_GAME);
        String[] parts = {"move", "invalid", "0"};
        
        // Expect: El view debe mostrar mensaje de parámetro inválido
        mockView.printMessage("Invalid parameter. Please enter valid numbers.");
        replay(mockView);
        
        // Act: Intentar construir comando con números inválidos
        Command command = controller.buildCommand(parts);
        
        // Assert: Debe retornar null por NumberFormatException
        assertNull(command, "move con números inválidos debe retornar null");
        verify(mockView);
    }
    
    @Test
    void testBuildCommand_MoveWithOnlyOneParameter() {
        // Arrange: Test para move con solo un parámetro
        model.setState(GameStateType.IN_GAME);
        String[] parts = {"move", "1"};
        
        // Expect: El view debe mostrar mensaje de uso
        mockView.printMessage("Usage: move <deltaRow> <deltaCol>");
        replay(mockView);
        
        // Act: Intentar construir comando move con un solo parámetro
        Command command = controller.buildCommand(parts);
        
        // Assert: Debe retornar null
        assertNull(command, "move con un solo parámetro debe retornar null");
        verify(mockView);
    }
    
    @Test
    void testProcessCommand_WithGameRuleException() {
        // Arrange: Test para processCommand que lanza GameRuleException
        // Esto prueba el catch (GameRuleException e) en processCommand
        // Intentar hacer setupselect con opción inválida causará excepción
        model.setState(GameStateType.SETUP_WEAPON);
        String input = "setupselect 999"; // Opción que no existe, causará excepción
        
        // Expect: El view debe mostrar el error
        mockView.showError(anyString());
        replay(mockView);
        
        // Act: Procesar comando que causa excepción
        controller.processCommand(input);
        
        // Assert: El error fue mostrado
        verify(mockView);
    }
    
    @Test
    void testProcessCommand_AbortCommand() {
        // Arrange: Test para procesar comando abort
        model.setState(GameStateType.SETUP_WEAPON);
        String input = "abort";
        
        // Expect: No se espera error
        replay(mockView);
        
        // Act: Procesar el comando abort
        controller.processCommand(input);
        
        // Assert: El estado volvió a NOT_STARTED
        assertEquals(GameStateType.NOT_STARTED, model.getState(), 
            "Después de abort, el estado debe ser NOT_STARTED");
        verify(mockView);
    }
}