package ar.edu.unrc.dc.starfighter.model.entities.enemies.preemptiveActions;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.entities.constantMoveBehaviors.ConstantSpeedMove;
import ar.edu.unrc.dc.starfighter.model.equipment.weapons.ShootSpecifics;
import ar.edu.unrc.dc.starfighter.model.equipment.weapons.ShootSpecificationsList;
import ar.edu.unrc.dc.starfighter.model.equipment.weapons.SimpleEnemyWeapon;
import ar.edu.unrc.dc.starfighter.model.factories.idGenerators.DecreasingIdGeneratorSingleton;
import ar.edu.unrc.dc.starfighter.model.factories.projectiles.ConstantSpeedProjectileFactory;
import ar.edu.unrc.dc.starfighter.model.instructions.ActionInstruction;
import ar.edu.unrc.dc.starfighter.model.instructions.FireInstruction;
import ar.edu.unrc.dc.starfighter.model.instructions.MoveInstruction;
import ar.edu.unrc.dc.starfighter.model.instructions.StatModifierInstruction;
import ar.edu.unrc.dc.starfighter.model.instructions.StatType;

/**
 * Preemptive behavior for a Fighter enemy.
 *
 * <p>On PASS: moves left and fires a strong projectile, then ends the enemy
 * turn. On FIRE: increases its armour and continues the turn.</p>
 */
public class FighterPreemptiveAction extends PreemptiveAction {
    
    private static final int PASS_MOVEMENT_SPEED = -6;
    private static final int PASS_PROJECTILE_SPEED = -10;
    private static final int PASS_PROJECTILE_DAMAGE = 100;
    private static final int FIRE_ARMOUR_INCREASE = 1;

    private final List<ActionInstruction> passActions;
    private final List<ActionInstruction> fireActions;

    /**
     * Creates the Fighter preemptive action, preparing static pass/fire
     * instruction lists.
     */
    public FighterPreemptiveAction(){
        endTurn = false;
        this.passActions = buildPassActions();
        this.fireActions = buildFireActions();
    }

    /**
     * Builds the preemptive actions executed when the starfighter passes:
     * move left and fire a heavy projectile.
     *
     * @return the prepared PASS action list
     */
    private List<ActionInstruction> buildPassActions() {
        List<ActionInstruction> actions = new ArrayList<>();
        actions.add(createMoveLeftInstruction(PASS_MOVEMENT_SPEED));
        actions.add(createFireLeftInstruction(PASS_PROJECTILE_SPEED, PASS_PROJECTILE_DAMAGE));
        return actions;
    }

    /**
     * Builds the preemptive actions executed when the starfighter fires:
     * increase armour.
     *
     * @return the prepared FIRE action list
     */
    private List<ActionInstruction> buildFireActions() {
        List<ActionInstruction> actions = new ArrayList<>();
        actions.add(createArmourIncreaseInstruction(FIRE_ARMOUR_INCREASE));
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
     * Creates a firing instruction that spawns a projectile to the left.
     *
     * @param projectileSpeed horizontal speed of the projectile (negative = left)
     * @param damage damage dealt by the projectile
     * @return a fire instruction prepared with a simple enemy weapon
     */
    private FireInstruction createFireLeftInstruction(int projectileSpeed, int damage) {
        Tuple<Integer, Integer> spawnPosition = new Tuple<>(0, -1);
        ConstantSpeedProjectileFactory projectileFactory = new ConstantSpeedProjectileFactory(
            DecreasingIdGeneratorSingleton.getInstance(), 
            0, 
            projectileSpeed, 
            damage, 
            false
        );
        
        ShootSpecificationsList shootQueue = new ShootSpecificationsList();
        shootQueue.addSpecification(new ShootSpecifics(spawnPosition, projectileFactory));
        
        SimpleEnemyWeapon weapon = new SimpleEnemyWeapon(shootQueue);
        return weapon.getFireInstruction();
    }

    /**
     * Creates an armour-increase instruction.
     *
     * @param amount armour points to add
     * @return a stat modifier instruction for armour
     */
    private StatModifierInstruction createArmourIncreaseInstruction(int amount) {
        return new StatModifierInstruction(StatType.ARMOUR, amount);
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
     * Returns the FIRE preemptive actions and keeps the enemy turn active.
     *
     * @return prepared FIRE actions
     */
    @Override
    protected List<ActionInstruction> getFirePreemptiveActionsInstructions(){
        endTurn = false;
        return fireActions;
    }
}
