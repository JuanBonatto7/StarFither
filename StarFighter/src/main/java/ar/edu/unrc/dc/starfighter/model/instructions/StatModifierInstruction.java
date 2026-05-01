package ar.edu.unrc.dc.starfighter.model.instructions;

/**
 * Instruction for modifying an entity's stat by a specified amount.
 * Used for temporary or permanent stat adjustments during gameplay.
 */
public class StatModifierInstruction implements ActionInstruction {
    private final StatType statType;
    private final int amount;

    /**
     * Creates a stat modifier instruction.
     *
     * @param statType the type of stat to modify
     * @param amount the amount to modify the stat by (can be positive or negative)
     */
    public StatModifierInstruction(StatType statType, int amount) {
        this.statType = statType;
        this.amount = amount;
    }

    public StatType getStatType() {
        return statType;
    }

    public int getAmount() {
        return amount;
    }

    /**
     * Returns the type of this instruction.
     *
     * @return ActionInstructionType.STAT_MODIFIER
     */
    @Override
    public ActionInstructionType getInstructionType() {
        return ActionInstructionType.STAT_MODIFIER;
    }
}
