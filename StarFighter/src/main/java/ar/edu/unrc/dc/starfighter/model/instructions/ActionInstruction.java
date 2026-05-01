package ar.edu.unrc.dc.starfighter.model.instructions;

/**
 * Interface for action instructions executed by entities in the game.
 * All action instructions must provide their instruction type.
 */
public interface ActionInstruction {
    /**
     * Gets the type of this action instruction.
     *
     * @return the ActionInstructionType of this instruction
     */
    ActionInstructionType getInstructionType();
}
