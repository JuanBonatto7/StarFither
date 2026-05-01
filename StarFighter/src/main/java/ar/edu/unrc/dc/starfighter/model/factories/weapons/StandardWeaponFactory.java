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
 * Factory for creating Standard Weapon instances.
 * Produces a balanced weapon with reliable stats suitable for general combat.
 * Characteristics: Balanced stats, moderate damage (80), medium speed projectiles (5).
 */
public class StandardWeaponFactory implements EquipmentFactory<StarfighterWeapon> {
    /**
     * Creates a Standard Weapon with balanced combat statistics.
     *
     * @return a new StarfighterWeapon configured as a Standard Weapon
     */
    @Override
    public StarfighterWeapon create() {
        int health = 100;
        int energy = 25;
        int healthRegen = 1;
        int energyRegen = 1;
        int armour = 1;
        int vision = 4;
        int move = 2;
        int moveCost = 1;
        int fireCost = 10;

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

        ConstantSpeedProjectileFactory projectileFactory = createConstantSpeedProjectileFactory();
        ShootSpecificationsList shootQueue = buildShootQueue(projectileFactory);

        return new SimpleWeapon(stats, fireCost, shootQueue);
    }

    /**
     * Creates the constant speed projectile factory for standard weapon.
     *
     * @return configured ConstantSpeedProjectileFactory
     */
    private ConstantSpeedProjectileFactory createConstantSpeedProjectileFactory() {
        int projectileVerticalSpeed = 0;
        int projectileHorizontalSpeed = 5;
        int projectileDamage = 80;
        boolean isFriendly = true;

        return new ConstantSpeedProjectileFactory(
            DecreasingIdGeneratorSingleton.getInstance(),
            projectileVerticalSpeed,
            projectileHorizontalSpeed,
            projectileDamage,
            isFriendly
        );
    }

    /**
     * Builds the shoot queue with standard weapon specifications.
     *
     * @param projectileFactory the factory to use for projectiles
     * @return configured ShootSpecificationsList
     */
    private ShootSpecificationsList buildShootQueue(ConstantSpeedProjectileFactory projectileFactory) {
        ShootSpecificationsList shootQueue = new ShootSpecificationsList();
        Tuple<Integer, Integer> projectileSpawn = new Tuple<>(0, 1);
        ShootSpecifics shootSpecifics = new ShootSpecifics(projectileSpawn, projectileFactory);
        shootQueue.addSpecification(shootSpecifics);
        return shootQueue;
    }

    @Override
    public String getProductName() {
        return "Standard Weapon";
    }

    @Override
    public String getProductDescription() {
        return "HP:100, Energy:25, Regeneration:1/1, Armour:1, Vision:4, Movement:2, Movement Cost:1";
    }
}
