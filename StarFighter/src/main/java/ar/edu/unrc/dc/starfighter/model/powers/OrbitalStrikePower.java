package ar.edu.unrc.dc.starfighter.model.powers;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unrc.dc.starfighter.model.GameState;
import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.entities.Entity;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.Enemy;

/**
 * Power that damages all enemies on the board equally.
 * This power applies fixed damage to every enemy regardless of position.
 */
public class OrbitalStrikePower extends Power {
    private static final String NAME = "Orbital Strike";
    private static final int ENERGY_COST = 50;
    private static final int DAMAGE = 100;

    /**
     * Creates an orbital strike power with fixed energy cost.
     */
    public OrbitalStrikePower() {
        super(NAME, ENERGY_COST, CostPowerType.ENERGY);
    }

    /**
     * Executes the power by damaging all enemies on the board.
     *
     * @param gameState the current game state
     */
    @Override
    public void execute(GameState gameState) {
        List<Tuple<Integer, Integer>> enemyPositions = new ArrayList<>(gameState.getEnemyPositions());
        damageAllEnemies(gameState, enemyPositions);
    }

    /**
     * Damages all enemies at the specified positions and destroys defeated enemies.
     *
     * @param gameState the current game state
     * @param enemyPositions the positions of enemies to damage
     */
    private void damageAllEnemies(GameState gameState, List<Tuple<Integer, Integer>> enemyPositions) {
        for (Tuple<Integer, Integer> position : enemyPositions) {
            Entity entity = gameState.getEntityAt(position);
            Enemy enemy = (Enemy) entity;
            enemy.takeDamage(DAMAGE);
            if (enemy.isDestroyed()) {
                gameState.destroyEntityAt(position);
            }
        }
    }

    @Override
    public String getDescription() {
        return "All enemies take 100 damage";
    }
}
