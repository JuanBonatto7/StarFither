package ar.edu.unrc.dc.starfighter.model;

import ar.edu.unrc.dc.starfighter.model.entities.Entity;

/**
 * Represents the game board as a two-dimensional grid of entities.
 * Manages entity placement and retrieval on the board.
 * The game state logic (position lists, starfighter, etc.) is managed separately in GameState.
 */
public class Board {
    
    private final int rows;
    private final int columns;
    private final Entity[][] board;

    /**
     * Creates a board with the specified dimensions.
     *
     * @param rows the number of rows
     * @param cols the number of columns
     */
    public Board(int rows, int cols) {
        this.rows = rows;
        this.columns = cols;
        this.board = new Entity[rows][cols];
    }

    /**
     * Gets the entity at the specified position.
     *
     * @param position the position to query
     * @return the entity at the position, or null if empty
     */
    public Entity getEntityAt(Tuple<Integer, Integer> position) {
        return board[position.getFirst()][position.getSecond()];
    }

    /**
     * Places an entity at the specified position.
     *
     * @param position the position to place the entity
     * @param entity the entity to place, or null to clear the position
     */
    public void setEntityAt(Tuple<Integer, Integer> position, Entity entity) {
        board[position.getFirst()][position.getSecond()] = entity;
    }

    /**
     * Removes the entity at the specified position.
     *
     * @param position the position to clear
     */
    public void removeEntityAt(Tuple<Integer, Integer> position) {
        board[position.getFirst()][position.getSecond()] = null;
    }

    public int getRows() {
        return rows;
    }

    public int getColumns() {
        return columns;
    }

    /**
     * Checks if a position is within the board boundaries.
     *
     * @param position the position to validate
     * @return true if the position is valid, false otherwise
     */
    public boolean isValidPosition(Tuple<Integer, Integer> position) {
        int row = position.getFirst();
        int col = position.getSecond();
        return row >= 0 && row < rows && col >= 0 && col < columns;
    }
}
