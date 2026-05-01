package ar.edu.unrc.dc.starfighter.model.entities.constantMoveBehaviors;

import ar.edu.unrc.dc.starfighter.model.instructions.MoveInstruction;

/**
 * Contract for movement behaviors that produce a sequence of board steps.
 * Implementations encapsulate how an entity moves each turn (e.g., constant,
 * accelerating, no movement, teleport), returning the directions to apply.
 */
public interface ConstantMoveBehavior {

    /**
     * Builds the movement instruction for the current turn.
     * Implementations may update their internal state (e.g., speed) between calls.
     *
     * @return a {@code MoveInstruction} containing the ordered step directions
     */
    public MoveInstruction getMoveInstruction();
}
