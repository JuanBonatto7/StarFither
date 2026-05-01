package ar.edu.unrc.dc.starfighter.model.entities.enemies.regularActions;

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
import ar.edu.unrc.dc.starfighter.model.instructions.HealInstruction;
import ar.edu.unrc.dc.starfighter.model.instructions.MoveInstruction;

/**
 * Regular action behavior for a Pylon enemy.
 *
 * <p>When not seen, pylons move and heal nearby allies. When seen, pylons move
 * faster and fire a strong projectile instead.</p>
 */
public class PylonRegularAction extends RegularAction {

    private static final int VISION_RANGE = 5;
    private static final int HEAL_AMOUNT = 10;
    private static final int NOT_SEEN_MOVEMENT_SPEED = -2;
    private static final int SEEN_MOVEMENT_SPEED = -1;
    private static final int SEEN_PROJECTILE_SPEED = -2;
    private static final int SEEN_PROJECTILE_DAMAGE = 70;

    private final List<ActionInstruction> notSeenActions;
    private final List<ActionInstruction> seenActions;

    /**
     * Creates the Pylon regular action, preparing static action lists for both
     * visibility states.
     */
    public PylonRegularAction() {
        this.notSeenActions = buildNotSeenActions();
        this.seenActions = buildSeenActions();
    }

    /**
     * Builds the action list for when the pylon is not seen: move left and
     * heal allies.
     */
    private List<ActionInstruction> buildNotSeenActions() {
        List<ActionInstruction> actions = new ArrayList<>();
        actions.add(createMoveLeftInstruction(NOT_SEEN_MOVEMENT_SPEED));
        actions.add(createHealInstruction());
        return actions;
    }

    /**
     * Builds the action list for when the pylon is seen: move faster and fire
     * strong projectile.
     */
    private List<ActionInstruction> buildSeenActions() {
        List<ActionInstruction> actions = new ArrayList<>();
        actions.add(createMoveLeftInstruction(SEEN_MOVEMENT_SPEED));
        actions.add(createFireLeftInstruction(SEEN_PROJECTILE_SPEED, SEEN_PROJECTILE_DAMAGE));
        return actions;
    }

    /**
     * Creates a movement instruction to the left with the specified speed.
     *
     * @param horizontalSpeed negative values move left
     * @return movement instruction with constant speed
     */
    private MoveInstruction createMoveLeftInstruction(int horizontalSpeed) {
        ConstantSpeedMove move = new ConstantSpeedMove(0, horizontalSpeed);
        return move.getMoveInstruction();
    }

    /**
     * Creates a heal instruction for nearby allies within vision range.
     *
     * @return heal instruction
     */
    private HealInstruction createHealInstruction() {
        return new HealInstruction(HEAL_AMOUNT, VISION_RANGE);
    }

    /**
     * Creates a fire instruction with a strong projectile spawned to the left.
     *
     * @param projectileSpeed horizontal speed (negative = left)
     * @param damage damage dealt by the projectile
     * @return fire instruction ready to execute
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

    @Override
    protected List<ActionInstruction> getNotSeenActionsInstructions() {
        return notSeenActions;
    }

    @Override
    protected List<ActionInstruction> getSeenActionsInstructions() {
        return seenActions;
    }
}
