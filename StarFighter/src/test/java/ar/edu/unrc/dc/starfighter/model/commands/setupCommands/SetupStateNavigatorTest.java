package ar.edu.unrc.dc.starfighter.model.commands.setupCommands;

import ar.edu.unrc.dc.starfighter.model.GameStateType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests para SetupStateNavigator.
 * 
 * Esta clase es un ayudante que entiende la secuencia de estados del setup.
 * Como una historia: imagina que tienes un libro con 5 capitulos (los 5 estados de setup).
 * SetupStateNavigator es como el indice que te dice si una pagina es parte del libro,
 * en que posicion esta cada capitulo, y como encontrar un capitulo por su numero.
 */
class SetupStateNavigatorTest {

    @Test
    void testWeaponEsEstadoDeSetup() {
        // Arrange: El jugador esta en la seleccion de arma
        GameStateType estado = GameStateType.SETUP_WEAPON;
        
        // Act: Preguntamos si este estado es parte del setup
        boolean esSetup = SetupStateNavigator.isSetupState(estado);
        
        // Assert: Si, la seleccion de arma es parte del setup
        assertTrue(esSetup, "SETUP_WEAPON debe ser reconocido como estado de setup");
    }

    @Test
    void testArmourEsEstadoDeSetup() {
        // Arrange: El jugador esta en la seleccion de armadura
        GameStateType estado = GameStateType.SETUP_ARMOUR;
        
        // Act: Verificamos si es un estado de setup
        boolean esSetup = SetupStateNavigator.isSetupState(estado);
        
        // Assert: La armadura es parte del setup
        assertTrue(esSetup, "SETUP_ARMOUR debe ser reconocido como estado de setup");
    }

    @Test
    void testEngineEsEstadoDeSetup() {
        // Arrange: El jugador esta seleccionando motor
        GameStateType estado = GameStateType.SETUP_ENGINE;
        
        // Act: Preguntamos si pertenece al setup
        boolean esSetup = SetupStateNavigator.isSetupState(estado);
        
        // Assert: El motor es parte del setup
        assertTrue(esSetup, "SETUP_ENGINE debe ser reconocido como estado de setup");
    }

    @Test
    void testPowerEsEstadoDeSetup() {
        // Arrange: El jugador esta eligiendo su poder especial
        GameStateType estado = GameStateType.SETUP_POWER;
        
        // Act: Verificamos si es setup
        boolean esSetup = SetupStateNavigator.isSetupState(estado);
        
        // Assert: El poder es parte del setup
        assertTrue(esSetup, "SETUP_POWER debe ser reconocido como estado de setup");
    }

    @Test
    void testSummaryEsEstadoDeSetup() {
        // Arrange: El jugador esta viendo el resumen
        GameStateType estado = GameStateType.SETUP_SUMMARY;
        
        // Act: Verificamos si el resumen cuenta como setup
        boolean esSetup = SetupStateNavigator.isSetupState(estado);
        
        // Assert: El resumen es la ultima pantalla del setup
        assertTrue(esSetup, "SETUP_SUMMARY debe ser reconocido como estado de setup");
    }

    @Test
    void testNotStartedNoEsEstadoDeSetup() {
        // Arrange: El juego no ha comenzado
        GameStateType estado = GameStateType.NOT_STARTED;
        
        // Act: Preguntamos si es parte del setup
        boolean esSetup = SetupStateNavigator.isSetupState(estado);
        
        // Assert: El estado inicial no es parte del setup
        assertFalse(esSetup, "NOT_STARTED no debe ser reconocido como estado de setup");
    }

    @Test
    void testInGameNoEsEstadoDeSetup() {
        // Arrange: El juego ya esta en curso
        GameStateType estado = GameStateType.IN_GAME;
        
        // Act: Verificamos si es setup
        boolean esSetup = SetupStateNavigator.isSetupState(estado);
        
        // Assert: El juego activo no es parte del setup
        assertFalse(esSetup, "IN_GAME no debe ser reconocido como estado de setup");
    }

