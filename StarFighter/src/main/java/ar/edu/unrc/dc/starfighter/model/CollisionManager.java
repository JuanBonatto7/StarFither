package ar.edu.unrc.dc.starfighter.model;

import ar.edu.unrc.dc.starfighter.model.entities.Entity;
import ar.edu.unrc.dc.starfighter.model.entities.EntityType;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.Enemy;
import ar.edu.unrc.dc.starfighter.model.entities.projectiles.Projectile;
import ar.edu.unrc.dc.starfighter.model.entities.starfighter.Starfighter;

/**
 * Utility class responsible for resolving all collision interactions between game entities.
 * Handles collisions between starfighter, enemies, and projectiles.
 * Implements double-dispatch pattern to determine collision outcomes based on entity types.
 */
public class CollisionManager {
    /**
     * Resolves a collision between two entities.
     * Handles all possible combinations of entity types and applies appropriate effects.
     *
     * @param mobile the moving/attacking entity
     * @param target the static/target entity (can be null)
     */
    public static void solveCollision(Entity mobile, Entity target) {
        if (mobile == null || target == null) {
            return;
        }

        EntityType mobileEntityType = mobile.getEntityType();
        EntityType targetEntityType = target.getEntityType();
        
        switch (mobileEntityType) {
            case STARFIGHTER: {
                Starfighter starfighter = (Starfighter) mobile;
                switch (targetEntityType) {
                    case ENEMY:
                        resolveStarfighterEnemyCollision(starfighter, (Enemy) target);
                        break;
                    case PROJECTILE:
                        resolveStarfighterProjectileCollision(starfighter, (Projectile) target);
                        break;
                    default:
                        break;
                }
                break;
            }
            case ENEMY: {
                Enemy enemy = (Enemy) mobile;
                switch (targetEntityType) {
                    case STARFIGHTER:
                        resolveEnemyStarfighterCollision(enemy, (Starfighter) target);
                        break;
                    case PROJECTILE:
                        resolveEnemyProjectileCollision(enemy, (Projectile) target);
                        break;
                    default:
                        break;
                }
                break;
            }
            case PROJECTILE: {
                Projectile projectile = (Projectile) mobile;
                switch (targetEntityType) {
                    case STARFIGHTER:
                        resolveProjectileStarfighterCollision(projectile, (Starfighter) target);
                        break;
                    case ENEMY:
                        resolveProjectileEnemyCollision(projectile, (Enemy) target);
                        break;
                    case PROJECTILE:
                        resolveProjectileProjectileCollision(projectile, (Projectile) target);
                        break;
                    default:
                        break;
                }
                break;
            }
            default:
                break;
        }
    }

    /**
     * Resolves starfighter-enemy collision.
     *
     * @param starfighter the starfighter entity
     * @param enemy the enemy entity
     */
    private static void resolveStarfighterEnemyCollision(Starfighter starfighter, Enemy enemy) {
        int damageToStarfighter = enemy.getCurrentHealth();
        starfighter.takeUnmitigatedDamage(damageToStarfighter);
        enemy.takeDamage(Integer.MAX_VALUE); 
    }

    /**
     * Resolves starfighter-projectile collision.
     *
     * @param starfighter the starfighter entity
     * @param projectile the projectile entity
     */
    private static void resolveStarfighterProjectileCollision(Starfighter starfighter, Projectile projectile) {
        starfighter.takeDamage(projectile.getDamage());
        projectile.decreaseDamage(Integer.MAX_VALUE);
    }

    private static void resolveEnemyStarfighterCollision(Enemy enemy, Starfighter starfighter) {
        resolveStarfighterEnemyCollision(starfighter, enemy);
    }

    /**
     * Resolves enemy-projectile collision.
     * Friendly projectiles damage enemies, hostile projectiles heal enemies.
     *
     * @param enemy the enemy entity
     * @param projectile the projectile entity
     */
    private static void resolveEnemyProjectileCollision(Enemy enemy, Projectile projectile) {
        int projectileDamage = projectile.getDamage();
        if (projectile.isFriendly()) {
            enemy.takeDamage(projectileDamage);
        } else {
            enemy.heal(projectileDamage);
        }
        projectile.decreaseDamage(Integer.MAX_VALUE);
    }

    private static void resolveProjectileStarfighterCollision(Projectile projectile, Starfighter starfighter) {
        resolveStarfighterProjectileCollision(starfighter, projectile);
    }

    private static void resolveProjectileEnemyCollision(Projectile projectile, Enemy enemy) {
        resolveEnemyProjectileCollision(enemy, projectile);
    }

    /**
     * Resolves projectile-projectile collision.
     * Same-team projectiles merge damage. Opposing projectiles damage each other.
     *
     * @param movingProjectile the moving projectile
     * @param staticProjectile the stationary projectile
     */
    private static void resolveProjectileProjectileCollision(Projectile movingProjectile, Projectile staticProjectile) {
        boolean movingFriendly = movingProjectile.isFriendly();
        boolean staticFriendly = staticProjectile.isFriendly();

        boolean sameTeam = movingFriendly == staticFriendly;
        
        if (sameTeam) {
            int staticDamage = staticProjectile.getDamage();
            if (staticDamage > 0) {
                movingProjectile.increaseDamage(staticDamage);
            }
            staticProjectile.decreaseDamage(Integer.MAX_VALUE);
            return;
        }

        int movingDamage = movingProjectile.getDamage();
        int staticDamage = staticProjectile.getDamage();

        if (movingDamage > staticDamage) {
            movingProjectile.decreaseDamage(staticDamage);
            staticProjectile.decreaseDamage(Integer.MAX_VALUE);
        } else if (staticDamage > movingDamage) {
            staticProjectile.decreaseDamage(movingDamage);
            movingProjectile.decreaseDamage(Integer.MAX_VALUE);
        } else {
            movingProjectile.decreaseDamage(Integer.MAX_VALUE);
            staticProjectile.decreaseDamage(Integer.MAX_VALUE);
        }
    }
}
