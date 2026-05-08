package towerDefense;

import java.util.List;
import towerDefense.bloon.Bloon;
import towerDefense.board.InvalidPositionException;

/**
 * Interactive version of Tower Defense B.
 * This version uses a board with multiple paths.
 */
public class TowerDefenseBInteractive extends Livrable {

    /**
     * Creates a new Tower Defense B game.
     *
     * @param type board type (1 = multi-path board)
     */
    public TowerDefenseBInteractive(int type) {
        // init a Random Path Board
        super(type);
    }

    /**
     * Adds towers to the game (not implemented yet).
     *
     * @throws InvalidPositionException if a tower position is invalid
     */
    @Override
    public void addTowers() throws InvalidPositionException {
    }

    /**
     * Displays correct usage of the program.
     */
    public void usage() {
        System.out.println("Usage : java towerDefense.Livrable5 <width> <height> ");
        System.exit(0);
    }

    /**
     * Main method to run the Tower Defense B interactive game.
     *
     * @param args command line arguments (width, height, number of paths)
     * @throws Exception if an error occurs during execution
     */
    public static void main(String[] args) throws Exception {

        // create interactive board
        Livrable interRanBoard = new TowerDefenseBInteractive(1);

        if (args.length != 3) {
            interRanBoard.usage();
        }

        // get width, height, and number of paths
        int w = Integer.parseInt(args[0]);
        int h = Integer.parseInt(args[1]);
        int nbPath = Integer.parseInt(args[2]);

        // create game
        interRanBoard.createGame(15, w, h, nbPath);

        interRanBoard.game.displayFirstLastPathCell();

        System.out.println();
        System.out.println();

        int i = 1;

        List<Bloon> bloons = interRanBoard.game.getInitBloons();

        while (!bloons.isEmpty()) {

            System.out.println("=== Starting Round " + i + " ===");
            interRanBoard.game.getBoard().display();

            System.out.println();
            System.out.println();

            interRanBoard.step1();
            interRanBoard.game.newRound();

            System.out.println("Round cleared!");
            System.out.println("Money after round: " + interRanBoard.game.getPlayer().getCredits());
            System.out.println("Lives after round: " + interRanBoard.game.getPlayer().getLifes());

            System.out.println();
            System.out.println();

            interRanBoard.game.initializedTimer();
            i += 1;
        }
    }
}