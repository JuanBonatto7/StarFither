package ar.edu.unrc.dc.starfighter.model.entities.enemies.preemptiveActions;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.entities.constantMoveBehaviors.ConstantSpeedMove;
import ar.edu.unrc.dc.starfighter.model.factories.enemies.InterceptorFactory;
import ar.edu.unrc.dc.starfighter.model.factories.idGenerators.IncreasingIdGeneratorSingleton;
import ar.edu.unrc.dc.starfighter.model.instructions.ActionInstruction;
import ar.edu.unrc.dc.starfighter.model.instructions.MoveInstruction;
import ar.edu.unrc.dc.starfighter.model.instructions.SpawnInstruction;
import ar.edu.unrc.dc.starfighter.model.instructions.StatModifierInstruction;
import ar.edu.unrc.dc.starfighter.model.instructions.StatType;

/**
 * Preemptive behavior for a Carrier enemy.
 *
 * <p>On PASS: moves left and spawns two Interceptors (one above, one below),
 * then ends the enemy turn. On POWER: increases regeneration and continues the
 * turn.</p>
 */
public class CarrierPreemptiveAction extends PreemptiveAction{

    private static final int PASS_MOVEMENT_SPEED = -2;
    private static final int POWER_REGEN_INCREASE = 10;

    private final List<ActionInstruction> passActions;
    private final List<ActionInstruction> powerActions;

    /**
     * Creates the Carrier preemptive action, preparing static pass/power
     * instruction lists.
     */
    public CarrierPreemptiveAction(){
        endTurn = false;
        this.passActions = buildPassActions();
        this.powerActions = buildPowerActions();
    }

    /**
     * Builds the preemptive actions for PASS: move left and spawn two
     * Interceptors.
     *
     * @return the prepared PASS action list
     */
    private List<ActionInstruction> buildPassActions() {
        List<ActionInstruction> actions = new ArrayList<>();
        actions.add(createMoveLeftInstruction(PASS_MOVEMENT_SPEED));
        actions.add(createSpawnTwoInterceptorsInstruction());
        return actions;
    }

    /**
     * Builds the preemptive actions for POWER: increase regeneration.
     *
     * @return the prepared POWER action list
     */
    private List<ActionInstruction> buildPowerActions() {
        List<ActionInstruction> actions = new ArrayList<>();
        actions.add(createRegenIncreaseInstruction(POWER_REGEN_INCREASE));
        return actions;
    }

    /**
     * Creates a movement instruction to shift horizontally to the left.
     *
     * @param horizontalSpeed negative values move left; zero keeps column
     * @return movement instruction with constant speed
     */
    private MoveInstruction createMoveLeftInstruction(int horizontalSpeed) {
        ConstantSpeedMove move = new ConstantSpeedMove(0, horizontalSpeed);
        return move.getMoveInstruction();
    }

    /**
     * Creates a spawn instruction for two Interceptors: one above and one below
     * the current carrier position.
     *
     * @return spawn instruction containing both spawns
     */
    private SpawnInstruction createSpawnTwoInterceptorsInstruction() {
        SpawnInstruction spawnInstruction = new SpawnInstruction();
        
        Tuple<Integer, Integer> abovePosition = new Tuple<>(-1, 0);
        InterceptorFactory aboveFactory = new InterceptorFactory(IncreasingIdGeneratorSingleton.getInstance());
        spawnInstruction.addSpawn(abovePosition, aboveFactory);
        
        Tuple<Integer, Integer> belowPosition = new Tuple<>(1, 0);
        InterceptorFactory belowFactory = new InterceptorFactory(IncreasingIdGeneratorSingleton.getInstance());
        spawnInstruction.addSpawn(belowPosition, belowFactory);
        
        return spawnInstruction;
    }

    /**
     * Creates a regeneration increase instruction.
     *
     * @param regenAmount amount of regeneration to add
     * @return a stat modifier instruction for regeneration
     */
    private StatModifierInstruction createRegenIncreaseInstruction(int regenAmount) {
        return new StatModifierInstruction(StatType.REGEN, regenAmount);
    }

    /**
     * Returns the PASS preemptive actions and ends the enemy turn.
     *
     * @return prepared PASS actions
     */
    @Override
    protected List<ActionInstruction> getPassPreemptiveActionsInstructions(){
        endTurn = true;
        return passActions;
    }

    /**
     * Returns the POWER preemptive actions and keeps the enemy turn active.
     *
     * @return prepared POWER actions
     */
    @Override
    protected List<ActionInstruction> getPowerPreemptiveActionsInstructions(){
        endTurn = false;
        return powerActions;
    }
}
