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
import ar.edu.unrc.dc.starfighter.model.instructions.MoveInstruction;

/**
 * Regular action behavior for a Fighter enemy.
 *
 * <p>When not seen, moves slowly and fires a weak projectile. When seen,
 * moves faster and fires a stronger projectile.</p>
 */
public class FighterRegularAction extends RegularAction {

    private static final int NOT_SEEN_MOVEMENT_SPEED = -3;
    private static final int NOT_SEEN_PROJECTILE_SPEED = -3;
    private static final int NOT_SEEN_PROJECTILE_DAMAGE = 20;
    
    private static final int SEEN_MOVEMENT_SPEED = -1;
    private static final int SEEN_PROJECTILE_SPEED = -6;
    private static final int SEEN_PROJECTILE_DAMAGE = 50;

    private final List<ActionInstruction> notSeenActions;
    private final List<ActionInstruction> seenActions;

    /**
     * Creates the Fighter regular action, preparing static action lists for
     * both visibility states.
     */
    public FighterRegularAction() {
        this.notSeenActions = buildNotSeenActions();
        this.seenActions = buildSeenActions();
    }

    /**
     * Builds the action list for when the fighter is not seen: move and fire
     * weak projectile.
     */
    private List<ActionInstruction> buildNotSeenActions() {
        List<ActionInstruction> actions = new ArrayList<>();
        actions.add(createMoveLeftInstruction(NOT_SEEN_MOVEMENT_SPEED));
        actions.add(createFireLeftInstruction(NOT_SEEN_PROJECTILE_SPEED, NOT_SEEN_PROJECTILE_DAMAGE));
        return actions;
    }

    /**
     * Builds the action list for when the fighter is seen: move faster and
     * fire strong projectile.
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
     * Creates a fire instruction with a projectile spawned to the left.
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
