package ar.edu.unrc.dc.starfighter.model.instructions;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.entities.enemies.Enemy;
import ar.edu.unrc.dc.starfighter.model.factories.Factory;

/**
 * Instruction for spawning enemies at specified positions.
 * Maintains parallel lists of spawn positions and enemy factories.
 */
public class SpawnInstruction implements ActionInstruction {
    private final List<Tuple<Integer, Integer>> spawnPositions;
    private final List<Factory<Enemy>> enemyFactories;

    /**
     * Creates a new spawn instruction with empty positions and factories.
     */
    public SpawnInstruction() {
        this.spawnPositions = new ArrayList<>();
        this.enemyFactories = new ArrayList<>();
    }

    /**
     * Adds an enemy to be spawned at the specified position.
     *
     * @param position the spawn position tuple (row, column)
     * @param enemyFactory the factory to create the enemy at this position
     */
    public void addSpawn(Tuple<Integer, Integer> position, Factory<Enemy> enemyFactory) {
        spawnPositions.add(position);
        enemyFactories.add(enemyFactory);
    }

    public List<Tuple<Integer, Integer>> getSpawnPositions() {
        return spawnPositions;
    }

    public List<Factory<Enemy>> getEnemyFactories() {
        return enemyFactories;
    }

    /**
     * Returns the type of this instruction.
     *
     * @return ActionInstructionType.SPAWN
     */
    @Override
    public ActionInstructionType getInstructionType() {
        return ActionInstructionType.SPAWN;
    }
}
