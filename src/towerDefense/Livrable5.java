package towerDefense;

import java.util.*;
import towerDefense.action.*;
import towerDefense.board.*;
import towerDefense.tower.Tower;
import towerDefense.tower.effectTower.*;
import towerDefense.tower.projectileTower.*;
import towerDefense.util.*;

/**
 * Main class for Livrable5.
 * This class runs a full Tower Defense simulation with tower placement,
 * upgrades, downgrades, and automatic game rounds.
 */
public class Livrable5 extends Livrable {

    /**
     * Creates a new Livrable5 game instance.
     *
     * @param boardChoice type of board to use (random or fixed)
     */
    public Livrable5(int boardChoice) {
        super(boardChoice);
    }

    /**
     * Displays correct usage of the program and exits.
     */
    @Override
    public void usage() {
        System.out.println("Usage : java towerDefense.Livrable5 <width> <height> <nbBloons>");
        System.exit(0);
    }

    /**
     * Adds towers randomly on the board using actions.
     *
     * <p>This method iterates over all tower types and attempts to place two
     * towers of each type at random valid positions. If a position is invalid,
     * it retries until successful.
     */
    @Override
    public void addTowers() {
        Board board = this.game.getBoard();
        int w = board.getWidth();
        int h = board.getheight();
        Random r = new Random();

        for (int type = 0; type < 6; type++) {
            for (int k = 0; k < 2; k++) {
                boolean placed = false;

                while (!placed) {
                    try {
                        int i = r.nextInt(w);
                        int j = r.nextInt(h);
                        Cell randomCell = board.getCell(i, j);

                        Tower t = null;
                        switch (type) {
                            case 0 -> t = new DartTower(randomCell);
                            case 1 -> t = new GorillaTower(randomCell);
                            case 2 -> t = new MonkeyTower(randomCell);
                            case 3 -> t = new NeedleTower(randomCell);
                            case 4 -> t = new SlowTower(randomCell);
                            case 5 -> t = new IceTower(randomCell);
                        }

                        Action placeAction = new PlaceTowerAction(this.game, t);
                        placeAction.execute();
                        placed = true;

                    } catch (InvalidPositionException e) {
                        // retry with another position
                    } catch (Exception e) {
                        e.printStackTrace();
                        break;
                    }
                }
            }
        }
    }

    /**
     * Program entry point.
     *
     * <p>Initializes the game, spawns bloons, and runs 10 rounds.
     * During the first half of the game, towers are upgraded randomly.
     * During the second half, towers are downgraded randomly.
     *
     * @param args command line arguments (width, height, number of bloons)
     * @throws Exception if game initialization or execution fails
     */
    public static void main(String[] args) throws Exception {

        Livrable5 livrable5 = new Livrable5(0);

        if (args.length < 3) {
            livrable5.usage();
        }

        int w = Integer.parseInt(args[0]);
        int h = Integer.parseInt(args[1]);
        int nbBloons = Integer.parseInt(args[2]);

        livrable5.createGame(nbBloons, w, h, 3);

        ListChooser<Tower> randomChooser = new RandomListChooser<>();

        for (int round = 1; round <= 10; round++) {

            System.out.println("\n=========== MANCHE " + round + " ===============");

            List<Tower> placedTowers = livrable5.game.getTowers();

            if (!placedTowers.isEmpty()) {

                if (round >= 1 && round <= 5) {

                    Tower towerToUpgrade = randomChooser.choose(
                            "Selecting a tower for upgrade...",
                            placedTowers);

                    if (towerToUpgrade != null) {
                        Action upgrade = new UpgradeTowerAction(towerToUpgrade);
                        try {
                            upgrade.execute();
                        } catch (Exception e) {
                        }
                    }

                } else {

                    Tower towerToDowngrade = randomChooser.choose(
                            "Selecting a tower for downgrade...",
                            placedTowers);

                    if (towerToDowngrade != null) {
                        Action downgrade = new DowngradeTowerAction(towerToDowngrade);
                        try {
                            downgrade.execute();
                        } catch (Exception e) {
                        }
                    }
                }
            }

            livrable5.game.newRound();
            livrable5.game.addAllBloons(nbBloons);
            livrable5.game.playARound();
        }
    }
}