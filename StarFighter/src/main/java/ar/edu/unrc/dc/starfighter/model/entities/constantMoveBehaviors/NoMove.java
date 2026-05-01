package ar.edu.unrc.dc.starfighter.model.entities.constantMoveBehaviors;

import ar.edu.unrc.dc.starfighter.model.instructions.MoveInstruction;

/**
 * Movement behavior for stationary entities that do not move.
 * Used for entities like mines or static obstacles that remain in place.
 */
public class NoMove implements ConstantMoveBehavior {
    private final MoveInstruction moveInstruction;

    /**
     * Creates a no-movement behavior with an empty move instruction.
     */
    public NoMove() {
        moveInstruction = new MoveInstruction();
    }

    /**
     * Returns an empty movement instruction indicating no movement.
     *
     * @return an empty move instruction with no directional steps
     */
    @Override
    public MoveInstruction getMoveInstruction() {
        return moveInstruction;
    }
    
}
