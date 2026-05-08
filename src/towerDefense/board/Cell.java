package towerDefense.board;
/**
 * A class to represent cell
 */
public class Cell {

    /**
     * the x coordonate of the cell
     */
    protected int x;
    /**
     * the y coordonate of the cell
     */
    protected int y;

    /**
     * Build a cell
     * @param x the x coordonate of the cell
     * @param y the y coordonate of the cell
     */
    public Cell(int x, int y){
        this.x = x;
        this.y = y;
    }

    /**
     * get the x of the cell
     * @return the x of the cell
     */
    public int getX(){
        return this.x;
    }

    /**
     * get the y of the cell
     * @return the y of the cell
     */
    public int getY(){
        return this.y;
    }

    /**
     * return True if the cell is a path cell
     * @return True if the cell is a path cell, false else
     */
    public boolean isAPath(){
        return false;
    }

    @Override
    /**
     * return true if a given cell has the same coordate as another cell 
     * @return true if the given cell has the same coordate as another cell 
     * @param o a given object
     */
    public boolean equals(Object o){
        if (!(o instanceof Cell)) {
            return false;
        } else {
            Cell otherCell = (Cell) o;
            return this.x == otherCell.x && this.y == otherCell.y;
        }
    }

    @Override
    public String toString(){
        return " ";
    }
    
}