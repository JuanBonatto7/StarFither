package ar.edu.unrc.dc.starfighter.model.instructions;

import java.util.ArrayList;
import java.util.List;

import ar.edu.unrc.dc.starfighter.model.Tuple;
import ar.edu.unrc.dc.starfighter.model.entities.projectiles.Projectile;

/**
 * Instruction for firing projectiles in specified directions.
 * Maintains parallel lists of directions and projectiles to be fired.
 */
public class FireInstruction implements ActionInstruction {
    private final List<Tuple<Integer, Integer>> directions;
    private final List<Projectile> projectiles;

    /**
     * Creates a new fire instruction with empty directions and projectiles.
     */
    public FireInstruction() {
        this.directions = new ArrayList<>();
        this.projectiles = new ArrayList<>();
    }

    /**
     * Adds a projectile to be fired in the specified direction.
     *
     * @param direction the direction tuple (row, column) to fire the projectile
     * @param projectile the projectile to fire
     */
    public void addFire(Tuple<Integer, Integer> direction, Projectile projectile) {
        directions.add(direction);
        projectiles.add(projectile);
    }

    public List<Tuple<Integer, Integer>> getDirections() {
        return directions;
    }

    public List<Projectile> getProjectiles() {
        return projectiles;
    }

    /**
     * Returns the type of this instruction.
     *
     * @return ActionInstructionType.FIRE
     */
    @Override
    public ActionInstructionType getInstructionType() {
        return ActionInstructionType.FIRE;
    }
}
