package ar.edu.unrc.dc.starfighter.model.instructions;

/**
 * Instruction for healing allies within a vision range.
 * This instruction is processed at runtime to identify and heal
 * all enemies within the specified range.
 */
public class HealInstruction implements ActionInstruction {
    private final int healAmount;
    private final int visionRange;

    /**
     * Creates a heal instruction.
     *
     * @param healAmount the amount of health to restore
     * @param visionRange the vision range to identify allies to heal
     */
    public HealInstruction(int healAmount, int visionRange) {
        this.healAmount = healAmount;
        this.visionRange = visionRange;
    }

    public int getHealAmount() {
        return healAmount;
    }

    public int getVisionRange() {
        return visionRange;
    }

    /**
     * Returns the type of this instruction.
     *
     * @return ActionInstructionType.HEAL
     */
    @Override
    public ActionInstructionType getInstructionType() {
        return ActionInstructionType.HEAL;
    }
}
