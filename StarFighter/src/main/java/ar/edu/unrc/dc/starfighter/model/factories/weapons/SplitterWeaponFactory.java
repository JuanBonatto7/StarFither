package ar.edu.unrc.dc.starfighter.model.factories.weapons;

import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.equipment.EquipmentStats;
import ar.edu.unrc.dc.starfighter.model.equipment.weapons.SimpleWeapon;
import ar.edu.unrc.dc.starfighter.model.equipment.weapons.ShootSpecificationsList;
import ar.edu.unrc.dc.starfighter.model.equipment.weapons.ShootSpecifics;
import ar.edu.unrc.dc.starfighter.model.equipment.weapons.StarfighterWeapon;
import ar.edu.unrc.dc.starfighter.model.factories.EquipmentFactory;
import ar.edu.unrc.dc.starfighter.model.factories.idGenerators.DecreasingIdGeneratorSingleton;
import ar.edu.unrc.dc.starfighter.model.factories.projectiles.StationaryProjectileFactory;

/**
 * Factory for creating Splitter Weapon instances.
 * Produces a high-damage, defensive weapon with stationary projectiles.
 * Characteristics: Extremely high damage (300), high health (120), slow movement (1).
 */
public class SplitterWeaponFactory implements EquipmentFactory<StarfighterWeapon> {
    /**
     * Creates a Splitter Weapon with stationary high-damage projectiles.
     *
     * @return a new StarfighterWeapon configured as a Splitter Weapon
     */
    @Override
    public StarfighterWeapon create() {
        int health = 120;
        int energy = 35;
        int healthRegen = 2;
        int energyRegen = 1;
        int armour = 1;
        int vision = 3;
        int move = 1;
        int moveCost = 2;
        int fireCost = 12;

        EquipmentStats stats = new EquipmentStats(
            health,
            energy,
            healthRegen,
            energyRegen,
            armour,
            vision,
            move,
            moveCost
        );

        StationaryProjectileFactory projectileFactory = createStationaryProjectileFactory();
        ShootSpecificationsList shootQueue = buildShootQueue(projectileFactory);

        return new SimpleWeapon(stats, fireCost, shootQueue);
    }

    /**
     * Creates the stationary projectile factory for splitter weapon.
     *
     * @return configured StationaryProjectileFactory
     */
    private StationaryProjectileFactory createStationaryProjectileFactory() {
        int projectileDamage = 300;
        boolean isFriendly = true;

        return new StationaryProjectileFactory(
            DecreasingIdGeneratorSingleton.getInstance(),
            projectileDamage,
            isFriendly
        );
    }

    /**
     * Builds the shoot queue with splitter weapon specifications.
     *
     * @param projectileFactory the factory to use for projectiles
     * @return configured ShootSpecificationsList
     */
    private ShootSpecificationsList buildShootQueue(StationaryProjectileFactory projectileFactory) {
        ShootSpecificationsList shootQueue = new ShootSpecificationsList();
        Tuple<Integer, Integer> projectileSpawn = new Tuple<>(0, 1);
        ShootSpecifics shootSpecifics = new ShootSpecifics(projectileSpawn, projectileFactory);
        shootQueue.addSpecification(shootSpecifics);
        return shootQueue;
    }

    @Override
    public String getProductName() {
        return "Splitter Weapon";
    }

    @Override
    public String getProductDescription() {
        return "HP:120, Energy:35, Regeneration:2/1, Armour:1, Vision:3, Movement:1, Movement Cost:2";
    }
}
