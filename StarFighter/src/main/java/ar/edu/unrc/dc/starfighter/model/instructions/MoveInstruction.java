package ar.edu.unrc.dc.starfighter.model.instructions;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unrc.dc.starfighter.model.Tuple;

/**
 * Instruction for moving an entity across multiple directions.
 * Can contain multiple direction steps to be executed sequentially.
 */
public class MoveInstruction implements ActionInstruction {
    private final List<Tuple<Integer, Integer>> directions;

    /**
     * Creates a new move instruction with an empty list of directions.
     */
    public MoveInstruction() {
        this.directions = new ArrayList<>();
    }

    /**
     * Adds a direction to this move instruction.
     *
     * @param direction the direction tuple (row, column) to add
     */
    public void addDirection(Tuple<Integer, Integer> direction) {
        directions.add(direction);
    }

    public List<Tuple<Integer, Integer>> getDirections() {
        return directions;
    }

    /**
     * Returns the type of this instruction.
     *
     * @return ActionInstructionType.MOVE
     */
    @Override
    public ActionInstructionType getInstructionType() {
        return ActionInstructionType.MOVE;
    }
}
