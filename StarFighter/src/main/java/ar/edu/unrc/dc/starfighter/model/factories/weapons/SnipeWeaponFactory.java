package ar.edu.unrc.dc.starfighter.model.factories.weapons;

import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.equipment.EquipmentStats;
import ar.edu.unrc.dc.starfighter.model.equipment.weapons.SimpleWeapon;
import ar.edu.unrc.dc.starfighter.model.equipment.weapons.ShootSpecificationsList;
import ar.edu.unrc.dc.starfighter.model.equipment.weapons.ShootSpecifics;
import ar.edu.unrc.dc.starfighter.model.equipment.weapons.StarfighterWeapon;
import ar.edu.unrc.dc.starfighter.model.factories.EquipmentFactory;
import ar.edu.unrc.dc.starfighter.model.factories.idGenerators.DecreasingIdGeneratorSingleton;
import ar.edu.unrc.dc.starfighter.model.factories.projectiles.TeleportProjectileFactory;

/**
 * Factory for creating Snipe Weapon instances.
 * Produces a high-damage, precise weapon with fast horizontal projectiles.
 * Characteristics: High damage (200), good vision (6), slow movement (1).
 */
public class SnipeWeaponFactory implements EquipmentFactory<StarfighterWeapon> {
    /**
     * Creates a Snipe Weapon with optimized stats for long-range attacks.
     *
     * @return a new StarfighterWeapon configured as a Snipe Weapon
     */
    @Override
    public StarfighterWeapon create() {
        int health = 90;
        int energy = 40;
        int healthRegen = 0;
        int energyRegen = 2;
        int armour = 1;
        int vision = 6;
        int move = 1;
        int moveCost = 3;
        int fireCost = 16;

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

        TeleportProjectileFactory projectileFactory = createTeleportProjectileFactory();
        ShootSpecificationsList shootQueue = buildShootQueue(projectileFactory);

        return new SimpleWeapon(stats, fireCost, shootQueue);
    }

    /**
     * Creates the teleport projectile factory for snipe weapon.
     *
     * @return configured TeleportProjectileFactory
     */
    private TeleportProjectileFactory createTeleportProjectileFactory() {
        int projectileVerticalSpeed = 0;
        int projectileHorizontalSpeed = 8;
        int projectileDamage = 200;
        boolean isFriendly = true;

        return new TeleportProjectileFactory(
            DecreasingIdGeneratorSingleton.getInstance(),
            projectileVerticalSpeed,
            projectileHorizontalSpeed,
            projectileDamage,
            isFriendly
        );
    }

    /**
     * Builds the shoot queue with snipe weapon specifications.
     *
     * @param projectileFactory the factory to use for projectiles
     * @return configured ShootSpecificationsList
     */
    private ShootSpecificationsList buildShootQueue(TeleportProjectileFactory projectileFactory) {
        ShootSpecificationsList shootQueue = new ShootSpecificationsList();
        Tuple<Integer, Integer> projectileSpawn = new Tuple<>(0, 1);
        ShootSpecifics shootSpecifics = new ShootSpecifics(projectileSpawn, projectileFactory);
        shootQueue.addSpecification(shootSpecifics);
        return shootQueue;
    }

    @Override
    public String getProductName() {
        return "Snipe Weapon";
    }

    @Override
    public String getProductDescription() {
        return "HP:90, Energy:40, Regeneration:0/2, Armour:1, Vision:6, Movement:1, Movement Cost:3";
    }
}
