package ar.edu.unrc.dc.starfighter.model.factories.weapons;

import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.equipment.EquipmentStats;
import ar.edu.unrc.dc.starfighter.model.equipment.weapons.SimpleWeapon;
import ar.edu.unrc.dc.starfighter.model.equipment.weapons.ShootSpecificationsList;
import ar.edu.unrc.dc.starfighter.model.equipment.weapons.ShootSpecifics;
import ar.edu.unrc.dc.starfighter.model.equipment.weapons.StarfighterWeapon;
import ar.edu.unrc.dc.starfighter.model.factories.EquipmentFactory;
import ar.edu.unrc.dc.starfighter.model.factories.idGenerators.DecreasingIdGeneratorSingleton;
import ar.edu.unrc.dc.starfighter.model.factories.projectiles.ConstantSpeedProjectileFactory;

/**
 * Factory for creating Spread Weapon instances.
 * Produces a weapon with three simultaneous projectiles in a spread pattern.
 * Characteristics: Three projectiles (spread attack), low damage per projectile (40), high mobility (3).
 */
public class SpreadWeaponFactory implements EquipmentFactory<StarfighterWeapon> {
    /**
     * Creates a Spread Weapon with three directional projectiles.
     *
     * @return a new StarfighterWeapon configured as a Spread Weapon
     */
    @Override
    public StarfighterWeapon create() {
        int health = 100;
        int energy = 10;
        int healthRegen = 1;
        int energyRegen = 1;
        int armour = 1;
        int vision = 2;
        int move = 3;
        int moveCost = 0;
        int fireCost = 14;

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

        ShootSpecificationsList shootQueue = buildTripleSpreadQueue();

        return new SimpleWeapon(stats, fireCost, shootQueue);
    }

    /**
     * Builds the shoot queue with three spread projectile specifications.
     *
     * @return configured ShootSpecificationsList
     */
    private ShootSpecificationsList buildTripleSpreadQueue() {
        int projectileDamage = 40;
        boolean isFriendly = true;

        ConstantSpeedProjectileFactory topProjectileFactory = createTopProjectileFactory(projectileDamage, isFriendly);
        ConstantSpeedProjectileFactory centerProjectileFactory = createCenterProjectileFactory(projectileDamage, isFriendly);
        ConstantSpeedProjectileFactory bottomProjectileFactory = createBottomProjectileFactory(projectileDamage, isFriendly);

        ShootSpecificationsList shootQueue = new ShootSpecificationsList();

        Tuple<Integer, Integer> topProjectileSpawn = new Tuple<>(-1, 1);
        Tuple<Integer, Integer> centerProjectileSpawn = new Tuple<>(0, 1);
        Tuple<Integer, Integer> bottomProjectileSpawn = new Tuple<>(1, 1);

        shootQueue.addSpecification(new ShootSpecifics(topProjectileSpawn, topProjectileFactory));
        shootQueue.addSpecification(new ShootSpecifics(centerProjectileSpawn, centerProjectileFactory));
        shootQueue.addSpecification(new ShootSpecifics(bottomProjectileSpawn, bottomProjectileFactory));

        return shootQueue;
    }

    /**
     * Creates the top projectile factory for spread pattern.
     *
     * @param projectileDamage the damage value for the projectile
     * @param isFriendly whether the projectile is friendly
     * @return configured ConstantSpeedProjectileFactory for top direction
     */
    private ConstantSpeedProjectileFactory createTopProjectileFactory(final int projectileDamage, final boolean isFriendly) {
        int topProjectileHorizontalSpeed = 1;
        int topProjectileVerticalSpeed = -1;

        return new ConstantSpeedProjectileFactory(
            DecreasingIdGeneratorSingleton.getInstance(),
            topProjectileVerticalSpeed,
            topProjectileHorizontalSpeed,
            projectileDamage,
            isFriendly
        );
    }

    /**
     * Creates the center projectile factory for spread pattern.
     *
     * @param projectileDamage the damage value for the projectile
     * @param isFriendly whether the projectile is friendly
     * @return configured ConstantSpeedProjectileFactory for center direction
     */
    private ConstantSpeedProjectileFactory createCenterProjectileFactory(final int projectileDamage, final boolean isFriendly) {
        int centerProjectileHorizontalSpeed = 1;
        int centerProjectileVerticalSpeed = 0;

        return new ConstantSpeedProjectileFactory(
            DecreasingIdGeneratorSingleton.getInstance(),
            centerProjectileVerticalSpeed,
            centerProjectileHorizontalSpeed,
            projectileDamage,
            isFriendly
        );
    }

    /**
     * Creates the bottom projectile factory for spread pattern.
     *
     * @param projectileDamage the damage value for the projectile
     * @param isFriendly whether the projectile is friendly
     * @return configured ConstantSpeedProjectileFactory for bottom direction
     */
    private ConstantSpeedProjectileFactory createBottomProjectileFactory(final int projectileDamage, final boolean isFriendly) {
        int bottomProjectileHorizontalSpeed = 1;
        int bottomProjectileVerticalSpeed = 1;

        return new ConstantSpeedProjectileFactory(
            DecreasingIdGeneratorSingleton.getInstance(),
            bottomProjectileVerticalSpeed,
            bottomProjectileHorizontalSpeed,
            projectileDamage,
            isFriendly
        );
    }

    @Override
    public String getProductName() {
        return "Spread Weapon";
    }

    @Override
    public String getProductDescription() {
        return "HP:100, Energy:10, Regeneration:1/1, Armour:1, Vision:2, Movement:3, Movement Cost:0";
    }
}
