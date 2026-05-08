package towerDefense.board;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for the InvalidPositionException.
 */
public class InvalidPositionExceptionTest {

    /**
     * Tests the constructor without a message.
     */
    @Test
    public void testEmptyConstructor() {
        InvalidPositionException ex = new InvalidPositionException();
        assertNotNull(ex, "The exception must be instantiated correctly");
    }

    /**
     * Tests the constructor with a custom message.
     */
    @Test
    public void testMessageConstructor() {
        String msg = "Coordinates out of bounds";
        InvalidPositionException ex = new InvalidPositionException(msg);
        assertEquals(msg, ex.getMessage(), "The exception message must be retrievable");
    }
}