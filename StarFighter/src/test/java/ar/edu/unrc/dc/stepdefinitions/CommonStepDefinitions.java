package ar.edu.unrc.dc.stepdefinitions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import ar.edu.unrc.dc.starfighter.model.Board;
import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.GameStateType;
import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.entities.Entity;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.Enemy;
import ar.edu.unrc.dc.starfighter.model.entities.projectiles.Projectile;
import ar.edu.unrc.dc.starfighter.model.entities.starfighter.Starfighter;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

/**
 * Common step definitions for board setup and validation.
 * These steps are used across multiple feature files.
 */
public class CommonStepDefinitions {

    private final TestContext context;

    public CommonStepDefinitions(TestContext context) {
        this.context = context;
    }

    @Given("the following board state")
    public void theFollowingBoardState(String boardString) {
        // Parse the board string using BoardParser - now returns GameModel
        GameModel gameModel = context.getBoardParser().parse(boardString);
        context.setGameModel(gameModel);
        
        // Get board reference from GameModel for backward compatibility
        Board board = gameModel.getGameState().getBoard();
        context.setBoard(board);
    }

    @Then("the board should be")
    public void theBoardShouldBe(String expectedBoardString) {
        Board board = context.getBoard();
        String[] lines = expectedBoardString.trim().split("\n");

        for (int row = 0; row < lines.length; row++) {
            String[] cells = lines[row].trim().split(" ");
            for (int col = 0; col < cells.length; col++) {
                verifyCell(board, row, col, cells[col]);
            }
        }
    }

    private void verifyCell(Board board, int row, int col, String symbol) {
        Entity entity = board.getEntityAt(new Tuple<>(row, col));
        
        switch (symbol) {
            case "_":
                verifyEmptyCell(entity, row, col);
                break;
            case "*":
                verifyFriendlyProjectile(entity, row, col);
                break;
            case "<":
                verifyEnemyProjectile(entity, row, col);
                break;
            case "G":
            case "F":
            case "C":
            case "I":
            case "P":
                verifyEnemy(entity, row, col);
                break;
            case "S":
                verifyStarfighter(entity, row, col);
                break;
            case "X":
                verifyDestroyedStarfighter(entity, row, col);
                break;
            default:
                fail("Unknown board symbol in expected state: " + symbol);
        }
    }

    private void verifyEmptyCell(Entity entity, int row, int col) {
        assertNull(entity,
            String.format("Expected empty cell at (%d, %d) but found %s", 
                row, col, entity != null ? entity.getClass().getSimpleName() : "null"));
    }

    private void verifyFriendlyProjectile(Entity entity, int row, int col) {
        assertNotNull(entity, 
            String.format("Expected friendly projectile at (%d, %d) but found null", row, col));
        assertTrue(entity instanceof Projectile,
            String.format("Expected Projectile at (%d, %d) but found %s", 
                row, col, entity.getClass().getSimpleName()));
        assertTrue(((Projectile) entity).isFriendly(),
            String.format("Expected friendly projectile at (%d, %d) but found enemy projectile", row, col));
    }

    private void verifyEnemyProjectile(Entity entity, int row, int col) {
        assertNotNull(entity, 
            String.format("Expected enemy projectile at (%d, %d) but found null", row, col));
        assertTrue(entity instanceof Projectile,
            String.format("Expected Projectile at (%d, %d) but found %s", 
                row, col, entity.getClass().getSimpleName()));
        assertFalse(((Projectile) entity).isFriendly(),
            String.format("Expected enemy projectile at (%d, %d) but found friendly projectile", row, col));
    }

    private void verifyEnemy(Entity entity, int row, int col) {
        assertNotNull(entity,
            String.format("Expected enemy at (%d, %d) but found null", row, col));
        assertTrue(entity instanceof Enemy,
            String.format("Expected Enemy at (%d, %d) but found %s", 
                row, col, entity.getClass().getSimpleName()));
    }

    private void verifyStarfighter(Entity entity, int row, int col) {
        assertNotNull(entity,
            String.format("Expected Starfighter at (%d, %d) but found null", row, col));
        assertTrue(entity instanceof Starfighter,
            String.format("Expected Starfighter at (%d, %d) but found %s", 
                row, col, entity.getClass().getSimpleName()));
    }

    private void verifyDestroyedStarfighter(Entity entity, int row, int col) {
        assertNotNull(entity,
            String.format("Expected destroyed Starfighter at (%d, %d) but found null", row, col));
        assertTrue(entity instanceof Starfighter,
            String.format("Expected Starfighter at (%d, %d) but found %s", 
                row, col, entity.getClass().getSimpleName()));
        assertTrue(((Starfighter) entity).isDestroyed(),
            String.format("Expected destroyed Starfighter at (%d, %d) but found alive Starfighter", row, col));
    }

    @Then("the game state should be {word}")
    public void theGameStateShouldBe(String expectedState) {
        GameModel gameModel = context.getGameModel();
        
        GameStateType actualState = gameModel.getState();
        GameStateType expected = GameStateType.valueOf(expectedState);
        
        assertEquals(expected, actualState,
            String.format("Expected game state to be %s but found %s", expectedState, actualState));
    }
}
