package ar.edu.unrc.dc.starfighter.model;

import ar.edu.unrc.dc.starfighter.model.entities.EntityType;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.Enemy;
import ar.edu.unrc.dc.starfighter.model.entities.projectiles.Projectile;
import ar.edu.unrc.dc.starfighter.model.entities.starfighter.Starfighter;
import org.junit.jupiter.api.Test;

import static org.easymock.EasyMock.*;

class CollisionManagerTest {

    // ========================================
    // Tests for null entities
    // ========================================

    @Test
    void testSolveCollisionWithBothEntitiesNull() {
        // Arrange - no setup needed

        // Act
        CollisionManager.solveCollision(null, null);

        // Assert - should not throw exception
    }

    @Test
    void testSolveCollisionWithMobileEntityNull() {
        // Arrange
        Enemy mockEnemy = createMock(Enemy.class);
        replay(mockEnemy);

        // Act
        CollisionManager.solveCollision(null, mockEnemy);

        // Assert - no interactions expected
        verify(mockEnemy);
    }

    @Test
    void testSolveCollisionWithTargetEntityNull() {
        // Arrange
        Starfighter mockStarfighter = createMock(Starfighter.class);
        expect(mockStarfighter.getEntityType()).andReturn(EntityType.STARFIGHTER).anyTimes();
        replay(mockStarfighter);

        // Act
        CollisionManager.solveCollision(mockStarfighter, null);

        // Assert - no damage interactions expected
        verify(mockStarfighter);
    }

    // ========================================
    // Tests for Starfighter collisions
    // ========================================

    @Test
    void testStarfighterCollidesWithEnemy() {
        // Arrange
        Starfighter mockStarfighter = createMock(Starfighter.class);
        Enemy mockEnemy = createMock(Enemy.class);

        expect(mockStarfighter.getEntityType()).andReturn(EntityType.STARFIGHTER);
        expect(mockEnemy.getEntityType()).andReturn(EntityType.ENEMY);
        expect(mockEnemy.getCurrentHealth()).andReturn(50);
        mockStarfighter.takeUnmitigatedDamage(50);
        mockEnemy.takeDamage(Integer.MAX_VALUE);

        replay(mockStarfighter, mockEnemy);

        // Act
        CollisionManager.solveCollision(mockStarfighter, mockEnemy);

        // Assert
        verify(mockStarfighter, mockEnemy);
    }

    @Test
    void testStarfighterCollidesWithEnemyProjectile() {
        // Arrange
        Starfighter mockStarfighter = createMock(Starfighter.class);
        Projectile mockProjectile = createMock(Projectile.class);

        expect(mockStarfighter.getEntityType()).andReturn(EntityType.STARFIGHTER);
        expect(mockProjectile.getEntityType()).andReturn(EntityType.PROJECTILE);
        expect(mockProjectile.getDamage()).andReturn(30);
        mockStarfighter.takeDamage(30);
        mockProjectile.decreaseDamage(Integer.MAX_VALUE);

        replay(mockStarfighter, mockProjectile);

        // Act
        CollisionManager.solveCollision(mockStarfighter, mockProjectile);

        // Assert
        verify(mockStarfighter, mockProjectile);
    }

    // ========================================
    // Tests for Enemy collisions
    // ========================================

    @Test
    void testEnemyCollidesWithStarfighter() {
        // Arrange
        Enemy mockEnemy = createMock(Enemy.class);
        Starfighter mockStarfighter = createMock(Starfighter.class);

        expect(mockEnemy.getEntityType()).andReturn(EntityType.ENEMY);
        expect(mockStarfighter.getEntityType()).andReturn(EntityType.STARFIGHTER);
        expect(mockEnemy.getCurrentHealth()).andReturn(40);
        mockStarfighter.takeUnmitigatedDamage(40);
        mockEnemy.takeDamage(Integer.MAX_VALUE);

        replay(mockEnemy, mockStarfighter);

        // Act
        CollisionManager.solveCollision(mockEnemy, mockStarfighter);

        // Assert
        verify(mockEnemy, mockStarfighter);
    }

    @Test
    void testEnemyCollidesWithFriendlyProjectile() {
        // Arrange
        Enemy mockEnemy = createMock(Enemy.class);
        Projectile mockProjectile = createMock(Projectile.class);

        expect(mockEnemy.getEntityType()).andReturn(EntityType.ENEMY);
        expect(mockProjectile.getEntityType()).andReturn(EntityType.PROJECTILE);
        expect(mockProjectile.getDamage()).andReturn(25);
        expect(mockProjectile.isFriendly()).andReturn(true);
        mockEnemy.takeDamage(25);
        mockProjectile.decreaseDamage(Integer.MAX_VALUE);

        replay(mockEnemy, mockProjectile);

        // Act
        CollisionManager.solveCollision(mockEnemy, mockProjectile);

        // Assert
        verify(mockEnemy, mockProjectile);
    }

