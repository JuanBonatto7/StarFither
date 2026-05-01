package ar.edu.unrc.dc.stepdefinitions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import ar.edu.unrc.dc.starfighter.model.Board;
import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.commands.stageCommands.EnemyProjectilesActCommand;
import ar.edu.unrc.dc.starfighter.model.commands.stageCommands.FriendlyProjectilesActCommand;
import ar.edu.unrc.dc.starfighter.model.entities.Entity;
import ar.edu.unrc.dc.starfighter.model.entities.projectiles.Projectile;
import ar.edu.unrc.dc.starfighter.model.factories.idGenerators.DecreasingIdGeneratorSingleton;
import ar.edu.unrc.dc.starfighter.model.factories.projectiles.ConstantSpeedProjectileFactory;
import ar.edu.unrc.dc.starfighter.model.factories.projectiles.ExponentialSpeedProjectileFactory;
import ar.edu.unrc.dc.starfighter.model.factories.projectiles.StationaryProjectileFactory;
import ar.edu.unrc.dc.starfighter.model.factories.projectiles.TeleportProjectileFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

/**
 * Step definitions for projectile-related scenarios.
 */
public class ProjectileStepDefinitions {

    private final TestContext context;

    public ProjectileStepDefinitions(TestContext context) {
        this.context = context;
    }

    private Projectile getProjectileAt(int row, int col) {
        Board board = context.getBoard();
        Tuple<Integer, Integer> position = new Tuple<>(row, col);
        Entity entity = board.getEntityAt(position);
        
        assertNotNull(entity, 
            String.format("Expected projectile at position (%d, %d) but found null", row, col));
        assertTrue(entity instanceof Projectile,
            String.format("Expected Projectile at position (%d, %d) but found %s", 
                row, col, entity.getClass().getSimpleName()));
        
        return (Projectile) entity;
    }

    private Projectile createStandardWeaponProjectile() {
        ConstantSpeedProjectileFactory factory = new ConstantSpeedProjectileFactory(
            DecreasingIdGeneratorSingleton.getInstance(), 0, 5, 80, true);
        return factory.create();
    }

    private Projectile createRocketWeaponProjectile() {
        ExponentialSpeedProjectileFactory factory = new ExponentialSpeedProjectileFactory(
            DecreasingIdGeneratorSingleton.getInstance(), 0, 1, 115, true);
        return factory.create();
    }

    private Projectile createSpreadWeaponProjectile(int projectileRow, int weaponRow) {
        int verticalSpeed = projectileRow - weaponRow;
        ConstantSpeedProjectileFactory factory = new ConstantSpeedProjectileFactory(
            DecreasingIdGeneratorSingleton.getInstance(), verticalSpeed, 1, 40, true);
        return factory.create();
    }

    private Projectile createSnipeWeaponProjectile() {
        TeleportProjectileFactory factory = new TeleportProjectileFactory(
            DecreasingIdGeneratorSingleton.getInstance(), 0, 8, 200, true);
        return factory.create();
    }

    private Projectile createSplitterWeaponProjectile() {
        StationaryProjectileFactory factory = new StationaryProjectileFactory(
            DecreasingIdGeneratorSingleton.getInstance(), 300, true);
        return factory.create();
    }

    @Given("a projectile at position \\({int}, {int}\\) fired from a {word} at position \\({int}, {int}\\)")
    public void aProjectileAtPositionFiredFromAWeaponAtPosition(Integer projectileRow, Integer projectileCol, 
                                                                 String weaponType, Integer weaponRow, Integer weaponCol) {
        GameModel gameModel = context.getGameModel();
        Projectile testProjectile;

        switch (weaponType) {
            case "StandardWeapon":
                testProjectile = createStandardWeaponProjectile();
                break;
            case "RocketWeapon":
                testProjectile = createRocketWeaponProjectile();
                break;
            case "SpreadWeapon":
                testProjectile = createSpreadWeaponProjectile(projectileRow, weaponRow);
                break;
            case "SnipeWeapon":
                testProjectile = createSnipeWeaponProjectile();
                break;
            case "SplitterWeapon":
                testProjectile = createSplitterWeaponProjectile();
                break;
            default:
                fail("Unknown weapon type: " + weaponType);
                return;
        }

        Tuple<Integer, Integer> position = new Tuple<>(projectileRow, projectileCol);
        gameModel.getGameState().addFriendlyProjectile(testProjectile, position);
        context.setTestProjectile(testProjectile);
    }

    @When("the friendly projectiles move {int} time(s)")
    public void theFriendlyProjectilesMoveTimes(Integer times) throws Exception {
        GameModel gameModel = context.getGameModel();
        
        for (int i = 0; i < times; i++) {
            FriendlyProjectilesActCommand command = new FriendlyProjectilesActCommand(gameModel);
            command.execute();
        }
    }

    @When("the enemy projectiles move {int} time(s)")
    public void theEnemyProjectilesMoveTimes(Integer times) throws Exception {
        GameModel gameModel = context.getGameModel();
        
        for (int i = 0; i < times; i++) {
            EnemyProjectilesActCommand command = new EnemyProjectilesActCommand(gameModel);
            command.execute();
        }
    }

    @Given("an enemy projectile at position \\({int}, {int}\\) with {int} damage moving {int} left per turn")
    public void anEnemyProjectileAtPositionWithDamageMovingLeftPerTurn(Integer row, Integer col, 
                                                                        Integer damage, Integer speed) {
        GameModel gameModel = context.getGameModel();
        Tuple<Integer, Integer> position = new Tuple<>(row, col);
        
        ConstantSpeedProjectileFactory factory = new ConstantSpeedProjectileFactory(
            DecreasingIdGeneratorSingleton.getInstance(), 0, -speed, damage, false);
        
        Projectile enemyProjectile = factory.create();
        gameModel.getGameState().addEnemyProjectile(enemyProjectile, position);
    }

    @Then("the projectile at position \\({int}, {int}\\) should have {int} damage")
    public void theProjectileAtPositionShouldHaveDamage(Integer row, Integer col, Integer expectedDamage) {
        Projectile projectile = getProjectileAt(row, col);
        assertEquals(expectedDamage, projectile.getDamage(),
            String.format("Expected projectile at (%d, %d) to have %d damage but found %d", 
                row, col, expectedDamage, projectile.getDamage()));
    }

    @Then("the enemy projectile at position \\({int}, {int}\\) should have {int} damage")
    public void theEnemyProjectileAtPositionShouldHaveDamage(Integer row, Integer col, Integer expectedDamage) {
        Projectile projectile = getProjectileAt(row, col);
        
        assertFalse(projectile.isFriendly(),
            String.format("Expected enemy projectile at (%d, %d) but found friendly projectile", row, col));
        assertEquals(expectedDamage, projectile.getDamage(),
            String.format("Expected enemy projectile at (%d, %d) to have %d damage but found %d", 
                row, col, expectedDamage, projectile.getDamage()));
    }
}
