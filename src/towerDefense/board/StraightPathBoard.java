/**
 * Straight path board implementation (simple linear path).
 */
package towerDefense.board;

import java.util.*;

/**
 * A class that represents a board with straight paths Paths are generated
 * straight from one edge to the opposite edge
 */
public class StraightPathBoard extends Board {

    /**
     * build a Board
     *
     * @param width the width of the board
     * @param height the height of the board
     * @param nbPath the number of paths on the board
     * @throws InvalidBoardException if the width or height is less than 4, or
     * if the number of paths is less than (width + height - 4)
     */
    public StraightPathBoard(int width, int height, int nbPath) throws InvalidBoardException {
        super(width, height, nbPath);
        if (width < 4) {
            throw new InvalidBoardException("The minimum allowed width is 4.");
        }
        if (height < 4) {
            throw new InvalidBoardException("The minimum allowed height is 4.");
        }

        if (nbPath > (width + height - 4)) {
            throw new InvalidBoardException("The maximum number of paths allowed is " + (width + height - 4));
        }
    }

    /**
     * Generate a single straight path on the board
     *
     * @return a List of PathCell representing one straight path
     * @throws InvalidPositionException if a path cell is outside the board
     */
    public List<PathCell> generateOnePath() throws InvalidPositionException {

        List l = new LinkedList<PathCell>();
        PathCell startCell = this.setStarCell();
        int x = startCell.getX();
        int y = startCell.getY();

        while (this.getCell(x, y) instanceof PathCell) {
            startCell = this.setStarCell();
            x = startCell.getX();
            y = startCell.getY();
        }

        startCell.setPosition(0);
        l.add(startCell);
        this.setCell(startCell);

        // Right to Left
        if (x == this.getWidth() - 1) {
            for (int i = 1; i < x + 1; i++) {
                PathCell cell = new PathCell(x - i, y);
                cell.setPosition(i);
                l.add(cell);
                this.setCell(cell);
            }

        }

        // Bottom to Top
        if (y == this.getheight() - 1) {
            for (int i = 1; i < y + 1; i++) {
                PathCell cell = new PathCell(x, y - i);
                cell.setPosition(i);
                l.add(cell);
                this.setCell(cell);
            }

        }

        // Left to Right
        if (x == 0) {
            for (int i = 1; i < this.getWidth(); i++) {
                PathCell cell = new PathCell(x + i, y);
                cell.setPosition(i);
                l.add(cell);
                this.setCell(cell);
            }

        }

        // Top to bottom
        if (y == 0) {
            for (int i = 1; i < this.getheight(); i++) {
                PathCell cell = new PathCell(x, y + i);
                cell.setPosition(i);
                l.add(cell);
                this.setCell(cell);
            }
        }

        return l;
    }

    @Override
    /**
     * Generate all paths on the board
     *
     * @throws InvalidPositionException if any path cell is outside the board
     */
    public void generatePath() throws InvalidPositionException {

        for (int i = 0; i < this.getNbPath(); i++) {
            List<PathCell> l = this.generateOnePath();
            this.getPath()[i] = l;
        }
    }

    ;

    /**
     * Return the array of start cells (first cell) for every generated path
     * on the board. The returned array has length {@link #getNbPath()} and
     * each element is the first {@link PathCell} of the corresponding path.
     *
     * @return array of start cells (0-based indices correspond to path indices)
     */
    public PathCell[] getStartCells() {
        PathCell[] starCells = new PathCell[this.getNbPath()];
        for (int i = 0; i < this.getNbPath(); i++) {
            starCells[i] = this.path[i].get(0);
        }
        return starCells;
    }

    /**
     * Return the path whose starting cell equals the provided cell. If no path
     * starts with the provided cell an empty list is returned.
     *
     * @param c the start cell to match
     * @return the matching path as a list of {@link PathCell}, or an empty list
     * if none match
     */
    public List<PathCell> getPathFromCell(PathCell c) {
        List<PathCell> res = new ArrayList<>();
        for (List<PathCell> thePath : this.path) {
            if (thePath.get(0).equals(c)) {
                return thePath;
            }
        }
        return res;

    }

}
