package towerDefense.board;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for the InvalidBoardException.
 */
public class InvalidBoardExceptionTest {

    /**
     * Tests the constructor without a message.
     * Verifies that the exception is created without error.
     */
    @Test
    public void testEmptyConstructor() {
        InvalidBoardException ex = new InvalidBoardException();
        assertNotNull(ex, "The exception must be instantiated correctly");
        assertNull(ex.getMessage(), "The message should be null for the empty constructor");
    }

    /**
     * Tests the constructor with a custom message.
     * Verifies that the message is correctly stored and retrievable.
     */
    @Test
    public void testMessageConstructor() {
        String msg = "Board size error";
        InvalidBoardException ex = new InvalidBoardException(msg);
        assertEquals(msg, ex.getMessage(), "The exception message must match");
    }
}