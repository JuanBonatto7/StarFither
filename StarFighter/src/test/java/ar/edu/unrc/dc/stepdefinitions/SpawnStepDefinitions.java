package ar.edu.unrc.dc.stepdefinitions;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import ar.edu.unrc.dc.starfighter.model.Board;
import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.GameState;
import ar.edu.unrc.dc.starfighter.model.GameStateType;
import ar.edu.unrc.dc.starfighter.model.commands.stageCommands.EnemySpawnCommand;
import ar.edu.unrc.dc.starfighter.model.entities.Entity;
import ar.edu.unrc.dc.starfighter.model.entities.EntityType;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.EnemyRegistry;
import ar.edu.unrc.dc.starfighter.model.factories.idGenerators.IdGenerator;
import ar.edu.unrc.dc.starfighter.model.factories.idGenerators.IncreasingIdGenerator;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

/**
 * Step definitions for enemy spawn-related scenarios.
 */
public class SpawnStepDefinitions {

    private final TestContext context;

    public SpawnStepDefinitions(TestContext context) {
        this.context = context;
    }

    private void ensureGameModelExists() {
        GameModel gameModel = context.getGameModel();
        
        if (gameModel == null || gameModel.getGameState() == null) {
            gameModel = new GameModel();
            gameModel.setState(GameStateType.IN_GAME);
            gameModel.startGame();
            Board board = gameModel.getGameState().getBoard();
            
            context.setGameModel(gameModel);
            context.setBoard(board);
        }
    }

    @When("the enemy spawn command executes")
    public void theEnemySpawnCommandExecutes() throws Exception {
        GameModel gameModel = context.getGameModel();
        Random spawnRandom = new Random();
        
        IdGenerator idGen = new IncreasingIdGenerator(1);
        EnemyRegistry registry = new EnemyRegistry(idGen);
        
        EnemySpawnCommand spawnCommand = new EnemySpawnCommand(gameModel, spawnRandom, registry);
        spawnCommand.execute();
    }

    @Given("the game level is {int}")
    public void theGameLevelIs(int level) {
        ensureGameModelExists();
        context.getGameModel().getGameState().setLevel(level);
    }

    @Given("the game round is {int}")
    public void theGameRoundIs(int round) {
        ensureGameModelExists();
        context.getGameModel().getGameState().setRound(round);
    }

    @When("the game advances {int} round(s)")
    public void theGameAdvancesRounds(int rounds) {
        GameModel gameModel = context.getGameModel();
        for (int i = 0; i < rounds; i++) {
            gameModel.getGameState().advanceToNextRound();
        }
    }

    @Then("the game round should be {int}")
    public void theGameRoundShouldBe(int expectedRound) {
        GameModel gameModel = context.getGameModel();
        
        int actualRound = gameModel.getGameState().getRound();
        assertEquals(expectedRound, actualRound,
            String.format("Expected round %d but got %d", expectedRound, actualRound));
    }

    @Then("the game level should be {int}")
    public void theGameLevelShouldBe(int expectedLevel) {
        GameModel gameModel = context.getGameModel();
        
        int actualLevel = gameModel.getGameState().getLevel();
        assertEquals(expectedLevel, actualLevel,
            String.format("Expected level %d but got %d", expectedLevel, actualLevel));
    }

    @Then("all enemies should be in the rightmost column")
    public void allEnemiesShouldBeInTheRightmostColumn() {
        GameModel gameModel = context.getGameModel();
        GameState gameState = gameModel.getGameState();
        int rightmostColumn = gameState.getBoard().getColumns() - 1;
        
        gameState.getEnemyPositions().forEach(position -> {
            int enemyColumn = position.getSecond();
            assertEquals(rightmostColumn, enemyColumn,
                String.format("Enemy at position (%d, %d) is not in the rightmost column (column %d)",
                    position.getFirst(), enemyColumn, rightmostColumn));
        });
    }

    @Then("there should be at most {int} enemies on the board")
    public void thereShouldBeAtMostEnemiesOnTheBoard(int maxEnemies) {
        GameModel gameModel = context.getGameModel();
        int actualEnemyCount = gameModel.getGameState().getEnemyPositions().size();
        
        if (actualEnemyCount > maxEnemies) {
            throw new AssertionError(
                String.format("Expected at most %d enemies but found %d", maxEnemies, actualEnemyCount));
        }
    }

    @Then("enemies should only spawn in free positions")
    public void enemiesShouldOnlySpawnInFreePositions() {
        GameModel gameModel = context.getGameModel();
        GameState gameState = gameModel.getGameState();
        
        gameState.getEnemyPositions().forEach(position -> {
            Entity entity = gameState.getEntityAt(position);
            
            assertNotNull(entity,
                String.format("Expected entity at position (%d, %d) but found null",
                    position.getFirst(), position.getSecond()));
            
            assertEquals(EntityType.ENEMY, entity.getEntityType(),
                String.format("Position (%d, %d) should contain an enemy but found %s",
                    position.getFirst(), position.getSecond(), entity.getEntityType()));
        });
    }
}
