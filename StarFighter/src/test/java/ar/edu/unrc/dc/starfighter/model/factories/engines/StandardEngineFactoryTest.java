package ar.edu.unrc.dc.starfighter.model.factories.engines;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import ar.edu.unrc.dc.starfighter.model.equipment.EquipmentStats;
import ar.edu.unrc.dc.starfighter.model.equipment.engines.Engine;

public class StandardEngineFactoryTest {
    @Test
    public void testStandardEngineFactory() {
        StandardEngineFactory factory = new StandardEngineFactory();
        Engine engine = factory.create();
        assert engine != null;
        assertEquals("Standard Engine", factory.getProductName());
        assertEquals("HP:100, Energy:100, Regeneration:2/2, Armour:1, Vision:3, Movement:2, Movement Cost:2", factory.getProductDescription());

        EquipmentStats stats = engine.getEquipmentStats();
        assertEquals(100, stats.getHealth());
        assertEquals(100, stats.getEnergy());
        assertEquals(2, stats.getHealthRegen());
        assertEquals( 2, stats.getEnergyRegen());
        assertEquals(1, stats.getArmour());
        assertEquals(3, stats.getVision());
        assertEquals(2, stats.getMove());
        assertEquals(2, stats.getMoveCost());

    }
}