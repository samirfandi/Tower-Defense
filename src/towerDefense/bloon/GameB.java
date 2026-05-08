/**
 * Example game scenario B using bloons.
 *
 * <p>Test or demo configuration that assembles bloons and a board.
 */
package towerDefense.bloon;

import java.util.List;
import towerDefense.board.*;

/**
 * Represents a simple game runner that manages a {@link StraightPathBoard}
 * and a set of {@link towerDefense.bloon.Bloon} instances traveling along the
 * board's paths. This class provides methods to generate the board, spawn
 * bloons, advance them over time and report results.
 */
public class GameB{
    /** The game board containing straight paths. */
    private StraightPathBoard board;

    /** Array of current bloons active in the game, one per path. */
    private Bloon[] bloons;

    /**
     * Create and initialize a new {@code Game} with a generated board.
     *
     * @param width board width in cells
     * @param height board height in cells
     * @param nbpaths number of separate paths to generate on the board
     */
    public GameB(int width, int height, int nbpaths){
        try {
            this.generateGame(width, height, nbpaths);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Display the board to standard output.
     *
     * @throws InvalidPositionException if the board contains an invalid position
     */
    public void display() throws InvalidPositionException{
        this.board.display();
    }

    /**

    private boolean isStartCellFree(PathCell startCell){
        for (Bloon b : this.bloons) {
            if (b != null && b.getCurrentCell() != null && b.getCurrentCell().equals(startCell) && !b.hasFinished()) {
                return false;
            }
        }
        return true;
    }
     * Spawn au maximum 1 ballon par tick, en round-robin sur les chemins.
     * Exemple: 2 chemins => chemin0, chemin1, chemin0, chemin1, ...
     * Un spawn n'a lieu que si la cellule de départ du chemin est libre.
     */
    /**
    private void spawnNextBloonIfPossible(){
        if (this.bloonsSpawned >= this.nbbloons) {
            return;
        }

        PathCell[] startCells = this.board.getStartCells();
        if (startCells.length == 0) {
            return;
        }

        int attempts = 0;
        while (attempts < startCells.length) {
            int pathIndex = this.nextPathToSpawn % startCells.length;
            PathCell startCell = startCells[pathIndex];

            if (this.isStartCellFree(startCell)) {
                List<PathCell> path = this.board.getPathFromCell(startCell);
                Bloon bloon = new Bloon(5, 5, path);
                this.bloons[this.bloonsSpawned] = bloon;
                this.bloonsSpawned++;
                this.nextPathToSpawn = (pathIndex + 1) % startCells.length;
                return;
            }

            this.nextPathToSpawn = (pathIndex + 1) % startCells.length;
            attempts++;
        }
    }

    */

    /**
     * Spawn one bloon on each available path. This method creates a new
     * {@link Bloon} for every path returned by the board and stores it in
     * the internal {@link #bloons} array.
     */
    public void spawn(){
        int i = 0;
        for(List<PathCell> path: board.getPath()){
            Bloon bloon = new Bloon(3, 3, path);
            this.bloons[i] = bloon;
            System.out.println("bloon "+i+" has spawned at "+bloon.getCurrentCell().getX()+" "+bloon.getCurrentCell().getY());
            i += 1;
        }
    }

    /**
     * Print a representation of all active bloons to standard output. Null
     * entries in the internal array are ignored.
     */
    public void printBloons(){
        int i = 0;
        for(Bloon bloon: bloons){
            if(bloon != null){
                bloon.display();
            }
        }
    }

    /**
     * Generate a new {@link StraightPathBoard} and initialize the game's
     * internal bloon array. After generating the board this method spawns
     * initial bloons for each path.
     *
     * @param width board width in cells
     * @param height board height in cells
     * @param nbpaths number of paths to generate
     * @throws InvalidBoardException if the board cannot be created with the given dimensions
     * @throws InvalidPositionException if a generated path contains an invalid position
     */
    public void generateGame(int width, int height, int nbpaths) throws InvalidBoardException, InvalidPositionException{
        this.board = new StraightPathBoard(width, height, nbpaths);
        this.board.generatePath();
        this.bloons = new Bloon[nbpaths];
        this.spawn();
    }

    /**
     * Advance every active bloon by one move tick. Bloons that are null or
     * have already finished their path are skipped.
     */
    public void moveBloons(){
        for(Bloon bloon: bloons){
            if (bloon != null && !bloon.hasFinished()) {
                bloon.move();
            }
        }
    }

    /**
     * Check whether all bloons have finished traversing their paths.
     *
     * @return {@code true} when every non-null bloon has finished
     */
    public boolean hasFinished(){
        for(Bloon bloon: this.bloons){
            if(!bloon.hasFinished()){
                return false;
            }
        }
        return true;
    }

    /**
     * Print the time each bloon took to finish, using the bloon's internal
     * tick counter. Null entries are ignored.
     */
    public void printBloonsTime(){
        int i = 0;
        for(Bloon bloon: bloons){
            if (bloon != null) {
                String res = "Bloon "+i+ "speed is"+ bloon.getSpeed()+ " and finished in "+bloon.getNbTicks()*100+"ms";
                System.out.println(res);
            }
            i++;
        }
    }

    /**
     * Run the game loop until all bloons have finished. The loop sleeps for
     * a short interval between ticks and advances bloons each iteration.
     *
     * @throws InterruptedException if the thread is interrupted while sleeping
     */
    public void operate() throws InterruptedException {
        while (!this.hasFinished()) { 
            Thread.sleep(100);
            this.moveBloons();
        }
        this.printBloonsTime();
    }
}