    @Test
    void testWeaponTieneIndice0() {
        // Arrange: La seleccion de arma es el primer paso
        GameStateType estado = GameStateType.SETUP_WEAPON;
        
        // Act: Obtenemos la posicion de este estado
        int indice = SetupStateNavigator.getSetupIndex(estado);
        
        // Assert: El arma es el paso 0 (primera posicion)
        assertEquals(0, indice, "SETUP_WEAPON debe tener indice 0");
    }

    @Test
    void testArmourTieneIndice1() {
        // Arrange: La armadura es el segundo paso
        GameStateType estado = GameStateType.SETUP_ARMOUR;
        
        // Act: Obtenemos su indice
        int indice = SetupStateNavigator.getSetupIndex(estado);
        
        // Assert: La armadura esta en posicion 1
        assertEquals(1, indice, "SETUP_ARMOUR debe tener indice 1");
    }

    @Test
    void testEngineTieneIndice2() {
        // Arrange: El motor es el tercer paso
        GameStateType estado = GameStateType.SETUP_ENGINE;
        
        // Act: Preguntamos su posicion
        int indice = SetupStateNavigator.getSetupIndex(estado);
        
        // Assert: El motor esta en posicion 2
        assertEquals(2, indice, "SETUP_ENGINE debe tener indice 2");
    }

    @Test
    void testPowerTieneIndice3() {
        // Arrange: El poder es el cuarto paso
        GameStateType estado = GameStateType.SETUP_POWER;
        
        // Act: Obtenemos su indice
        int indice = SetupStateNavigator.getSetupIndex(estado);
        
        // Assert: El poder esta en posicion 3
        assertEquals(3, indice, "SETUP_POWER debe tener indice 3");
    }

    @Test
    void testSummaryTieneIndice4() {
        // Arrange: El resumen es el ultimo paso
        GameStateType estado = GameStateType.SETUP_SUMMARY;
        
        // Act: Obtenemos su posicion
        int indice = SetupStateNavigator.getSetupIndex(estado);
        
        // Assert: El resumen esta en posicion 4
        assertEquals(4, indice, "SETUP_SUMMARY debe tener indice 4");
    }

    @Test
    void testNotStartedDevuelveIndiceMenos1() {
        // Arrange: Un estado que no es parte del setup
        GameStateType estado = GameStateType.NOT_STARTED;
        
        // Act: Intentamos obtener su índice
        int indice = SetupStateNavigator.getSetupIndex(estado);
        
        // Assert: Devuelve -1 para indicar que no está en la secuencia
        assertEquals(-1, indice, "Estados fuera de setup deben devolver -1");
    }

    @Test
    void testIndice0DevuelveWeapon() {
        // Arrange: Queremos saber que estado esta en la posicion 0
        int indice = 0;
        
        // Act: Obtenemos el estado correspondiente
        GameStateType estado = SetupStateNavigator.getSetupStateFromIndex(indice);
        
        // Assert: La posicion 0 es la seleccion de arma
        assertEquals(GameStateType.SETUP_WEAPON, estado, "Indice 0 debe corresponder a SETUP_WEAPON");
    }

    @Test
    void testIndice1DevuelveArmour() {
        // Arrange: Queremos el estado de la posicion 1
        int indice = 1;
        
        // Act: Obtenemos el estado
        GameStateType estado = SetupStateNavigator.getSetupStateFromIndex(indice);
        
        // Assert: La posicion 1 es la armadura
        assertEquals(GameStateType.SETUP_ARMOUR, estado, "Indice 1 debe corresponder a SETUP_ARMOUR");
    }

    @Test
    void testIndice2DevuelveEngine() {
        // Arrange: Queremos el estado de la posicion 2
        int indice = 2;
        
        // Act: Obtenemos el estado
        GameStateType estado = SetupStateNavigator.getSetupStateFromIndex(indice);
        
        // Assert: La posicion 2 es el motor
        assertEquals(GameStateType.SETUP_ENGINE, estado, "Indice 2 debe corresponder a SETUP_ENGINE");
    }

