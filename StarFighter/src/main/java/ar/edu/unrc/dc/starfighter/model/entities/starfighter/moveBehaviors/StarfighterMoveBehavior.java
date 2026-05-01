package ar.edu.unrc.dc.starfighter.model.entities.starfighter.moveBehaviors;

import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.instructions.MoveInstruction;

/**
 * Interface for defining movement behaviors of the starfighter.
 * Implementations determine how movement inputs are translated into move instructions.
 */
public interface StarfighterMoveBehavior {
    
    /**
     * Generates a move instruction based on the provided movement deltas.
     *
     * @param moves a tuple containing vertical and horizontal movement amounts
     * @return the move instruction to execute
     */
    MoveInstruction getMoveInstruction(Tuple<Integer, Integer> moves);
}
