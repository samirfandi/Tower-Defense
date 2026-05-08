package towerDefense;

import towerDefense.board.InvalidPositionException;

/**
 * Random version of Tower Defense B.
 * This version generates a random number of bloons and uses a multi-path board.
 */
public class TowerDefenseBRandom extends Livrable {

    /**
     * Creates a new Tower Defense B random game.
     *
     * @param type board type (1 = multi-path board)
     */
    public TowerDefenseBRandom(int type) {
        super(1); 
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
        // Updated error message to include <nbPath>
        System.out.println("Usage : java towerDefense.TowerDefenseBRandom <width> <height> <nbPath>");
        System.exit(0);
    }

    /**
     * Main method to run the random Tower Defense B game.
     *
     * @param args command line arguments (width, height, number of paths)
     * @throws Exception if an error occurs during execution
     */
    public static void main(String[] args) throws Exception {

        Livrable ranBoardB = new TowerDefenseBRandom(1);

        // Check that 3 arguments are provided
        if (args.length != 3) {
            ranBoardB.usage();
        }

        // Retrieve arguments
        int w = Integer.parseInt(args[0]);
        int h = Integer.parseInt(args[1]);
        int nbPath = Integer.parseInt(args[2]);

        // Generate a random number of bloons
        int minBloons = 10;
        int maxBloons = 40;
        int nbBloonsRandom = (int) (Math.random() * (maxBloons - minBloons + 1)) + minBloons;

        System.out.println("Generating a wave of " + nbBloonsRandom + " bloons on " + nbPath + " paths!");

        // Create game
        ranBoardB.createGame(nbBloonsRandom, w, h, nbPath);

        ranBoardB.game.displayFirstLastPathCell();
        System.out.println();

        int i = 1;

        while (ranBoardB.game.getPlayer().getLifes() > 0) {

            System.out.println("=== Starting Round " + i + " ===");
            ranBoardB.game.getBoard().display();

            System.out.println();

            ranBoardB.randomStep1();

            ranBoardB.game.resetBloons();

            System.out.println("Round cleared!");
            System.out.println("Money after round: " + ranBoardB.game.getPlayer().getCredits());
            System.out.println("Lives after round: " + ranBoardB.game.getPlayer().getLifes());

            System.out.println();

            ranBoardB.game.initializedTimer();
            i++;
        }

        System.out.println("GAME OVER! You survived " + (i - 1) + " rounds.");
    }
}