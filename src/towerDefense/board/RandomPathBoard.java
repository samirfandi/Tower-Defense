/**
 * Random path board implementation used for testing and variation.
 */
package towerDefense.board;

import java.util.*;

/**
 * A board where a single random path is generated from the left edge to another
 * edge. The path moves randomly but never goes back to the previous cell.
 */
public class RandomPathBoard extends Board {

    /**
     * build a RandomPathBoard
     *
     * @param width the width of the board
     * @param height the height of the board
     * @throws InvalidBoardException if the width or height is less than 4
     */
    public RandomPathBoard(int width, int height) throws InvalidBoardException {
        super(width, height);
        if (width < 4) {
            throw new InvalidBoardException("The minimum allowed width is 4.");
        }
        if (height < 4) {
            throw new InvalidBoardException("The minimum allowed height is 4.");
        }

    }

    /**
     * Random generator for path generation.
     */
    private final Random random = new Random();

    /**
     * Choose a random starting cell for the path along the left edge.
     *
     * @return a new PathCell representing the start of the path
     */
    @Override
    public PathCell setStarCell() {
        int y = random.nextInt(this.height - 2) + 1;
        return new PathCell(0, y);
    }

    /**
     * Get the neighbour cells (up, right, down) of a given cell.
     *
     * @param c the current cell
     * @return an array of neighbour cells
     * @throws InvalidPositionException if any neighbour is outside the board
     */
    private Cell[] neighbour(Cell c) throws InvalidPositionException {
        Cell[] nexts = new Cell[3];
        int x = c.getX();
        int y = c.getY();
        nexts[0] = this.getCell(x, y - 1);
        nexts[1] = this.getCell(x + 1, y);
        nexts[2] = this.getCell(x, y + 1);
        return nexts;
    }

    /**
     * Choose the next cell in the path randomly, avoiding the previous cell.
     *
     * @param c the current cell
     * @param previous the previous cell in the path
     * @return the next cell to follow in the path
     * @throws InvalidPositionException if a neighbour is outside the board
     */
    public Cell nextCellpath(Cell c, Cell previous) throws InvalidPositionException {
        Cell[] nexts = neighbour(c);
        Cell next = nexts[random.nextInt(nexts.length)];
        while (next.equals(previous)) {
            next = nexts[random.nextInt(nexts.length)];
        }
        return next;
    }

    /**
     * Add a PathCell to the board and to the path list.
     *
     * @param c the PathCell to add
     * @throws InvalidPositionException if the cell is outside the board
     */
    private void addPathCell(PathCell c, int position) throws InvalidPositionException {
        c.setPosition(position);
        this.getPath()[0].add(c);
        this.setCell(c);
    }

    /**
     * Get the second-to-last cell in the path.
     *
     * @return the penultimate PathCell
     */
    private PathCell getPenultimatePathCell() {
        return this.getPath()[0].get(this.getPath()[0].size() - 2);
    }

    @Override
    /**
     * Generate the full random path on the board from the left edge to another
     * edge.
     *
     * @throws InvalidPositionException if a cell in the path is outside the
     * board
     */
    public void generatePath() throws InvalidPositionException {
        PathCell first = this.setStarCell();
        this.addPathCell(first, 0);
        Cell next = this.getCell(first.getX() + 1, first.getY());
        PathCell nextPath = new PathCell(next.getX(), next.getY());
        this.addPathCell(nextPath, 1);
        int nextPosition = 2;
        while (!this.isEdgeCell(next)) {
            next = this.nextCellpath(next, getPenultimatePathCell());
            nextPath = new PathCell(next.getX(), next.getY());
            this.addPathCell(nextPath, nextPosition);
            nextPosition += 1;
        }
    }
}
