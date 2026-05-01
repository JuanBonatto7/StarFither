package ar.edu.unrc.dc.starfighter.model.factories.armours;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import ar.edu.unrc.dc.starfighter.model.equipment.EquipmentStats;
import ar.edu.unrc.dc.starfighter.model.equipment.armours.Armour;

public class ReactiveArmourFactoryTest {
    @Test
    public void testReactivePlatingFactory() {
        ReactiveArmourFactory factory = new ReactiveArmourFactory();
        Armour armour = factory.create();
        assert armour != null;
        assertEquals("Reactive Armour", factory.getProductName());
        assertEquals("HP:90, Energy:40, Regeneration:3/3, Armour:8, Vision:1, Movement:3, Movement Cost:4", factory.getProductDescription());

        EquipmentStats stats = armour.getEquipmentStats();
        assertEquals(90, stats.getHealth());
        assertEquals(40, stats.getEnergy());
        assertEquals(3, stats.getHealthRegen());
        assertEquals( 3, stats.getEnergyRegen());
        assertEquals(8, stats.getArmour());
        assertEquals(1, stats.getVision());
        assertEquals(3, stats.getMove());
        assertEquals(4, stats.getMoveCost());
    }
}