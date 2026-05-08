package towerDefense.board;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CellTest {

    @Test
    public void testCellConstructorAndGetters() {
        Cell c = new Cell(5, 10);
        assertEquals(5, c.getX());
        assertEquals(10, c.getY());
    }

    @Test
    public void testIsAPath() {
        Cell c = new Cell(0, 0);
        assertFalse(c.isAPath());
    }

    @Test
    public void testEquals() {
        Cell c1 = new Cell(2, 3);
        Cell c2 = new Cell(2, 3);
        Cell c3 = new Cell(4, 5);

        assertEquals(c1, c2);
        assertNotEquals(c1, c3);
        assertNotEquals(c1, "Not a cell");
    }

    @Test
    public void testToString() {
        Cell c = new Cell(0, 0);
        assertEquals(" ", c.toString());
    }
}