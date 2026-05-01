package ar.edu.unrc.dc.starfighter.model.entities.constantMoveBehaviors;

import ar.edu.unrc.dc.starfighter.model.instructions.MoveInstruction;
import ar.edu.unrc.dc.starfighter.model.Tuple;

/**
 * Abstract base class for linear movement behaviors using Bresenham-like line drawing algorithm.
 * Generates smooth movement instructions for entities moving in straight lines across the board,
 * handling both axis-aligned and diagonal movements efficiently.
 */
public abstract class LinearGenericMove implements ConstantMoveBehavior {
    protected int verticalSpeed;
    protected int horizontalSpeed;

    /**
     * Creates a linear movement behavior with specified velocities.
     *
     * @param verticalSpeed the vertical movement speed (positive down, negative up)
     * @param horizontalSpeed the horizontal movement speed (positive right, negative left)
     */
    public LinearGenericMove(int verticalSpeed, int horizontalSpeed) {
        this.verticalSpeed = verticalSpeed;
        this.horizontalSpeed = horizontalSpeed;
    }

    /**
     * Generates movement instructions for linear movement from origin using Bresenham-like algorithm.
     * Calculates step-by-step directions based on current speed and then updates speed for next call.
     *
     * @return the move instruction containing all individual step directions
     */
    @Override
    public MoveInstruction getMoveInstruction() {
        MoveInstruction moveInstruction = new MoveInstruction();
        
        int horizontalDirection = Integer.signum(horizontalSpeed);
        int verticalDirection = Integer.signum(verticalSpeed);
        int absHorizontal = Math.abs(horizontalSpeed);
        int absVertical = Math.abs(verticalSpeed);
        
        if (isDiagonalMovement(absHorizontal, absVertical)) {
            addDiagonalSteps(moveInstruction, horizontalDirection, verticalDirection, absHorizontal);
        } else if (isHorizontalDominant(absHorizontal, absVertical)) {
            addHorizontalDominantSteps(moveInstruction, horizontalDirection, verticalDirection, absHorizontal, absVertical);
        } else {
            addVerticalDominantSteps(moveInstruction, horizontalDirection, verticalDirection, absHorizontal, absVertical);
        }
        
        updateSpeed();
        return moveInstruction;
    }
    
    /**
     * Updates the speed values after generating movement instructions.
     * Subclasses implement this to define speed change behavior (constant, accelerating, etc.).
     */
    protected abstract void updateSpeed();
    
    /**
     * Checks if the movement is perfectly diagonal (45-degree angle).
     *
     * @param absHorizontal absolute horizontal speed
     * @param absVertical absolute vertical speed
     * @return true if horizontal and vertical speeds are equal
     */
    private boolean isDiagonalMovement(int absHorizontal, int absVertical) {
        return absHorizontal == absVertical;
    }
    
    /**
     * Checks if horizontal movement dominates over vertical movement.
     *
     * @param absHorizontal absolute horizontal speed
     * @param absVertical absolute vertical speed
     * @return true if horizontal speed exceeds vertical speed
     */
    private boolean isHorizontalDominant(int absHorizontal, int absVertical) {
        return absHorizontal > absVertical;
    }
    
    /**
     * Adds diagonal movement steps when horizontal and vertical speeds are equal.
     * Each step moves one unit in both directions simultaneously.
     *
     * @param moveInstruction the instruction to add steps to
     * @param horizontalDirection the horizontal direction (-1, 0, or 1)
     * @param verticalDirection the vertical direction (-1, 0, or 1)
     * @param steps the number of diagonal steps to add
     */
    private void addDiagonalSteps(MoveInstruction moveInstruction, int horizontalDirection, 
                                   int verticalDirection, int steps) {
        for (int i = 0; i < steps; i++) {
            moveInstruction.addDirection(new Tuple<>(verticalDirection, horizontalDirection));
        }
    }
    
    /**
     * Adds movement steps when horizontal movement dominates using Bresenham's algorithm.
     * Distributes vertical steps evenly across horizontal steps for smooth diagonal-like movement.
     *
     * @param moveInstruction the instruction to add steps to
     * @param horizontalDirection the horizontal direction (-1, 0, or 1)
     * @param verticalDirection the vertical direction (-1, 0, or 1)
     * @param absHorizontal absolute horizontal speed (dominant axis)
     * @param absVertical absolute vertical speed (minor axis)
     */
    private void addHorizontalDominantSteps(MoveInstruction moveInstruction, int horizontalDirection,
                                            int verticalDirection, int absHorizontal, int absVertical) {
        int error = absHorizontal / 2;
        
        for (int i = 0; i < absHorizontal; i++) {
            error -= absVertical;
            
            if (shouldMoveVertically(error)) {
                moveInstruction.addDirection(new Tuple<>(verticalDirection, horizontalDirection));
                error += absHorizontal;
            } else {
                moveInstruction.addDirection(new Tuple<>(0, horizontalDirection));
            }
        }
    }
    
    /**
     * Adds movement steps when vertical movement dominates using Bresenham's algorithm.
     * Distributes horizontal steps evenly across vertical steps for smooth diagonal-like movement.
     *
     * @param moveInstruction the instruction to add steps to
     * @param horizontalDirection the horizontal direction (-1, 0, or 1)
     * @param verticalDirection the vertical direction (-1, 0, or 1)
     * @param absHorizontal absolute horizontal speed (minor axis)
     * @param absVertical absolute vertical speed (dominant axis)
     */
    private void addVerticalDominantSteps(MoveInstruction moveInstruction, int horizontalDirection,
                                          int verticalDirection, int absHorizontal, int absVertical) {
        int error = absVertical / 2;
        
        for (int i = 0; i < absVertical; i++) {
            error -= absHorizontal;
            
            if (shouldMoveHorizontally(error)) {
                moveInstruction.addDirection(new Tuple<>(verticalDirection, horizontalDirection));
                error += absVertical;
            } else {
                moveInstruction.addDirection(new Tuple<>(verticalDirection, 0));
            }
        }
    }
    
    /**
     * Determines if a vertical step should be taken based on Bresenham error accumulation.
     *
     * @param error the current error accumulator value
     * @return true if error is negative, indicating a vertical step is needed
     */
    private boolean shouldMoveVertically(int error) {
        return error < 0;
    }
    
    /**
     * Determines if a horizontal step should be taken based on Bresenham error accumulation.
     *
     * @param error the current error accumulator value
     * @return true if error is negative, indicating a horizontal step is needed
     */
    private boolean shouldMoveHorizontally(int error) {
        return error < 0;
    }
}
