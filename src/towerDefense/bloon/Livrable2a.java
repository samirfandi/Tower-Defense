/**
 * Deliverable-specific helpers for bloon-related exercises.
 */
package towerDefense.bloon;

import java.util.*;
import towerDefense.board.*;

/**
 * Entry point for Tower Defense variant A. Usage: java Livrable2a &lt;width&gt; &lt;height&gt; &lt;nbBloons&gt;
 */
public class Livrable2a {

    /** Private constructor to prevent instantiation. */
    private Livrable2a() {}

    /**
     * Prints usage message and exits.
     */
    public static void usage() {
      System.out.println("Usage : java Livrable2a <width> <heigth> <nbBloons>(width ,heigth et nbBloons des entiers)");
      System.exit(0);
   }

    /**
     * Main entry point. Creates board, bloons and runs the game.
     *
     * @param args width, height, nbBloons (integers)
     * @throws InvalidBoardException if board dimensions are invalid
     * @throws InvalidPositionException if a path position is invalid
     */
   public static void main(String[] args) throws InvalidBoardException, InvalidPositionException {
        if (args.length < 3){
            Livrable2a.usage();
        }
        int x = Integer.parseInt(args[0]);
        int y = Integer.parseInt(args[1]);
        int nbBloons = Integer.parseInt(args[2]);

        Board board = new RandomPathBoard(x, y);
        board.generatePath();
        board.display();
        GameA game = new GameA(board);
        Random r = new Random();
        for (int i = 0; i < nbBloons; i++) {
            int speed = r.nextInt(3)+1;
            game.addBloons(new Bloon(speed, 1, board.getPath()[0]));
        }
        game.displayBloons();
        game.move();
        
   }
}
