package ar.edu.unrc.dc.starfighter.model.factories.armours;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import ar.edu.unrc.dc.starfighter.model.equipment.EquipmentStats;
import ar.edu.unrc.dc.starfighter.model.equipment.armours.Armour;

public class MediumPlatingFactoryTest {
    @Test
    public void testMediumPlatingFactory() {
        MediumPlatingFactory factory = new MediumPlatingFactory();
        Armour armour = factory.create();
        assert armour != null;
        assertEquals("Medium Plating", factory.getProductName());
        assertEquals("HP:100, Energy:25, Regeneration:1/1, Armour:8, Vision:1, Movement:2, Movement Cost:3", factory.getProductDescription());

        EquipmentStats stats = armour.getEquipmentStats();
        assertEquals(100, stats.getHealth());
        assertEquals(25, stats.getEnergy());
        assertEquals(1, stats.getHealthRegen());
        assertEquals( 1, stats.getEnergyRegen());
        assertEquals(8, stats.getArmour());
        assertEquals(1, stats.getVision());
        assertEquals(2, stats.getMove());
        assertEquals(3, stats.getMoveCost());
    }
}
