package ar.edu.unrc.dc.starfighter.model.factories.weapons;

import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.equipment.EquipmentStats;
import ar.edu.unrc.dc.starfighter.model.equipment.weapons.SimpleWeapon;
import ar.edu.unrc.dc.starfighter.model.equipment.weapons.ShootSpecificationsList;
import ar.edu.unrc.dc.starfighter.model.equipment.weapons.ShootSpecifics;
import ar.edu.unrc.dc.starfighter.model.equipment.weapons.StarfighterWeapon;
import ar.edu.unrc.dc.starfighter.model.factories.EquipmentFactory;
import ar.edu.unrc.dc.starfighter.model.factories.idGenerators.DecreasingIdGeneratorSingleton;
import ar.edu.unrc.dc.starfighter.model.factories.projectiles.ExponentialSpeedProjectileFactory;

/**
 * Factory for creating Rocket Weapon instances.
 * Produces a weapon with dual projectiles that accelerate over time.
 * Characteristics: Moderate damage (115), accelerating projectiles, two-projectile spread.
 */
public class RocketWeaponFactory implements EquipmentFactory<StarfighterWeapon> {
    /**
     * Creates a Rocket Weapon with dual accelerating projectiles.
     *
     * @return a new StarfighterWeapon configured as a Rocket Weapon
     */
    @Override
    public StarfighterWeapon create() {
        int health = 90;
        int energy = 20;
        int healthRegen = 1;
        int energyRegen = 3;
        int armour = 0;
        int vision = 4;
        int move = 2;
        int moveCost = 3;
        int fireCost = 18;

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

        ExponentialSpeedProjectileFactory projectileFactory = createExponentialSpeedProjectileFactory();
        ShootSpecificationsList shootQueue = buildDualProjectileQueue(projectileFactory);

        return new SimpleWeapon(stats, fireCost, shootQueue);
    }

    /**
     * Creates the exponential speed projectile factory for rocket weapon.
     *
     * @return configured ExponentialSpeedProjectileFactory
     */
    private ExponentialSpeedProjectileFactory createExponentialSpeedProjectileFactory() {
        int projectileVerticalSpeed = 0;
        int projectileHorizontalSpeed = 1;
        int projectileDamage = 115;
        boolean isFriendly = true;

        return new ExponentialSpeedProjectileFactory(
            DecreasingIdGeneratorSingleton.getInstance(),
            projectileVerticalSpeed,
            projectileHorizontalSpeed,
            projectileDamage,
            isFriendly
        );
    }

    /**
     * Builds the shoot queue with dual projectile specifications.
     *
     * @param projectileFactory the factory to use for projectiles
     * @return configured ShootSpecificationsList
     */
    private ShootSpecificationsList buildDualProjectileQueue(ExponentialSpeedProjectileFactory projectileFactory) {
        ShootSpecificationsList shootQueue = new ShootSpecificationsList();

        Tuple<Integer, Integer> topProjectileSpawn = new Tuple<>(-1, -1);
        Tuple<Integer, Integer> bottomProjectileSpawn = new Tuple<>(1, -1);

        ShootSpecifics topShootSpecifics = new ShootSpecifics(topProjectileSpawn, projectileFactory);
        ShootSpecifics bottomShootSpecifics = new ShootSpecifics(bottomProjectileSpawn, projectileFactory);

        shootQueue.addSpecification(topShootSpecifics);
        shootQueue.addSpecification(bottomShootSpecifics);

        return shootQueue;
    }

    @Override
    public String getProductName() {
        return "Rocket Weapon";
    }

    @Override
    public String getProductDescription() {
        return "HP:90, Energy:20, Regeneration:1/3, Armour:0, Vision:4, Movement:2, Movement Cost:3";
    }
}
