/**
 * Bloon (enemy) classes for the Tower Defense game.
 *
 * <p>Defines moving enemies, their state and behaviour used by game simulations.
 */
package towerDefense.bloon;

import java.util.List;
import towerDefense.GameObject;
import towerDefense.board.*;

/**
 * Represents a single balloon ("bloon") that travels along a path composed
 * of {@link towerDefense.board.PathCell} instances. A {@code Bloon} has a
 * constant movement speed, mutable health, a reference to its current cell
 * and its current subdivision position inside that cell, and a tick counter
 * that tracks how many times it has moved.
 * <p>
 * Typical usage: create a {@code Bloon} with a speed, initial health and a
 * non-empty path; then repeatedly call {@link #move()} until
 * {@link #hasFinished()} or {@link #isDestroy()} becomes true.
 */
public class Bloon extends GameObject implements Movable{
    /** The movement speed of the bloon measured in subdivisions per tick. */
    private final int speed;
    private int currentSpeed;
    private final static int NBTICKSEFFECT = 5;

    /** The current health of the bloon. When health reaches 0 the bloon is destroyed. */
    private int health;
    
    /** The current {@link PathCell} that the bloon occupies on its path. */
    private PathCell currentCell;

    /** The current subdivision position inside {@link #currentCell}. */
    private int currentSubdivision;

    /** The path that the bloon follows (ordered list of {@link PathCell}). */
    private final List<PathCell> path;

    private final int initHealth;

    /** Number of ticks that have elapsed since this bloon was created. */
    private int nbTicks;

    int currentnbTicks;

    boolean haveAnEffect;

    /**
     * Create a new {@code Bloon}.
     *
     * @param speed the number of subdivisions the bloon advances per tick
     * @param health the initial health of the bloon (non-negative)
     * @param path the ordered list of {@link PathCell} that this bloon will follow;
     *             if {@code null} or empty the bloon will have no current cell
     */
    public Bloon(int speed, int health, List<PathCell> path){
        super();
        this.speed = speed;
        this.initHealth  = health;
        this.health = health;
        this.path = path;
        this.nbTicks = 0;
        this.currentSpeed = speed;
        this.haveAnEffect = false;
        if (path != null && !path.isEmpty()) {
            this.currentCell = path.get(0);
            this.currentSubdivision = 0;
        } else {
            this.currentCell = null;
            this.currentSubdivision = 0;
        }
    }


    /**
     * Return the movement speed of the bloon (subdivisions per tick).
     * @return the speed value
     */
    public int getSpeed(){
        return this.speed;
    }

    /**
     * Return the current effective speed of the bloon. This value may differ
     * from {@link #getSpeed()} when slow effects are applied.
     * @return current speed (subdivisions per tick)
     */
    public int getCurrentSpeed(){
        return this.currentSpeed;
    }
    /**
     * Return the current health of the bloon.
     * @return the health value
     */
    public int getHealth(){
        return this.health;
    }

    /**
     * Return the path followed by this bloon.
     * @return the path list (may be {@code null})
     */
    public List<PathCell> getPath(){
        return this.path;
    }

    /**
     * Return the current {@link PathCell} that the bloon occupies.
     * @return the current cell, or {@code null} if the path was empty
     */
    @Override
    public PathCell getCurrentCell(){
        return this.currentCell;
    }

    /**
     * Return the current subdivision position within the current cell.
     * @return the current subdivision index
     */
    public int getCurrentSubdivision(){
        return this.currentSubdivision;
    }
    /**
     * Initializes the bloon at the first cell for movement start.
     */
    public void startMove(){
        this.currentCell = path.get(0);
        this.currentSubdivision = 1;
    }
    
    /**
     * Return the number of ticks that have elapsed for this bloon.
     * @return tick counter
     */
    public int getNbTicks(){
        return this.nbTicks;
    }

    /** Increment internal tick counter by one. */
    private void incrementTicks(){
        this.nbTicks += 1;
    }

    /**
     * Return the bloon's initial health (i.e. its health at creation time,
     * before any damage).
     *
     * @return initial health value
     */
    public int getInitHealth(){
        return this.initHealth;
    }

    /**
     * Return {@code true} when the bloon is currently on the last cell of its path.
     * @return {@code true} if the current cell equals the path's last cell
     */
    public boolean isOnTheLastCell(){
        int lastCellPosition = path.size()-1;
        return this.currentCell.equals(path.get(lastCellPosition));
    }

