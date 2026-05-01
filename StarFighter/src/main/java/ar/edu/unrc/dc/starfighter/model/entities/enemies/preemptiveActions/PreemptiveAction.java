package ar.edu.unrc.dc.starfighter.model.entities.enemies.preemptiveActions;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unrc.dc.starfighter.model.GameState;
import ar.edu.unrc.dc.starfighter.model.StarfighterActionType;
import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.instructions.ActionInstruction;

/**
 * Base type for enemy preemptive actions that are evaluated and prepared
 * before the starfighter's chosen action is executed. Subclasses can provide
 * specific action lists for different {@link StarfighterActionType} values.
 *
 * <p>The {@link #endTurn()} flag indicates whether the enemy turn should end
 * immediately after executing the preemptive actions returned for a given
 * starfighter action. Subclasses are responsible for setting this flag when
 * returning their action lists.</p>
 *
 * <p>Some preemptive actions require contextual information (the current
 * {@link GameState} and the enemy's position). Such actions should override
 * {@link #needsContext()} to return {@code true} and implement
 * {@link #setContext(GameState, Tuple)} to store the required context.</p>
 */
public abstract class PreemptiveAction {

    /**
     * Whether the enemy turn should end after executing the prepared actions.
     * Subclasses set this value before returning their action lists.
     */
    boolean endTurn;

    /**
     * Returns the list of preemptive action instructions to perform, based on
     * the starfighter's intended action.
     *
     * @param starfighterActionType the starfighter's intended action type
     * @return a non-null list of preemptive action instructions (possibly empty)
     */
    public List<ActionInstruction> getPreemptiveActionsInstructions(StarfighterActionType starfighterActionType){
        switch (starfighterActionType) {
             case PASS:
                return getPassPreemptiveActionsInstructions();
            case POWER:
                return getPowerPreemptiveActionsInstructions();
             case MOVE:
                return getMovePreemptiveActionsInstructions();
            case FIRE:
                return getFirePreemptiveActionsInstructions();
            default:
                return new ArrayList<>();
        }
    }

    /**
     * Preemptive instructions to execute when the starfighter passes.
     * Subclasses may override to provide behavior-specific actions.
     *
     * @return a non-null list of action instructions (default: empty)
     */
    protected List<ActionInstruction> getPassPreemptiveActionsInstructions(){
        endTurn = false;
        return new ArrayList<>();
    }

    /**
     * Preemptive instructions to execute when the starfighter uses power.
     * Subclasses may override to provide behavior-specific actions.
     *
     * @return a non-null list of action instructions (default: empty)
     */
    protected List<ActionInstruction> getPowerPreemptiveActionsInstructions(){
        endTurn = false;
        return new ArrayList<>();
    }

    /**
     * Preemptive instructions to execute when the starfighter moves.
     * Subclasses may override to provide behavior-specific actions.
     *
     * @return a non-null list of action instructions (default: empty)
     */
    protected List<ActionInstruction> getMovePreemptiveActionsInstructions(){
        endTurn = false;
        return new ArrayList<>();
    }

    /**
     * Preemptive instructions to execute when the starfighter fires.
     * Subclasses may override to provide behavior-specific actions.
     *
     * @return a non-null list of action instructions (default: empty)
     */
    protected List<ActionInstruction> getFirePreemptiveActionsInstructions(){
        endTurn = false;
        return new ArrayList<>();
    }

    /**
     * Indicates if the enemy turn should end after executing the prepared
     * preemptive actions.
     *
     * @return {@code true} if the enemy turn should end, otherwise {@code false}
     */
    public boolean endTurn(){
        return endTurn;
    }

    /**
     * Whether this preemptive action requires context to function. Override
     * and return {@code true} if {@link #setContext(GameState, Tuple)} must be
     * called before requesting action instructions.
     *
     * @return {@code true} if context is required, otherwise {@code false}
     */
    public boolean needsContext() {
        return false;
    }

    /**
     * Supplies the contextual information for preemptive actions that require
     * it. Default implementation does nothing.
     *
     * @param gameState the current game state
     * @param enemyPosition the enemy's position as a tuple (row, column)
     */
    public void setContext(GameState gameState, Tuple<Integer, Integer> enemyPosition) {
        // Default implementation does nothing. Override in subclasses that need context.
    }
}
