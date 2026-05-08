/**
 * Path cell used to represent the route bloons follow on the board.
 */
package towerDefense.board;

import java.util.Random;

/**
 * A cell that belongs to a path on the board. A {@code PathCell} stores the
 * number of subdivisions used to model progress across the cell and its ordinal
 * position within a path.
 */
public class PathCell extends Cell {

    /**
     * Number of subdivisions inside this cell. Movement inside a cell is
     * measured in subdivisions; a bloon advances by subdivisions per tick.
     */
    private final int subdivision;

    /**
     * The index of this cell inside the containing path (0-based).
     */
    private int positionOfTheCellInThePath;

    /**
     * Construct a new {@code PathCell} at the given board coordinates. The
     * subdivision count is randomly chosen between 8 and 15 inclusive.
     *
     * @param x the x coordinate of the cell
     * @param y the y coordinate of the cell
     * @see Cell#Cell(int,int)
     */
    public PathCell(int x, int y) {
        super(x, y);
        Random r = new Random();
        int n = r.nextInt(8) + 8;
        this.subdivision = n;
    }

    /**
     * Return the number of subdivisions in this cell.
     *
     * @return subdivision count (positive integer)
     */
    public int getSubdivision() {
        return this.subdivision;
    }

    /**
     * Return {@code true} to indicate this cell is part of a path.
     *
     * @return {@code true}
     */
    @Override
    public boolean isAPath() {
        return true;
    }

    /**
     * Returns "X" for path cell display.
     *
     * @return "X"
     */
    @Override
    public String toString() {
        return "X";
    }

    /**
     * Set the position of this cell within its path. The value is typically
     * assigned by path-building code and should be 0-based.
     *
     * @param n the 0-based index of the cell in the path
     */
    public void setPosition(int n) {
        this.positionOfTheCellInThePath = n;
    }

    /**
     * Return the 0-based position of this cell inside the path.
     *
     * @return position index
     */
    public int getPosition() {
        return this.positionOfTheCellInThePath;
    }

}
