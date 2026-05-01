package ar.edu.unrc.dc.starfighter.model.entities.starfighter.moveBehaviors;

import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.instructions.MoveInstruction;

/**
 * Movement behavior that prioritizes vertical movement before horizontal movement.
 * Moves the full vertical distance first, then the full horizontal distance.
 */
public class VerticalBeforeHorizontalMove implements StarfighterMoveBehavior {
    
    /**
     * Generates a move instruction that executes vertical movements first, then horizontal.
     * Each unit of movement is broken into individual directional steps.
     *
     * @param moves a tuple containing vertical and horizontal movement amounts
     * @return the move instruction with ordered directional steps
     */
    @Override
    public MoveInstruction getMoveInstruction(Tuple<Integer, Integer> moves) {
        MoveInstruction moveInstruction = new MoveInstruction();
        
        int verticalMovement = moves.getFirst();
        int horizontalMovement = moves.getSecond();
        
        int verticalDirection;
        if (verticalMovement > 0) {
            verticalDirection = 1;
        } else {
            verticalDirection = -1;
        }
        for (int i = 0; i < Math.abs(verticalMovement); i++) {
            moveInstruction.addDirection(new Tuple<Integer, Integer>(verticalDirection, 0));
        }
        
        int horizontalDirection;
        if (horizontalMovement > 0) {
            horizontalDirection = 1;
        } else {
            horizontalDirection = -1;
        }
        for (int i = 0; i < Math.abs(horizontalMovement); i++) {
            moveInstruction.addDirection(new Tuple<Integer, Integer>(0, horizontalDirection));
        }
        
        return moveInstruction;
    }
}
