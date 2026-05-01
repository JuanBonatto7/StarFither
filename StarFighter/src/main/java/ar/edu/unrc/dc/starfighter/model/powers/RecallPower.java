package ar.edu.unrc.dc.starfighter.model.powers;

import ar.edu.unrc.dc.starfighter.model.CollisionManager;
import ar.edu.unrc.dc.starfighter.model.GameState;
import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.entities.Entity;
import ar.edu.unrc.dc.starfighter.model.entities.starfighter.Starfighter;

/**
 * Power that teleports Starfighter back to its spawn position.
 * If an entity occupies the spawn position, a collision is resolved before teleportation.
 */
public class RecallPower extends Power {
    private static final String NAME = "Recall";
    private static final int ENERGY_COST = 20;

    /**
     * Creates a recall power with fixed energy cost.
     */
    public RecallPower() {
        super(NAME, ENERGY_COST, CostPowerType.ENERGY);
    }

    /**
     * Executes the power by teleporting Starfighter to the spawn position.
     *
     * @param gameState the current game state
     */
    @Override
    public void execute(GameState gameState) {
        Starfighter starfighter = gameState.getStarfighter();
        Tuple<Integer, Integer> spawnPosition = gameState.getSpawnPosition();
        Tuple<Integer, Integer> currentPosition = gameState.getStarfighterPosition();

        handleCollisionAtSpawn(gameState, starfighter, spawnPosition);
        teleportToSpawn(gameState, currentPosition, spawnPosition);
    }

    /**
     * Handles collision resolution if an entity occupies the spawn position.
     *
     * @param gameState the current game state
     * @param starfighter the starfighter entity
     * @param spawnPosition the spawn position to check
     */
    private void handleCollisionAtSpawn(GameState gameState, Starfighter starfighter, Tuple<Integer, Integer> spawnPosition) {
        Entity target = gameState.getEntityAt(spawnPosition);

        if (target != null && target != starfighter) {
            CollisionManager.solveCollision(starfighter, target);
            gameState.destroyEntityAt(spawnPosition);
        }
    }

    /**
     * Teleports Starfighter to the spawn position.
     *
     * @param gameState the current game state
     * @param currentPosition the current position of Starfighter
     * @param spawnPosition the target spawn position
     */
    private void teleportToSpawn(GameState gameState, Tuple<Integer, Integer> currentPosition, Tuple<Integer, Integer> spawnPosition) {
        if (!currentPosition.equals(spawnPosition)) {
            gameState.moveEntity(currentPosition, spawnPosition);
            gameState.updateStarfighterPosition(spawnPosition);
        }
    }

    @Override
    public String getDescription() {
        return "Teleport to Starfighter spawn position";
    }
}
