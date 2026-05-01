package ar.edu.unrc.dc.starfighter.model.entities.constantMoveBehaviors;

import ar.edu.unrc.dc.starfighter.model.instructions.MoveInstruction;
import ar.edu.unrc.dc.starfighter.model.Tuple;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LinearGenericMoveTest {

    /**
     * Test for movement where vertical speed is greater than horizontal speed.
     * Example: vertical speed = 3, horizontal speed = 1
     * The projectile should move mainly in vertical direction with intercalated horizontal steps.
     */
    @Test
    void testGetMoveInstructionWithVerticalDominantMovement() {
        // Arrange: create a movement with greater vertical speed (3 vertical, 1 horizontal)
        ConstantSpeedMove move = new ConstantSpeedMove(3, 1);
        
        // Act: get movement instructions
        MoveInstruction instruction = move.getMoveInstruction();
        
        // Assert: verify there are 3 steps (the maximum of absolute speeds)
        assertEquals(3, instruction.getDirections().size(), 
            "There should be 3 steps when vertical speed is 3");
        
        // Verify that the total sum of deltas is correct
        int totalVertical = 0;
        int totalHorizontal = 0;
        for (Tuple<Integer, Integer> direction : instruction.getDirections()) {
            totalVertical += direction.getFirst();
            totalHorizontal += direction.getSecond();
        }
        
        assertEquals(3, totalVertical, "Total vertical displacement should be 3");
        assertEquals(1, totalHorizontal, "Total horizontal displacement should be 1");
        
        // Verify that at least one step has diagonal movement (vertical and horizontal)
        boolean hasDiagonalStep = instruction.getDirections().stream()
            .anyMatch(dir -> dir.getFirst() != 0 && dir.getSecond() != 0);
        assertTrue(hasDiagonalStep, 
            "There should be at least one diagonal step when there is movement in both directions");
    }

    /**
     * Test for movement where horizontal speed is greater than vertical speed.
     * Example: horizontal speed = 4, vertical speed = 1
     * The projectile should move mainly in horizontal direction with intercalated vertical steps.
     */
    @Test
    void testGetMoveInstructionWithHorizontalDominantMovement() {
        // Arrange: create a movement with greater horizontal speed (1 vertical, 4 horizontal)
        ConstantSpeedMove move = new ConstantSpeedMove(1, 4);
        
        // Act: get movement instructions
        MoveInstruction instruction = move.getMoveInstruction();
        
        // Assert: verify there are 4 steps (the maximum of absolute speeds)
        assertEquals(4, instruction.getDirections().size(), 
            "There should be 4 steps when horizontal speed is 4");
        
        // Verify that the total sum of deltas is correct
        int totalVertical = 0;
        int totalHorizontal = 0;
        for (Tuple<Integer, Integer> direction : instruction.getDirections()) {
            totalVertical += direction.getFirst();
            totalHorizontal += direction.getSecond();
        }
        
        assertEquals(1, totalVertical, "Total vertical displacement should be 1");
        assertEquals(4, totalHorizontal, "Total horizontal displacement should be 4");
        
        // Verify that at least one step has diagonal movement (vertical and horizontal)
        boolean hasDiagonalStep = instruction.getDirections().stream()
            .anyMatch(dir -> dir.getFirst() != 0 && dir.getSecond() != 0);
        assertTrue(hasDiagonalStep, 
            "There should be at least one diagonal step when there is movement in both directions");
    }
}
