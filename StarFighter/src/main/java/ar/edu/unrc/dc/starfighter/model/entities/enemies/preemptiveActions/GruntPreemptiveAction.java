package ar.edu.unrc.dc.starfighter.model.entities.enemies.preemptiveActions;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unrc.dc.starfighter.model.instructions.ActionInstruction;
import ar.edu.unrc.dc.starfighter.model.instructions.StatModifierInstruction;
import ar.edu.unrc.dc.starfighter.model.instructions.StatType;

/**
 * Preemptive behavior for a Grunt enemy.
 *
 * <p>On PASS and POWER: increases max health and heals current health by
 * different amounts. The turn continuation is left to the caller; this class
 * does not modify {@link #endTurn}.</p>
 */
public class GruntPreemptiveAction extends PreemptiveAction {

    private static final int PASS_HEALTH_INCREASE = 10;
    private static final int POWER_HEALTH_INCREASE = 20;

    private final List<ActionInstruction> passActions;
    private final List<ActionInstruction> powerActions;

    /**
     * Creates the Grunt preemptive action, preparing pass/power instruction
     * lists.
     */
    public GruntPreemptiveAction(){
        endTurn = false;
        this.passActions = buildPassActions();
        this.powerActions = buildPowerActions();
    }

    /**
     * Builds the PASS actions: increase max health and heal.
     *
     * @return the prepared PASS action list
     */
    private List<ActionInstruction> buildPassActions() {
        List<ActionInstruction> actions = new ArrayList<>();
        actions.add(createMaxHealthIncreaseInstruction(PASS_HEALTH_INCREASE));
        actions.add(createHealInstruction(PASS_HEALTH_INCREASE));
        return actions;
    }

    /**
     * Builds the POWER actions: increase max health and heal (larger amount).
     *
     * @return the prepared POWER action list
     */
    private List<ActionInstruction> buildPowerActions() {
        List<ActionInstruction> actions = new ArrayList<>();
        actions.add(createMaxHealthIncreaseInstruction(POWER_HEALTH_INCREASE));
        actions.add(createHealInstruction(POWER_HEALTH_INCREASE));
        return actions;
    }

    /**
     * Creates a max-health increase instruction.
     *
     * @param amount health points to add to max health
     * @return a stat modifier instruction for max health
     */
    private StatModifierInstruction createMaxHealthIncreaseInstruction(int amount) {
        return new StatModifierInstruction(StatType.MAX_HEALTH, amount);
    }

    /**
     * Creates a heal instruction for current health.
     *
     * @param amount health points to heal
     * @return a stat modifier instruction for current health
     */
    private StatModifierInstruction createHealInstruction(int amount) {
        return new StatModifierInstruction(StatType.CURRENT_HEALTH, amount);
    }

    /**
     * Returns the PASS preemptive actions.
     *
     * @return prepared PASS actions
     */
    @Override
    protected List<ActionInstruction> getPassPreemptiveActionsInstructions(){
        return passActions;
    }

    /**
     * Returns the POWER preemptive actions.
     *
     * @return prepared POWER actions
     */
    @Override
    protected List<ActionInstruction> getPowerPreemptiveActionsInstructions(){
        return powerActions;
    }
    
}
