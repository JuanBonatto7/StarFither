package ar.edu.unrc.dc.starfighter.model.entities.enemies.regularActions;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unrc.dc.starfighter.model.instructions.ActionInstruction;

/**
 * Abstract base class defining the regular action behavior for enemy units.
 *
 * <p>Subclasses should provide behavior for two visibility states: when the
 * enemy can see the starfighter and when it cannot.</p>
 */
public abstract class RegularAction {
    
    /**
     * Returns the list of regular action instructions based on starfighter
     * visibility.
     *
     * @param canSeeStarfighter true if the enemy can see the starfighter,
     *                          false otherwise
     * @return a non-null list of action instructions to execute
     */
    public List<ActionInstruction> getRegularActionsInstructions(boolean canSeeStarfighter){
        if (canSeeStarfighter) {
            return getSeenActionsInstructions();
        } else {
            return getNotSeenActionsInstructions();
        }
    }

    /**
     * Returns the regular action instructions when the enemy does not see the
     * starfighter.
     *
     * @return a non-null list of action instructions (default: empty)
     */
    protected List<ActionInstruction> getNotSeenActionsInstructions(){
        return new ArrayList<>();
    }

    /**
     * Returns the regular action instructions when the enemy can see the
     * starfighter.
     *
     * @return a non-null list of action instructions (default: empty)
     */
    protected List<ActionInstruction> getSeenActionsInstructions(){
        return new ArrayList<>();
    }
    
}
