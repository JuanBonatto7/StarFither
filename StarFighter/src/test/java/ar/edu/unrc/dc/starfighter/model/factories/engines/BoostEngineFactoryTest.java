package ar.edu.unrc.dc.starfighter.model.factories.engines;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import ar.edu.unrc.dc.starfighter.model.equipment.EquipmentStats;
import ar.edu.unrc.dc.starfighter.model.equipment.engines.Engine;

public class BoostEngineFactoryTest {
    @Test
    public void testCreateBoostEngine() {
        BoostEngineFactory factory = new BoostEngineFactory();
        Engine engine = factory.create();
        assert engine != null;
        assertEquals("Boost Engine", factory.getProductName());
        assertEquals("HP:60, Energy:70, Regeneration:1/3, Armour:1, Vision:2, Movement:4, Movement Cost:0", factory.getProductDescription());

        EquipmentStats stats = engine.getEquipmentStats();
        assertEquals(60, stats.getHealth());
        assertEquals(70, stats.getEnergy());
        assertEquals(1, stats.getHealthRegen());
        assertEquals( 3, stats.getEnergyRegen());
        assertEquals(1, stats.getArmour());
        assertEquals(2, stats.getVision());
        assertEquals(4, stats.getMove());
        assertEquals(0, stats.getMoveCost());

    }
}
