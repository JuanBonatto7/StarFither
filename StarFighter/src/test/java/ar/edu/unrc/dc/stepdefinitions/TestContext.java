package ar.edu.unrc.dc.stepdefinitions;

import ar.edu.unrc.dc.starfighter.model.Board;
import ar.edu.unrc.dc.starfighter.model.GameModel;
import ar.edu.unrc.dc.starfighter.model.entities.projectiles.Projectile;
import ar.edu.unrc.dc.stepdefinitions.parser.BoardParser;

/**
 * Shared context for step definitions.
 * This class holds the state that is shared between different step definition classes.
 */
public class TestContext {
    private Board board;
    private GameModel gameModel;
    private Projectile testProjectile;
    private final BoardParser boardParser;
    private int initialEnemyCount;

    public TestContext() {
        this.boardParser = new BoardParser();
    }

    public Board getBoard() {
        return board;
    }

    public void setBoard(Board board) {
        this.board = board;
    }

    public GameModel getGameModel() {
        return gameModel;
    }

    public void setGameModel(GameModel gameModel) {
        this.gameModel = gameModel;
    }

    public Projectile getTestProjectile() {
        return testProjectile;
    }

    public void setTestProjectile(Projectile testProjectile) {
        this.testProjectile = testProjectile;
    }

    public BoardParser getBoardParser() {
        return boardParser;
    }

    public int getInitialEnemyCount() {
        return initialEnemyCount;
    }

    public void setInitialEnemyCount(int initialEnemyCount) {
        this.initialEnemyCount = initialEnemyCount;
    }
}
