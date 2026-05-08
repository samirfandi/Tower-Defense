package towerDefense;

import towerDefense.board.InvalidPositionException;

/**
 * Random version of Tower Defense A.
 * This class runs the game automatically with random player actions.
 */
public class TowerDefenseARandom extends Livrable {

    /**
     * Creates a new random Tower Defense game.
     *
     * @param type board type (0 = random board)
     */
    public TowerDefenseARandom(int type) {
        // init a Random Path Board
        super(0);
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
     * Main method to run the random game.
     *
     * @param args command line arguments (width and height)
     * @throws Exception if an error occurs during execution
     */
    public static void main(String[] args) throws Exception {

        // create random board game
        Livrable interRanBoard = new TowerDefenseARandom(0);

        if (args.length != 2) {
            interRanBoard.usage();
        }

        // get width and height
        int w = Integer.parseInt(args[0]);
        int h = Integer.parseInt(args[1]);

        // create game
        interRanBoard.createGameR(15, w, h);

        interRanBoard.game.displayFirstLastPathCell();

        System.out.println();
        System.out.println();

        int i = 1;

        while (interRanBoard.game.getPlayer().getLifes() > 0) {

            System.out.println("=== Starting Round " + i + " ===");
            interRanBoard.game.getBoard().display();

            System.out.println();
            System.out.println();

            interRanBoard.randomStep1();
            interRanBoard.game.resetBloons();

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