    @Test
    void testEnemyCollidesWithEnemyProjectileHeals() {
        // Arrange
        Enemy mockEnemy = createMock(Enemy.class);
        Projectile mockProjectile = createMock(Projectile.class);

        expect(mockEnemy.getEntityType()).andReturn(EntityType.ENEMY);
        expect(mockProjectile.getEntityType()).andReturn(EntityType.PROJECTILE);
        expect(mockProjectile.getDamage()).andReturn(20);
        expect(mockProjectile.isFriendly()).andReturn(false);
        mockEnemy.heal(20);
        mockProjectile.decreaseDamage(Integer.MAX_VALUE);

        replay(mockEnemy, mockProjectile);

        // Act
        CollisionManager.solveCollision(mockEnemy, mockProjectile);

        // Assert
        verify(mockEnemy, mockProjectile);
    }

    // ========================================
    // Tests for Projectile collisions
    // ========================================

    @Test
    void testProjectileCollidesWithStarfighter() {
        // Arrange
        Projectile mockProjectile = createMock(Projectile.class);
        Starfighter mockStarfighter = createMock(Starfighter.class);

        expect(mockProjectile.getEntityType()).andReturn(EntityType.PROJECTILE);
        expect(mockStarfighter.getEntityType()).andReturn(EntityType.STARFIGHTER);
        expect(mockProjectile.getDamage()).andReturn(35);
        mockStarfighter.takeDamage(35);
        mockProjectile.decreaseDamage(Integer.MAX_VALUE);

        replay(mockProjectile, mockStarfighter);

        // Act
        CollisionManager.solveCollision(mockProjectile, mockStarfighter);

        // Assert
        verify(mockProjectile, mockStarfighter);
    }

    @Test
    void testProjectileCollidesWithEnemy() {
        // Arrange
        Projectile mockProjectile = createMock(Projectile.class);
        Enemy mockEnemy = createMock(Enemy.class);

        expect(mockProjectile.getEntityType()).andReturn(EntityType.PROJECTILE);
        expect(mockEnemy.getEntityType()).andReturn(EntityType.ENEMY);
        expect(mockProjectile.getDamage()).andReturn(45);
        expect(mockProjectile.isFriendly()).andReturn(true);
        mockEnemy.takeDamage(45);
        mockProjectile.decreaseDamage(Integer.MAX_VALUE);

        replay(mockProjectile, mockEnemy);

        // Act
        CollisionManager.solveCollision(mockProjectile, mockEnemy);

        // Assert
        verify(mockProjectile, mockEnemy);
    }

    @Test
    void testSameTeamProjectilesCollideMergeDamage() {
        // Arrange
        Projectile movingProjectile = createMock(Projectile.class);
        Projectile staticProjectile = createMock(Projectile.class);

        expect(movingProjectile.getEntityType()).andReturn(EntityType.PROJECTILE);
        expect(staticProjectile.getEntityType()).andReturn(EntityType.PROJECTILE);
        expect(movingProjectile.isFriendly()).andReturn(true);
        expect(staticProjectile.isFriendly()).andReturn(true);
        expect(staticProjectile.getDamage()).andReturn(30);
        movingProjectile.increaseDamage(30);
        staticProjectile.decreaseDamage(Integer.MAX_VALUE);

        replay(movingProjectile, staticProjectile);

        // Act
        CollisionManager.solveCollision(movingProjectile, staticProjectile);

        // Assert
        verify(movingProjectile, staticProjectile);
    }

    @Test
    void testSameTeamProjectilesCollideWithZeroDamage() {
        // Arrange
        Projectile movingProjectile = createMock(Projectile.class);
        Projectile staticProjectile = createMock(Projectile.class);

        expect(movingProjectile.getEntityType()).andReturn(EntityType.PROJECTILE);
        expect(staticProjectile.getEntityType()).andReturn(EntityType.PROJECTILE);
        expect(movingProjectile.isFriendly()).andReturn(false);
        expect(staticProjectile.isFriendly()).andReturn(false);
        expect(staticProjectile.getDamage()).andReturn(0);
        staticProjectile.decreaseDamage(Integer.MAX_VALUE);

        replay(movingProjectile, staticProjectile);

        // Act
        CollisionManager.solveCollision(movingProjectile, staticProjectile);

        // Assert - moving projectile should not increase damage when static has 0 damage
        verify(movingProjectile, staticProjectile);
    }

