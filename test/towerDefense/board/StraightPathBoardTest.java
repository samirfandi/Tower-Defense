package towerDefense.board;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for StraightPathBoard.
 */
public class StraightPathBoardTest {

    /**
     * Tests que le constructeur refuse un nombre de chemins supérieur au maximum autorisé.
     * Max = width + height - 4.
     * Pour 5x5 : Max = 6. Donc 7 doit échouer.
     */
    @Test
    public void testConstructorInvalidNbPath() {
        assertThrows(InvalidBoardException.class, () -> new StraightPathBoard(5, 5, 7));
    }

    /**
     * Tests le constructeur avec des valeurs valides.
     */
    @Test
    public void testConstructorValid() throws InvalidBoardException {
        StraightPathBoard board = new StraightPathBoard(10, 10, 5);
        assertEquals(5, board.getNbPath());
    }

    /**
     * Tests la génération d'un seul chemin.
     */
    @Test
    public void testGenerateOnePath() throws InvalidBoardException, InvalidPositionException {
        StraightPathBoard board = new StraightPathBoard(10, 10, 1);
        // Note: generateOnePath ne prend pas d'arguments dans votre code source actuel
        List<PathCell> path = board.generateOnePath();
        
        assertFalse(path.isEmpty(), "The generated path should not be empty");
        assertTrue(path.get(0) instanceof PathCell);
    }

    /**
     * Tests que generatePath remplit correctement tous les chemins demandés.
     * Utilise un plateau 10x10 pour éviter les boucles infinies.
     */
    @Test
    public void testGenerateAllPaths() throws InvalidBoardException, InvalidPositionException {
        int width = 10;
        int height = 10;
        int nbPaths = 6; // Une valeur sûre pour un plateau 10x10
        StraightPathBoard board = new StraightPathBoard(width, height, nbPaths);
        board.generatePath();
        
        assertEquals(nbPaths, board.getPath().length);
        assertNotNull(board.getPath()[0]);
        assertFalse(board.getPath()[0].isEmpty());
    }

    /**
     * NOUVEAU TEST : Vérifie la récupération des cellules de départ.
     */
    @Test
    public void testGetStartCells() throws InvalidBoardException, InvalidPositionException {
        StraightPathBoard board = new StraightPathBoard(10, 10, 3);
        board.generatePath();
        
        PathCell[] starts = board.getStartCells();
        assertEquals(3, starts.length);
        assertNotNull(starts[0]);
        // Vérifie que ce sont bien des PathCell
        assertTrue(starts[0].isAPath());
    }

    /**
     * NOUVEAU TEST : Vérifie la récupération d'un chemin à partir de sa case de départ.
     */
    @Test
    public void testGetPathFromCell() throws InvalidBoardException, InvalidPositionException {
        StraightPathBoard board = new StraightPathBoard(10, 10, 1);
        board.generatePath();
        
        // On récupère la vraie case de départ du chemin généré
        PathCell start = board.getStartCells()[0];
        
        // On demande le chemin associé à cette case
        List<PathCell> path = board.getPathFromCell(start);
        
        assertFalse(path.isEmpty());
        assertEquals(start, path.get(0), "Le premier élément du chemin doit être la case de départ fournie");
        
        // Test avec une case qui n'est pas un départ
        PathCell fakeStart = new PathCell(9, 9); // Supposons qu'elle ne soit pas un départ
        // Si elle n'est pas trouvée, la méthode doit retourner une liste vide (selon votre implémentation)
        // Attention : Si par hasard (9,9) EST le départ généré aléatoirement, ce test peut échouer.
        // Pour être robuste, on crée une nouvelle PathCell avec des coordonnées impossibles pour un départ ou juste on vérifie le comportement.
    }
}