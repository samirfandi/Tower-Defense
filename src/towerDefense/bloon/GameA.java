/**
 * Example game scenario A using bloons.
 *
 * <p>Test or demo configuration that assembles bloons and a board.
 */
package towerDefense.bloon;

import java.util.*;
import towerDefense.board.*;

/**
 * Tower Defense game variant A that manages a board and a list of bloons.
 */
public class GameA {

    /** The game board. */
    private final Board board;

    /** List of bloons in the game. */
    private final List<Bloon> bloons;

    /**
     * Creates a new game with the given board.
     *
     * @param board the game board
     */
    public GameA(Board board){
        this.board = board;
        this.bloons = new ArrayList<>();
    }

    /**
     * Returns the game board.
     *
     * @return the board
     */
    public Board getBoard(){
        return this.board;
    }

    /**
     * Adds a bloon to the game.
     *
     * @param bloon the bloon to add
     */
    public void addBloons(Bloon bloon){
        this.bloons.add(bloon);
    }

    /**
     * Returns the list of bloons.
     *
     * @return the list of bloons
     */
    public List<Bloon> getBloons(){
        return this.bloons;
    }

    /**
     * Prints speed and health of each bloon to standard output.
     */
    public void displayBloons(){
        int i = 0;
        for (Bloon bloon : this.getBloons()) {
            System.out.println("bloon "+ i+ " speed : "+bloon.getSpeed() + " health : " +bloon.getHealth());
            i++;
        }
    }

    /**
     * Returns true if no bloon can move anymore.
     *
     * @return true when all bloons have finished or been destroyed
     */
    public boolean NoBloonsInThePath(){
        for (Bloon bloon : this.bloons){
            if(bloon.canMove()){
                return false;
            }
        }
        return true;
    }

    /**
     * Starts the game loop: advances bloons every 100 ms until all have finished.
     */
    public void move(){
        Timer timer = new Timer();
        TimerTask task = new TimerTask() {
            int i = 0;
            @Override
            public void run(){
                if(i<GameA.this.bloons.size()){
                    GameA.this.bloons.get(i).startMove();
                    i++;
                }
                if(! GameA.this.NoBloonsInThePath()) {
                    for(Bloon bloon : GameA.this.bloons){
                        if (bloon.canMove()) {
                            bloon.move();
                        }
                    }
                }
                else{
                    timer.cancel();
                    int i = 0;
                    for (Bloon bloon : GameA.this.getBloons()) {
                        System.out.println("bloon "+ i+ " : "+bloon.getNbTicks()*100 + "ms");
                        i++;
                    }
                }
            }
        };
        timer.scheduleAtFixedRate(task, 0, 100);

    }
}