    @Test
    void testOpposingProjectilesCollideMovingHasMoreDamage() {
        // Arrange
        Projectile movingProjectile = createMock(Projectile.class);
        Projectile staticProjectile = createMock(Projectile.class);

        expect(movingProjectile.getEntityType()).andReturn(EntityType.PROJECTILE);
        expect(staticProjectile.getEntityType()).andReturn(EntityType.PROJECTILE);
        expect(movingProjectile.isFriendly()).andReturn(true);
        expect(staticProjectile.isFriendly()).andReturn(false);
        expect(movingProjectile.getDamage()).andReturn(50);
        expect(staticProjectile.getDamage()).andReturn(30);
        movingProjectile.decreaseDamage(30);
        staticProjectile.decreaseDamage(Integer.MAX_VALUE);

        replay(movingProjectile, staticProjectile);

        // Act
        CollisionManager.solveCollision(movingProjectile, staticProjectile);

        // Assert
        verify(movingProjectile, staticProjectile);
    }

    @Test
    void testOpposingProjectilesCollideStaticHasMoreDamage() {
        // Arrange
        Projectile movingProjectile = createMock(Projectile.class);
        Projectile staticProjectile = createMock(Projectile.class);

        expect(movingProjectile.getEntityType()).andReturn(EntityType.PROJECTILE);
        expect(staticProjectile.getEntityType()).andReturn(EntityType.PROJECTILE);
        expect(movingProjectile.isFriendly()).andReturn(true);
        expect(staticProjectile.isFriendly()).andReturn(false);
        expect(movingProjectile.getDamage()).andReturn(20);
        expect(staticProjectile.getDamage()).andReturn(40);
        staticProjectile.decreaseDamage(20);
        movingProjectile.decreaseDamage(Integer.MAX_VALUE);

        replay(movingProjectile, staticProjectile);

        // Act
        CollisionManager.solveCollision(movingProjectile, staticProjectile);

        // Assert
        verify(movingProjectile, staticProjectile);
    }

    @Test
    void testOpposingProjectilesCollideWithEqualDamage() {
        // Arrange
        Projectile movingProjectile = createMock(Projectile.class);
        Projectile staticProjectile = createMock(Projectile.class);

        expect(movingProjectile.getEntityType()).andReturn(EntityType.PROJECTILE);
        expect(staticProjectile.getEntityType()).andReturn(EntityType.PROJECTILE);
        expect(movingProjectile.isFriendly()).andReturn(true);
        expect(staticProjectile.isFriendly()).andReturn(false);
        expect(movingProjectile.getDamage()).andReturn(30);
        expect(staticProjectile.getDamage()).andReturn(30);
        movingProjectile.decreaseDamage(Integer.MAX_VALUE);
        staticProjectile.decreaseDamage(Integer.MAX_VALUE);

        replay(movingProjectile, staticProjectile);

        // Act
        CollisionManager.solveCollision(movingProjectile, staticProjectile);

        // Assert
        verify(movingProjectile, staticProjectile);
    }

    // ========================================
    // Tests for edge cases
    // ========================================

    @Test
    void testStarfighterTakesUnmitigatedDamageFromEnemyCollision() {
        // Arrange - testing that enemy health becomes unmitigated damage to starfighter
        Starfighter mockStarfighter = createMock(Starfighter.class);
        Enemy mockEnemy = createMock(Enemy.class);

        expect(mockStarfighter.getEntityType()).andReturn(EntityType.STARFIGHTER);
        expect(mockEnemy.getEntityType()).andReturn(EntityType.ENEMY);
        expect(mockEnemy.getCurrentHealth()).andReturn(75);
        mockStarfighter.takeUnmitigatedDamage(75);
        mockEnemy.takeDamage(Integer.MAX_VALUE);

        replay(mockStarfighter, mockEnemy);

        // Act
        CollisionManager.solveCollision(mockStarfighter, mockEnemy);

        // Assert
        verify(mockStarfighter, mockEnemy);
    }

    @Test
    void testEnemyTakesMaxDamageInCollisionWithStarfighter() {
        // Arrange - testing that enemy takes MAX_VALUE damage when colliding with starfighter
        Enemy mockEnemy = createMock(Enemy.class);
        Starfighter mockStarfighter = createMock(Starfighter.class);

        expect(mockEnemy.getEntityType()).andReturn(EntityType.ENEMY);
        expect(mockStarfighter.getEntityType()).andReturn(EntityType.STARFIGHTER);
        expect(mockEnemy.getCurrentHealth()).andReturn(100);
        mockStarfighter.takeUnmitigatedDamage(100);
        mockEnemy.takeDamage(Integer.MAX_VALUE);

        replay(mockEnemy, mockStarfighter);

        // Act
        CollisionManager.solveCollision(mockEnemy, mockStarfighter);

        // Assert
        verify(mockEnemy, mockStarfighter);
    }
}
