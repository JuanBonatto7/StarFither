package ar.edu.unrc.dc.starfighter.model;

import org.junit.jupiter.api.Test;
import java.util.Collection;
import static org.junit.jupiter.api.Assertions.*;

class GameModelTest {
    
    @Test
    void testGettersEstadoInicial() {
        // Arrange
        GameModel model = new GameModel();
        
        // Act
        GameStateType actualState = model.getState();
        int actualBoardRows = model.getBoardRows();
        int actualBoardCols = model.getBoardCols();
        int actualSelectedWeaponIndex = model.getSelectedWeaponIndex();
        int actualSelectedArmourIndex = model.getSelectedArmourIndex();
        int actualSelectedEngineIndex = model.getSelectedEngineIndex();
        int actualSelectedPowerIndex = model.getSelectedPowerIndex();
        
        // Assert
        assertEquals(GameStateType.NOT_STARTED, actualState);
        assertEquals(10, actualBoardRows);
        assertEquals(30, actualBoardCols);
        assertEquals(1, actualSelectedWeaponIndex);
        assertEquals(1, actualSelectedArmourIndex);
        assertEquals(1, actualSelectedEngineIndex);
        assertEquals(1, actualSelectedPowerIndex);
    }
    
    @Test
    void testGetRegistryYCollections() {
        // Arrange
        GameModel model = new GameModel();
        
        // Act
        GameRegistry actualRegistry = model.getRegistry();
        Collection<?> actualWeapons = model.getAvailableWeapons();
        Collection<?> actualArmours = model.getAvailableArmours();
        Collection<?> actualEngines = model.getAvailableEngines();
        Collection<?> actualPowers = model.getAvailablePowers();
        
        // Assert
        assertNotNull(actualRegistry);
        assertNotNull(actualWeapons);
        assertFalse(actualWeapons.isEmpty());
        assertNotNull(actualArmours);
        assertFalse(actualArmours.isEmpty());
        assertNotNull(actualEngines);
        assertFalse(actualEngines.isEmpty());
        assertNotNull(actualPowers);
        assertFalse(actualPowers.isEmpty());
    }
    
    @Test
    void testGetNameMethodsConClavesValidas() {
        // Arrange
        GameModel model = new GameModel();
        
        // Act
        String actualWeaponName = model.getWeaponName("1");
        String actualArmourName = model.getArmourName("1");
        String actualEngineName = model.getEngineName("1");
        String actualPowerName = model.getPowerName("1");
        
        // Assert
        assertNotEquals("Unknown", actualWeaponName);
        assertNotEquals("Unknown", actualArmourName);
        assertNotEquals("Unknown", actualEngineName);
        assertNotEquals("Unknown", actualPowerName);
    }
    
    @Test
    void testGetNameMethodsConClavesInvalidas() {
        // Arrange
        GameModel model = new GameModel();
        
        // Act
        String actualWeaponName = model.getWeaponName("999");
        String actualArmourName = model.getArmourName("999");
        String actualEngineName = model.getEngineName("999");
        String actualPowerName = model.getPowerName("999");
        
        // Assert
        assertEquals("Unknown", actualWeaponName);
        assertEquals("Unknown", actualArmourName);
        assertEquals("Unknown", actualEngineName);
        assertEquals("Unknown", actualPowerName);
    }
    
    @Test
    void testGetStatsConClavesValidas() {
        // Arrange
        GameModel model = new GameModel();
        
        // Act
        String actualWeaponStats = model.getWeaponStats("1");
        String actualArmourStats = model.getArmourStats("1");
        String actualEngineStats = model.getEngineStats("1");
        String actualPowerDescription = model.getPowerDescription("1");
        
        // Assert
        assertNotNull(actualWeaponStats);
        assertNotNull(actualArmourStats);
        assertNotNull(actualEngineStats);
        assertNotNull(actualPowerDescription);
    }
    
    @Test
    void testGetStatsConClavesInvalidas() {
        // Arrange
        GameModel model = new GameModel();
        
        // Act
        String actualWeaponStats = model.getWeaponStats("999");
        String actualArmourStats = model.getArmourStats("999");
        String actualEngineStats = model.getEngineStats("999");
        String actualPowerDescription = model.getPowerDescription("999");
        
        // Assert
        assertEquals("", actualWeaponStats);
        assertEquals("", actualArmourStats);
        assertEquals("", actualEngineStats);
        assertEquals("", actualPowerDescription);
    }
    
    @Test
    void testGetSelectedNames() {
        // Arrange
        GameModel model = new GameModel();
        
        // Act
        String actualSelectedWeaponName = model.getSelectedWeaponName();
        String actualSelectedArmourName = model.getSelectedArmourName();
        String actualSelectedEngineName = model.getSelectedEngineName();
        String actualSelectedPowerName = model.getSelectedPowerName();
        
        // Assert
        assertNotEquals("Unknown", actualSelectedWeaponName);
        assertNotEquals("Unknown", actualSelectedArmourName);
        assertNotEquals("Unknown", actualSelectedEngineName);
        assertNotEquals("Unknown", actualSelectedPowerName);
    }
    
    @Test
    void testHasMethodsConClavesValidas() {
        // Arrange
        GameModel model = new GameModel();
        
        // Act
        boolean hasWeapon = model.hasWeapon("1");
        boolean hasArmour = model.hasArmour("1");
        boolean hasEngine = model.hasEngine("1");
        boolean hasPower = model.hasPower("1");
        
        // Assert
        assertTrue(hasWeapon);
        assertTrue(hasArmour);
        assertTrue(hasEngine);
        assertTrue(hasPower);
    }
    
    @Test
    void testHasMethodsConClavesInvalidas() {
        // Arrange
        GameModel model = new GameModel();
        
        // Act
        boolean hasWeapon = model.hasWeapon("999");
        boolean hasArmour = model.hasArmour("999");
        boolean hasEngine = model.hasEngine("999");
        boolean hasPower = model.hasPower("999");
        
        // Assert
        assertFalse(hasWeapon);
        assertFalse(hasArmour);
        assertFalse(hasEngine);
        assertFalse(hasPower);
    }
    
    @Test
    void testGameStateYEstadoDeJuego() {
        // Arrange
        GameModel model = new GameModel();
        
        // Act - Estado inicial
        GameState initialGameState = model.getGameState();
        boolean initialIsInGame = model.isInGame();
        
        // Assert - Estado inicial
        assertNull(initialGameState);
        assertFalse(initialIsInGame);
        
        // Act - Iniciar juego
        model.setState(GameStateType.IN_GAME);
        model.startGame();
        GameState afterStartGameState = model.getGameState();
        boolean afterStartIsInGame = model.isInGame();
        
        // Assert - Después de iniciar
        assertNotNull(afterStartGameState);
        assertTrue(afterStartIsInGame);
    }
}
