package towerDefense.board;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for the PathCell class.
 */
public class PathCellTest {

    @Test
    public void testPathCellConstructor() {
        PathCell pc = new PathCell(3, 7);
        assertEquals(3, pc.getX());
        assertEquals(7, pc.getY());
    }

    @Test
    public void testIsAPath() {
        PathCell pc = new PathCell(0, 0);
        assertTrue(pc.isAPath(), "PathCell.isAPath() must return true");
    }

    @Test
    public void testToString() {
        PathCell pc = new PathCell(1, 1);
        assertEquals("X", pc.toString(), "PathCell should be displayed as 'X'");
    }

    @Test
    public void testInheritance() {
        PathCell pc = new PathCell(5, 5);
        assertTrue(pc instanceof Cell, "PathCell must inherit from Cell");
    }

    /**
     * NOUVEAU TEST : Vérifie que la subdivision est bien initialisée aléatoirement entre 8 et 15.
     */
    @Test
    public void testSubdivision() {
        // On en crée plusieurs pour vérifier statistiquement (ou juste les bornes)
        for(int i = 0; i < 50; i++) {
            PathCell pc = new PathCell(0, 0);
            int sub = pc.getSubdivision();
            assertTrue(sub >= 8 && sub <= 15, "Subdivision must be between 8 and 15. Got: " + sub);
        }
    }

    /**
     * NOUVEAU TEST : Vérifie les getters et setters de la position dans le chemin.
     */
    @Test
    public void testPositionInPath() {
        PathCell pc = new PathCell(0, 0);
        pc.setPosition(5);
        assertEquals(5, pc.getPosition(), "Position should be 5");
        
        pc.setPosition(0);
        assertEquals(0, pc.getPosition(), "Position should be 0");
    }
}