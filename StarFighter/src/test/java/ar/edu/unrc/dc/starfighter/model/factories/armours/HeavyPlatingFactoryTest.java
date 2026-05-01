package ar.edu.unrc.dc.starfighter.model.factories.armours;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import ar.edu.unrc.dc.starfighter.model.equipment.EquipmentStats;
import ar.edu.unrc.dc.starfighter.model.equipment.armours.Armour;

public class HeavyPlatingFactoryTest {
    @Test
    public void testHeavyPlatingFactory() {
        HeavyPlatingFactory factory = new HeavyPlatingFactory();
        Armour armour = factory.create();
        assert armour != null;
        assertEquals("Heavy Plating", factory.getProductName());
        assertEquals("HP:135, Energy:20, Regeneration:2/1, Armour:12, Vision:0, Movement:1, Movement Cost:4", factory.getProductDescription());

        EquipmentStats stats = armour.getEquipmentStats();
        assertEquals(135, stats.getHealth());
        assertEquals(20, stats.getEnergy());
        assertEquals(2, stats.getHealthRegen());
        assertEquals( 1, stats.getEnergyRegen());
        assertEquals(12, stats.getArmour());
        assertEquals(0, stats.getVision());
        assertEquals(1, stats.getMove());
        assertEquals(4, stats.getMoveCost());
    }
}
