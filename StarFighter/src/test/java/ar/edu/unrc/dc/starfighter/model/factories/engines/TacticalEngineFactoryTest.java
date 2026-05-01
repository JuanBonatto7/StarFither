package ar.edu.unrc.dc.starfighter.model.factories.engines;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import ar.edu.unrc.dc.starfighter.model.equipment.EquipmentStats;
import ar.edu.unrc.dc.starfighter.model.equipment.engines.Engine;

public class TacticalEngineFactoryTest {
    @Test
    public void testCreateTacticalEngine() {
        TacticalEngineFactory factory = new TacticalEngineFactory();
        Engine engine = factory.create();
        assert engine != null;
        assertEquals("Tactical Engine", factory.getProductName());
        assertEquals("HP:90, Energy:150, Regeneration:1/2, Armour:1, Vision:3, Movement:2, Movement Cost:1", factory.getProductDescription());

        EquipmentStats stats = engine.getEquipmentStats();
        assertEquals(90, stats.getHealth());
        assertEquals(150, stats.getEnergy());
        assertEquals(1, stats.getHealthRegen());
        assertEquals( 2, stats.getEnergyRegen());
        assertEquals(1, stats.getArmour());
        assertEquals(3, stats.getVision());
        assertEquals(2, stats.getMove());
        assertEquals(1, stats.getMoveCost());

    }
}