    /**
     * Return {@code true} when the bloon has exited the board. That happens when
     * it is on the last path cell and its subdivision position has advanced past
     * the number of subdivisions in that cell.
     * @return {@code true} if the bloon has finished the path
     */
    public boolean hasFinished(){
        return this.isOnTheLastCell() && this.currentSubdivision > this.currentCell.getSubdivision();
    }

    /**
     * Return {@code true} if the bloon has been destroyed (health is zero).
     * @return {@code true} when health equals 0
     */
    public boolean isDestroy(){
        return this.health == 0;
    }

    /**
     * Returns true if the bloon can still move (not finished and not destroyed).
     *
     * @return true when the bloon can move
     */
    public boolean canMove(){
        return !(this.hasFinished() || this.isDestroy());
    } 

    /**
     * Returns true if the bloon is still present in the game (not destroyed
     * and not finished the path).
     * @return {@code true} when the bloon remains in game
     */
    public boolean isStillInGame(){
        return (!(this.hasFinished() || this.isDestroy()));
    }

    /**
     * Advance the bloon along its path by its {@link #speed}. If the bloon
     * crosses the end of the current cell and is not on the last cell, it will
     * continue into the next cell carrying the leftover subdivision progress.
     * This method also increments the internal tick counter.
     */
    @Override
    public void move(){
        if (NBTICKSEFFECT == currentnbTicks) {
            this.resetCurrentSpeed();
        }
        int nextSub = this.currentSubdivision + this.currentSpeed;
        int cellNbSub = this.currentCell.getSubdivision();
        if (!this.isOnTheLastCell() && nextSub > cellNbSub) {
            nextSub = nextSub - cellNbSub;
            int currentCellPosition = this.currentCell.getPosition();
            this.currentCell = path.get(currentCellPosition+1);
        }
        this.currentSubdivision = nextSub;
        this.incrementTicks();
        if(this.haveAnEffect)
            this.currentnbTicks+=1;
        // if (this.hasFinished()) {
        //     System.out.println("A bloon has finished his path");
        // }
    }

    /**
     * Print a simple textual representation of the bloon's location to standard out.
     * Primarily intended for debugging.
     */
    public void display(){
        String bloon = "Bloon X at (" + currentCell.getX() + ", " + currentCell.getY() + ")";
        System.out.println(bloon);
    }

    /**
     * Return the number of path cells remaining including the current one.
     * @return number of path cells left to traverse
     */
    public int nbPathToFinish(){
        int index = this.path.indexOf(this.currentCell);
        int res = this.path.size() - index;
        return res;
    }

    /**
     * Set the bloon's health to a new value. If set to 0 the bloon will be
     * considered destroyed.
     * @param newHealth new health value (non-negative)
     */
    public void changeHealth(int newHealth){
        this.health = newHealth;
    }

    /**
     * Return the number of remaining cells after the current one.
     * @return number of remaining cells (0 if current cell not on path)
     */
    public int nbRestCell() {
        int index = this.path.indexOf(this.getCurrentCell());
        if (index == -1) 
            return 0;
        int res = this.path.size() - index - 1;
        return res;
    }

    /**
     * Decrease the current speed by the given value. The current speed will
     * never drop below 1.
     * @param decreaseValue amount to subtract from current speed
     */
    public void decreaseSpeed(int decreaseValue){
        this.haveAnEffect = true;
        this.currentSpeed = this.currentSpeed - decreaseValue;
        if (this.currentSpeed < 0) {
            this.currentSpeed = 0;
        }
    }

    /**
     * Reset any speed reductions and restore the bloon's base speed.
     */
    public void resetCurrentSpeed(){
        System.out.println("Bloon at ("+this.currentCell.getX()+", "+this.currentCell.getX()+") resets its speed(prev speed: "
        +this.currentSpeed+", new speed: "+this.speed+")"
    );
        this.currentSpeed = this.speed;
        this.currentnbTicks = 0;
        this.haveAnEffect = false;
    }

    /**
     * Apply a freezing effect to the bloon (it will be prevented from moving).
     */
    public void froze(){
        this.haveAnEffect = true;
        this.currentSpeed = 0;
    }

    @Override
    public String toString(){
        String bloon = "Bloon at (" + currentCell.getX() + ", " + currentCell.getY() + ")";
        return bloon;
    }

    

    /**
     * Return a simple identifier string for debugging/logging.
     *
     * @param i zero-based index of the bloon in a given list
     * @return a label like {@code "Bloon i"}
     */
    public String toString(int i){
        String bloon = "Bloon " + i;
        return bloon;
    }
}