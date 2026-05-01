package ar.edu.unrc.dc.stepdefinitions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import ar.edu.unrc.dc.starfighter.model.Board;
import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.StarfighterActionType;
import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.commands.stageCommands.EnemiesActCommand;
import ar.edu.unrc.dc.starfighter.model.commands.stageCommands.EnemyVisionUpdateCommand;
import ar.edu.unrc.dc.starfighter.model.entities.Entity;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.Enemy;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

/**
 * Step definitions for enemy-related scenarios.
 */
public class EnemyStepDefinitions {

    private final TestContext context;

    public EnemyStepDefinitions(TestContext context) {
        this.context = context;
    }

    private Enemy getEnemyAt(int row, int col) {
        Board board = context.getBoard();
        Tuple<Integer, Integer> position = new Tuple<>(row, col);
        Entity entity = board.getEntityAt(position);
        
        assertNotNull(entity, 
            String.format("Expected enemy at position (%d, %d) but found null", row, col));
        assertTrue(entity instanceof Enemy,
            String.format("Expected Enemy at position (%d, %d) but found %s", 
                row, col, entity.getClass().getSimpleName()));
        
        return (Enemy) entity;
    }

    @Given("the enemy at position \\({int}, {int}\\) has {int} health")
    public void theEnemyAtPositionHasHealth(Integer row, Integer col, Integer health) {
        Enemy enemy = getEnemyAt(row, col);
        enemy.setCurrentHealth(health);
    }

    @Then("the enemy at position \\({int}, {int}\\) should have {int} health")
    public void theEnemyAtPositionShouldHaveHealth(Integer row, Integer col, Integer expectedHealth) {
        Enemy enemy = getEnemyAt(row, col);
        assertEquals(expectedHealth, enemy.getCurrentHealth(),
            String.format("Expected enemy at (%d, %d) to have %d health but found %d", 
                row, col, expectedHealth, enemy.getCurrentHealth()));
    }

    @Given("the Starfighter last action was {word}")
    public void theStarfighterLastActionWas(String action) {
        GameModel gameModel = context.getGameModel();
        StarfighterActionType actionType = StarfighterActionType.valueOf(action.toUpperCase());
        gameModel.getGameState().setLastStarfighterAction(actionType);
    }

    @When("the enemies act {int} time(s)")
    public void theEnemiesActTimes(Integer times) throws Exception {
        GameModel gameModel = context.getGameModel();
        
        for (int i = 0; i < times; i++) {
            executeEnemyVisionUpdate(gameModel);
            executeEnemyActions(gameModel);
        }
    }

    private void executeEnemyVisionUpdate(GameModel gameModel) throws Exception {
        EnemyVisionUpdateCommand visionCommand = new EnemyVisionUpdateCommand(gameModel);
        visionCommand.execute();
    }

    private void executeEnemyActions(GameModel gameModel) throws Exception {
        EnemiesActCommand actCommand = new EnemiesActCommand(gameModel);
        actCommand.execute();
    }

    @Then("the enemy at position \\({int}, {int}\\) should have {int} armor")
    public void theEnemyAtPositionShouldHaveArmor(Integer row, Integer col, Integer expectedArmor) {
        Enemy enemy = getEnemyAt(row, col);
        assertEquals(expectedArmor, enemy.getArmour(),
            String.format("Expected enemy at (%d, %d) to have %d armor but found %d", 
                row, col, expectedArmor, enemy.getArmour()));
    }

    @When("the enemy vision update command executes")
    public void theEnemyVisionUpdateCommandExecutes() throws Exception {
        GameModel gameModel = context.getGameModel();
        EnemyVisionUpdateCommand visionCommand = new EnemyVisionUpdateCommand(gameModel);
        visionCommand.execute();
    }

    @Then("the enemy at position \\({int}, {int}\\) should be a {word}")
    public void theEnemyAtPositionShouldBeA(int row, int col, String enemyType) {
        Enemy enemy = getEnemyAt(row, col);
        String actualType = enemy.getName();  // Use getName() instead of getClass().getSimpleName()
        assertEquals(enemyType, actualType, 
            String.format("Expected %s at (%d, %d) but found %s", enemyType, row, col, actualType));
    }

    @Then("the enemy at position \\({int}, {int}\\) should be an {word}")
    public void theEnemyAtPositionShouldBeAn(int row, int col, String enemyType) {
        theEnemyAtPositionShouldBeA(row, col, enemyType);
    }

    @Then("the enemy at position \\({int}, {int}\\) should not see the Starfighter")
    public void theEnemyAtPositionShouldNotSeeTheStarfighter(int row, int col) {
        Enemy enemy = getEnemyAt(row, col);
        assertFalse(enemy.canSeeStarfighter(), 
            String.format("Enemy at (%d, %d) should not see Starfighter", row, col));
    }

    @Then("the enemy at position \\({int}, {int}\\) should not be seen by Starfighter")
    public void theEnemyAtPositionShouldNotBeSeenByStarfighter(int row, int col) {
        Enemy enemy = getEnemyAt(row, col);
        assertFalse(enemy.isSeenByStarfighter(), 
            String.format("Enemy at (%d, %d) should not be seen by Starfighter", row, col));
    }

    @Then("there should be {int} enemies on the board")
    public void thereShouldBeEnemiesOnTheBoard(int expectedCount) {
        GameModel gameModel = context.getGameModel();
        
        int actualCount = gameModel.getGameState().getEnemyPositions().size();
        assertEquals(expectedCount, actualCount,
            String.format("Expected %d enemies but found %d", expectedCount, actualCount));
    }
}
