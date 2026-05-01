package ar.edu.unrc.dc.starfighter.model.powers;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unrc.dc.starfighter.model.GameState;
import ar.edu.unrc.dc.starfighter.model.Tuple;

/**
 * Power that destroys all projectiles on the game board.
 * This power eliminates both friendly and enemy projectiles simultaneously.
 */
public class DeployDronesPower extends Power {
    private static final String NAME = "Deploy Drones";
    private static final int ENERGY_COST = 30;

    /**
     * Creates a deploy drones power with fixed energy cost.
     */
    public DeployDronesPower() {
        super(NAME, ENERGY_COST, CostPowerType.ENERGY);
    }

    /**
     * Executes the power by destroying all projectiles on the board.
     *
     * @param gameState the current game state
     */
    @Override
    public void execute(GameState gameState) {
        List<Tuple<Integer, Integer>> allProjectiles = collectAllProjectiles(gameState);
        destroyAllProjectiles(gameState, allProjectiles);
    }

    /**
     * Collects all projectile positions from both friendly and enemy sources.
     *
     * @param gameState the current game state
     * @return a list of all projectile positions
     */
    private List<Tuple<Integer, Integer>> collectAllProjectiles(GameState gameState) {
        List<Tuple<Integer, Integer>> allProjectiles = new ArrayList<>();
        allProjectiles.addAll(gameState.getFriendlyProjectilePositions());
        allProjectiles.addAll(gameState.getEnemyProjectilePositions());
        return allProjectiles;
    }

    /**
     * Destroys all projectiles at the specified positions.
     *
     * @param gameState the current game state
     * @param projectilePositions the positions of projectiles to destroy
     */
    private void destroyAllProjectiles(GameState gameState, List<Tuple<Integer, Integer>> projectilePositions) {
        for (Tuple<Integer, Integer> position : projectilePositions) {
            gameState.destroyEntityAt(position);
        }
    }

    @Override
    public String getDescription() {
        return "Destroys ALL projectiles on the board";
    }
}
