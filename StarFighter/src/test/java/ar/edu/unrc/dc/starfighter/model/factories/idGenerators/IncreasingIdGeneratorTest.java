package ar.edu.unrc.dc.starfighter.model.factories.idGenerators;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class IncreasingIdGeneratorTest {
    
    @Test
    void testStartsAtInitialValue() {
        // Arrange
        int start = 1;
        IncreasingIdGenerator generator = new IncreasingIdGenerator(start);
        
        // Act
        int firstId = generator.nextId();
        
        // Assert
        assertEquals(1, firstId);
    }
    
    @Test
    void testIncrementsSequentially() {
        // Arrange
        int start = 1;
        IncreasingIdGenerator generator = new IncreasingIdGenerator(start);
        
        // Act
        int id1 = generator.nextId();
        int id2 = generator.nextId();
        int id3 = generator.nextId();
        
        // Assert
        assertEquals(1, id1);
        assertEquals(2, id2);
        assertEquals(3, id3);
    }

}