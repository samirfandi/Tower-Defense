package towerDefense.board;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RandomPathBoardTest {

    @Test
    public void testValidBoardConstructor() throws InvalidBoardException {
        Board board = new RandomPathBoard(10, 15);
        assertEquals(10, board.getWidth());
        assertEquals(15, board.getheight());
    }

    @Test
    public void testInvalidBoardDimensions() {
        assertThrows(InvalidBoardException.class, () -> new RandomPathBoard(3, 10));
        assertThrows(InvalidBoardException.class, () -> new RandomPathBoard(10, 2));
    }

    @Test
    public void testGetCellAndBoundaries() throws InvalidBoardException, InvalidPositionException {
        Board board = new RandomPathBoard(5, 5);
        assertNotNull(board.getCell(0, 0));
        
        assertThrows(InvalidPositionException.class, () -> board.getCell(-1, 0));
        assertThrows(InvalidPositionException.class, () -> board.getCell(0, 5));
    }

    @Test
    public void testIsEdgeCell() throws InvalidBoardException {
        Board board = new RandomPathBoard(5, 5);
        assertTrue(board.isEdgeCell(new Cell(0, 2)));
        assertFalse(board.isEdgeCell(new Cell(2, 2)));
    }

    @Test
    public void testGeneratePath() throws InvalidBoardException, InvalidPositionException {
        RandomPathBoard board = new RandomPathBoard(10, 10);
        board.generatePath();

        assertFalse(board.getPath()[0].isEmpty(), "The path should not be empty");
        // Le chemin aléatoire commence toujours à gauche (x=0) dans votre implémentation actuelle
        assertEquals(0, board.getPath()[0].get(0).getX());
    }
}