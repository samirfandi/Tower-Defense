/**
 * Board and path classes for the Tower Defense game.
 *
 * <p>Contains map representation, path cells and board validation logic.
 */
package towerDefense.board;

import java.util.*;
import towerDefense.tower.Tower;

/**
 * Plateau rectangulaire de cellules et de chemins ({@link PathCell}) pour le Tower Defense.
 *
 * <p>Les sous-classes {@link RandomPathBoard} et {@link StraightPathBoard} implémentent la génération
 * des chemins. Les dimensions minimales sont 4×4 ; une tour ne peut pas être placée sur une
 * case de chemin.
 *
 * @see towerDefense.tower.Tower
 */
public abstract class Board {
    /**
     * the width of the board
     */
    protected int width;
    /**
     * the height of the board
     */
    protected int height;
    /**
     * the cells of the board
     */
    protected Cell[][] cells;
    /**
     * the path on the board
     */
    protected LinkedList<PathCell>[] path;

    /**
     * build a Board
     *
     * @param width  the width of the board
     * @param height the height of the board
     * @throws InvalidBoardException if the width or height is less than 4
     */
    public Board(int width, int height) throws InvalidBoardException {
        if (width < 4) {
            throw new InvalidBoardException("The minimum allowed width is 4.");
        }
        if (height < 4) {
            throw new InvalidBoardException("The minimum allowed height is 4.");
        }
        this.width = width;
        this.height = height;
        this.cells = new Cell[height][width];
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                this.cells[i][j] = new Cell(j, i);
            }
        }
        this.path = new LinkedList[1];
        this.path[0] = new LinkedList<>();
    }

    /**
     * build a Board
     *
     * @param width  the width of the board
     * @param height the height of the board
     * @param nbPath the number of paths on the board
     */
    public Board(int width, int height, int nbPath) {
        this.width = width;
        this.height = height;
        this.cells = new Cell[height][width];
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                this.cells[i][j] = new Cell(j, i);
            }
        }
        this.path = new LinkedList[nbPath];
        for (int i = 0; i < nbPath; i++) {
            this.path[i] = new LinkedList<>();
        }
    }

    /**
     * get the width of the path
     *
     * @return the width of the path
     */
    public int getWidth() {
        return this.width;
    }

    /**
     * get the height of the path
     *
     * @return the height of the path
     */
    public int getheight() {
        return this.height;
    }

    /**
     * get the number of paths
     *
     * @return the number of paths
     */
    public int getNbPath() {
        return this.path.length;
    }

    /**
     * Display the board as a formatted grid
     *
     * @throws InvalidPositionException if an invalid position is accessed
     */
    public void display() throws InvalidPositionException {
        String res = "   ";
        for (int j = 0; j < width; j++) {
            res = res + j + " ";
        }
        for (int i = 0; i < height; i++) {
            res += "\n  +" + "-+".repeat(this.width) + "\n" + i + " |";
            for (int j = 0; j < width; j++) {
                res += this.getCell(j, i) + "|";
            }
        }
        res = res + "\n  +" + "-+".repeat(this.width);
        System.out.println(res);
    }

    /**
     * Display the coordinates of all path cells
     */
    public void displayPathCoordonate() {
        String res = "";
        for (LinkedList<PathCell> path : this.path) {
            for (PathCell cell : path) {
                res = res + "(" + cell.getX() + " ," + cell.getY() + ")";
            }
            res = res + "\n";
        }

        System.out.println(res);
    }

    /**
     * get the path on the board
     *
     * @return the path on the board
     */
    public List<PathCell>[] getPath() {
        return this.path;
    }


    /**
     * return the size of the path
     * @return the size of the path
     */
    public int getPathSize(){
        return this.path[0].size();
    }

    /**
     * Get the cell at the specified coordinates
     *
     * @param x the cooardonate x to get
     * @param y the cooardonate y to get
     * @return the cell at (x,y)
     * @throws InvalidPositionException when x or y is out of the range of the board
     */
    public Cell getCell(int x, int y) throws InvalidPositionException {
        if (x < 0 || x >= this.width || y < 0 || y >= this.height) {
            throw new InvalidPositionException();
        }
        return this.cells[y][x];
    }

    /**
     * set a given cell in the board
     *
     * @param c the cell to set in the board
     * @throws InvalidPositionException when x or y of the cell is out of the range of the board
     */
    public void setCell(Cell c) throws InvalidPositionException {
        int x = c.getX();
        int y = c.getY();
        if (x < 0 || x >= this.width || y < 0 || y >= this.height) {
            throw new InvalidPositionException();
        }
        this.cells[y][x] = c;
    }

    /**
     * Check if a cell is on the edge of the board
     *
     * @param c the given cell
     * @return true if the cell is an edge cell
     */
    public boolean isEdgeCell(Cell c) {
        int x = c.getX();
        int y = c.getY();
        if (x < 0 || x >= this.width || y < 0 || y >= this.height) {
            return false;
        }
        return x == 0 || x == this.width - 1 || y == 0 || y == this.height - 1;
    }

    /**
     * Set a random starting cell on an edge of the board
     *
     * @return a PathCell at a random position on the board edge
     */
    public PathCell setStarCell() {
        Random r = new Random();
        int n = r.nextInt(4);
        int x;
        int y;
        switch (n) {
            case 0 -> {
                y = 0;
                x = r.nextInt(this.width - 2) + 1;
            }
            case 1 -> {
                x = this.width - 1;
                y = r.nextInt(this.height - 2) + 1;
            }
            case 2 -> {
                y = this.height - 1;
                x = r.nextInt(this.width - 2) + 1;
            }
            default -> {
                x = 0;
                y = r.nextInt(this.height - 2) + 1;
            }
        }
        return new PathCell(x, y);
    }

    /**
     * Generate the full path(s) on the board.
     * This method should fill the path arrays with PathCell objects
     * that represent the path(s) for the board.
     *
     * @throws InvalidPositionException if any generated path cell is outside the board
     */
    public abstract void generatePath() throws InvalidPositionException;


    /**
     * Return the list of path cells that lie within the effective range
     * of the provided tower.
     * @param tower the tower whose target area is queried
     * @return list of {@link PathCell} within the tower's range
     */
    public List<PathCell> getPathCible(Tower tower) {

        List<PathCell> res = new ArrayList<>();
        int x = tower.getCurrentCell().getX();
        int y = tower.getCurrentCell().getY();
        int r = Math.round((tower.getRaduis())/100);

        for (List<PathCell> list : path) {
            for (PathCell p : list) {
                int xCell = p.getX();
                int yCell = p.getY();
                if (Math.abs(x - xCell) <= r && Math.abs(y - yCell) <= r) {
                    res.add(p);
                }
            }
        }
        return res;

    }

    /**
     * Return {@code true} when the coordinates correspond to a path cell
     * on the board.
     * @param x X coordinate to check
     * @param y Y coordinate to check
     * @return {@code true} if (x,y) is part of any path
     */
    public boolean isAPathPosition(int x, int y){
        for (List<PathCell> thePath: this.getPath()){
            for(PathCell cell: thePath){
                if ((cell.getX() == x) && (cell.getY() == y)){
                    return true;
                }
            }
        }
        return false;
    }

    


}