    @Test
    void testIndice3DevuelvePower() {
        // Arrange: Queremos el estado de la posicion 3
        int indice = 3;
        
        // Act: Obtenemos el estado
        GameStateType estado = SetupStateNavigator.getSetupStateFromIndex(indice);
        
        // Assert: La posicion 3 es el poder
        assertEquals(GameStateType.SETUP_POWER, estado, "Indice 3 debe corresponder a SETUP_POWER");
    }

    @Test
    void testIndice4DevuelveSummary() {
        // Arrange: Queremos el estado de la posicion 4
        int indice = 4;
        
        // Act: Obtenemos el estado
        GameStateType estado = SetupStateNavigator.getSetupStateFromIndex(indice);
        
        // Assert: La posicion 4 es el resumen
        assertEquals(GameStateType.SETUP_SUMMARY, estado, "Indice 4 debe corresponder a SETUP_SUMMARY");
    }

    @Test
    void testIndiceNegativoDevuelveNotStarted() {
        // Arrange: Usamos un indice negativo (invalido)
        int indice = -1;
        
        // Act: Intentamos obtener el estado
        GameStateType estado = SetupStateNavigator.getSetupStateFromIndex(indice);
        
        // Assert: Devuelve NOT_STARTED como valor por defecto
        assertEquals(GameStateType.NOT_STARTED, estado, "Indice negativo debe devolver NOT_STARTED");
    }

    @Test
    void testIndiceMuyGrandeDevuelveNotStarted() {
        // Arrange: Usamos un indice fuera del rango valido
        int indice = 100;
        
        // Act: Intentamos obtener el estado
        GameStateType estado = SetupStateNavigator.getSetupStateFromIndex(indice);
        
        // Assert: Devuelve NOT_STARTED para indices invalidos
        assertEquals(GameStateType.NOT_STARTED, estado, "Indice fuera de rango debe devolver NOT_STARTED");
    }

    @Test
    void testSecuenciaCompletaDeIndices() {
        // Arrange & Act & Assert: Verificamos toda la secuencia de setup
        
        // La secuencia debe ser: WEAPON(0) -> ARMOUR(1) -> ENGINE(2) -> POWER(3) -> SUMMARY(4)
        assertEquals(GameStateType.SETUP_WEAPON, SetupStateNavigator.getSetupStateFromIndex(0));
        assertEquals(GameStateType.SETUP_ARMOUR, SetupStateNavigator.getSetupStateFromIndex(1));
        assertEquals(GameStateType.SETUP_ENGINE, SetupStateNavigator.getSetupStateFromIndex(2));
        assertEquals(GameStateType.SETUP_POWER, SetupStateNavigator.getSetupStateFromIndex(3));
        assertEquals(GameStateType.SETUP_SUMMARY, SetupStateNavigator.getSetupStateFromIndex(4));
    }

    @Test
    void testConsistenciaEntreIndiceYEstado() {
        // Arrange: Tomamos cada estado de setup
        GameStateType[] estadosSetup = {
            GameStateType.SETUP_WEAPON,
            GameStateType.SETUP_ARMOUR,
            GameStateType.SETUP_ENGINE,
            GameStateType.SETUP_POWER,
            GameStateType.SETUP_SUMMARY
        };
        
        // Act & Assert: Verificamos que podemos ir del estado al indice y viceversa
        for (GameStateType estado : estadosSetup) {
            int indice = SetupStateNavigator.getSetupIndex(estado);
            GameStateType estadoRecuperado = SetupStateNavigator.getSetupStateFromIndex(indice);
            
            assertEquals(estado, estadoRecuperado, 
                "La conversion estado->indice->estado debe ser consistente para " + estado);
        }
    }
}
