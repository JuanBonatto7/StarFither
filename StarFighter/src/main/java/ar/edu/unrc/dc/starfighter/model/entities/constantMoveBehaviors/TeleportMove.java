package ar.edu.unrc.dc.starfighter.model.entities.constantMoveBehaviors;

import ar.edu.unrc.dc.starfighter.model.instructions.MoveInstruction;
import ar.edu.unrc.dc.starfighter.model.Tuple;

/**
 * Movement behavior that instantly teleports an entity to specified coordinates.
 * Used for abilities or effects that require instantaneous repositioning without traversing intermediate spaces.
 */
public class TeleportMove implements ConstantMoveBehavior {
    private final MoveInstruction moveInstruction;

    /**
     * Creates a teleport movement behavior to specified absolute coordinates.
     *
     * @param verticalCoordinate the target vertical coordinate (absolute position)
     * @param horizontalCoordinate the target horizontal coordinate (absolute position)
     */
    public TeleportMove(int verticalCoordinate, int horizontalCoordinate) {
        moveInstruction = new MoveInstruction();
        Tuple<Integer, Integer> direction = new Tuple<>(verticalCoordinate, horizontalCoordinate);
        moveInstruction.addDirection(direction);
    }

    /**
     * Returns the teleport instruction with a single step to the target coordinates.
     *
     * @return the move instruction containing the teleport destination
     */
    @Override
    public MoveInstruction getMoveInstruction() {
        return moveInstruction;
    }
    
}
