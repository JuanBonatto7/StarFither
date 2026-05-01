package ar.edu.unrc.dc.starfighter.model.entities.enemies.preemptiveActions;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unrc.dc.starfighter.model.GameState;
import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.entities.constantMoveBehaviors.ConstantSpeedMove;
import ar.edu.unrc.dc.starfighter.model.instructions.ActionInstruction;
import ar.edu.unrc.dc.starfighter.model.instructions.MoveInstruction;

/**
 * Preemptive behavior for an Interceptor enemy.
 *
 * <p>When the starfighter fires, the interceptor aligns vertically with the
 * starfighter (moving up or down as needed) and then ends the enemy turn.</p>
 */
public class InterceptorPreemptiveAction extends PreemptiveAction {
    
    private GameState contextGameState;
    private Tuple<Integer, Integer> contextEnemyPosition;

    /**
     * Interceptor needs the current game state and its position to compute the
     * vertical difference to the starfighter.
     *
     * @return {@code true} since context is required
     */
    @Override
    public boolean needsContext() {
        return true;
    }

    /**
     * Sets the contextual information required to compute movement.
     *
     * @param gameState current game state (non-null)
     * @param enemyPosition interceptor's position (row, column) (non-null)
     */
    @Override
    public void setContext(GameState gameState, Tuple<Integer, Integer> enemyPosition) {
        this.contextGameState = gameState;
        this.contextEnemyPosition = enemyPosition;
    }

    /**
     * On FIRE: if not already in the starfighter's row, move vertically to
     * align, and end the enemy turn.
     *
     * @return movement instruction if alignment is needed; otherwise empty
     */
    @Override
    protected List<ActionInstruction> getFirePreemptiveActionsInstructions(){
        List<ActionInstruction> actions = new ArrayList<>();
        endTurn = true;
        
        int verticalDifference = calculateVerticalDifference();
        
        if (isAlreadyInStarfighterRow(verticalDifference)) {
            return actions;
        }
        
        actions.add(createMoveToStarfighterRowInstruction(verticalDifference));
        return actions;
    }

    /**
     * Computes the vertical difference between the interceptor and the
     * starfighter (positive means the starfighter is below).
     */
    private int calculateVerticalDifference() {
        Tuple<Integer, Integer> starfighterPosition = contextGameState.getStarfighterPosition();
        int enemyRow = contextEnemyPosition.getFirst();
        int starfighterRow = starfighterPosition.getFirst();
        return starfighterRow - enemyRow;
    }

    /**
     * Checks if the interceptor is already aligned vertically with the
     * starfighter.
     */
    private boolean isAlreadyInStarfighterRow(int verticalDifference) {
        return verticalDifference == 0;
    }

    /**
     * Creates a movement instruction to shift vertically towards the
     * starfighter's row.
     */
    private MoveInstruction createMoveToStarfighterRowInstruction(int verticalDifference) {
        ConstantSpeedMove move = new ConstantSpeedMove(verticalDifference, 0);
        return move.getMoveInstruction();
    }

}
