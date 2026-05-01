package ar.edu.unrc.dc.starfighter.model.entities.enemies.regularActions;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unrc.dc.starfighter.model.entities.constantMoveBehaviors.ConstantSpeedMove;
import ar.edu.unrc.dc.starfighter.model.instructions.ActionInstruction;
import ar.edu.unrc.dc.starfighter.model.instructions.MoveInstruction;

/**
 * Regular action behavior for an Interceptor enemy.
 *
 * <p>Interceptors always move left at constant speed, regardless of whether
 * they can see the starfighter.</p>
 */
public class InterceptorRegularAction extends RegularAction {

    private static final int MOVEMENT_SPEED = -3;

    private final List<ActionInstruction> actions;

    /**
     * Creates the Interceptor regular action, preparing a static movement
     * action list used for both visibility states.
     */
    public InterceptorRegularAction() {
        this.actions = buildActions();
    }

    /**
     * Builds the action list: move left at constant speed.
     */
    private List<ActionInstruction> buildActions() {
        List<ActionInstruction> actionsList = new ArrayList<>();
        actionsList.add(createMoveLeftInstruction());
        return actionsList;
    }

    /**
     * Creates a movement instruction to the left with constant speed.
     *
     * @return movement instruction
     */
    private MoveInstruction createMoveLeftInstruction() {
        ConstantSpeedMove move = new ConstantSpeedMove(0, MOVEMENT_SPEED);
        return move.getMoveInstruction();
    }

    @Override
    protected List<ActionInstruction> getNotSeenActionsInstructions() {
        return actions;
    }

    @Override
    protected List<ActionInstruction> getSeenActionsInstructions() {
        return actions;
    }
}
