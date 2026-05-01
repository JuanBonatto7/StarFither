package ar.edu.unrc.dc.starfighter.model.entities.enemies.regularActions;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.entities.constantMoveBehaviors.ConstantSpeedMove;
import ar.edu.unrc.dc.starfighter.model.factories.enemies.InterceptorFactory;
import ar.edu.unrc.dc.starfighter.model.factories.idGenerators.IncreasingIdGeneratorSingleton;
import ar.edu.unrc.dc.starfighter.model.instructions.ActionInstruction;
import ar.edu.unrc.dc.starfighter.model.instructions.MoveInstruction;
import ar.edu.unrc.dc.starfighter.model.instructions.SpawnInstruction;

/**
 * Regular action behavior for a Carrier enemy.
 *
 * <p>When not seen, only moves left. When seen, moves left and spawns an
 * Interceptor to the left.</p>
 */
public class CarrierRegularAction extends RegularAction {

    private static final int NOT_SEEN_MOVEMENT_SPEED = -2;
    private static final int SEEN_MOVEMENT_SPEED = -1;

    private final List<ActionInstruction> notSeenActions;
    private final List<ActionInstruction> seenActions;

    /**
     * Creates the Carrier regular action, preparing static action lists for
     * both visibility states.
     */
    public CarrierRegularAction() {
        this.notSeenActions = buildNotSeenActions();
        this.seenActions = buildSeenActions();
    }

    /**
     * Builds the action list for when the carrier is not seen: only move left.
     */
    private List<ActionInstruction> buildNotSeenActions() {
        List<ActionInstruction> actions = new ArrayList<>();
        actions.add(createMoveLeftInstruction(NOT_SEEN_MOVEMENT_SPEED));
        return actions;
    }

    /**
     * Builds the action list for when the carrier is seen: move left and spawn
     * an Interceptor.
     */
    private List<ActionInstruction> buildSeenActions() {
        List<ActionInstruction> actions = new ArrayList<>();
        actions.add(createMoveLeftInstruction(SEEN_MOVEMENT_SPEED));
        actions.add(createSpawnInterceptorLeftInstruction());
        return actions;
    }

    /**
     * Creates a movement instruction to the left with the specified speed.
     *
     * @param horizontalSpeed negative values move left
     * @return movement instruction with constant speed
     */
    private MoveInstruction createMoveLeftInstruction(int horizontalSpeed) {
        ConstantSpeedMove move = new ConstantSpeedMove(0, horizontalSpeed);
        return move.getMoveInstruction();
    }

    /**
     * Creates a spawn instruction for one Interceptor positioned to the left.
     *
     * @return spawn instruction with the interceptor
     */
    private SpawnInstruction createSpawnInterceptorLeftInstruction() {
        Tuple<Integer, Integer> spawnPosition = new Tuple<>(0, -1);
        InterceptorFactory interceptorFactory = new InterceptorFactory(
            IncreasingIdGeneratorSingleton.getInstance()
        );
        
        SpawnInstruction spawnInstruction = new SpawnInstruction();
        spawnInstruction.addSpawn(spawnPosition, interceptorFactory);
        return spawnInstruction;
    }

    @Override
    protected List<ActionInstruction> getNotSeenActionsInstructions() {
        return notSeenActions;
    }

    @Override
    protected List<ActionInstruction> getSeenActionsInstructions() {
        return seenActions;
    }
}
