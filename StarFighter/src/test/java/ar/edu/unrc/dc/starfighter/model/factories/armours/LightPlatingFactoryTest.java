package ar.edu.unrc.dc.starfighter.model.factories.armours;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import ar.edu.unrc.dc.starfighter.model.equipment.EquipmentStats;
import ar.edu.unrc.dc.starfighter.model.equipment.armours.Armour;

public class LightPlatingFactoryTest {
    @Test
    public void testLightPlatingFactory() {
        LightPlatingFactory factory = new LightPlatingFactory();
        Armour armour = factory.create();
        assert armour != null;
        assertEquals("Light Plating", factory.getProductName());
        assertEquals("HP:80, Energy:30, Regeneration:1/2, Armour:5, Vision:2, Movement:3, Movement Cost:1", factory.getProductDescription());

        EquipmentStats stats = armour.getEquipmentStats();
        assertEquals(80, stats.getHealth());
        assertEquals(30, stats.getEnergy());
        assertEquals(1, stats.getHealthRegen());
        assertEquals( 2, stats.getEnergyRegen());
        assertEquals(5, stats.getArmour());
        assertEquals(2, stats.getVision());
        assertEquals(3, stats.getMove());
        assertEquals(1, stats.getMoveCost());
    }
}