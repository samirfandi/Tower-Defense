/**
 * Utility / entry classes for Tower Defense deliverables.
 *
 * <p>
 * Small runner or deliverable-specific classes used for grading or demos.
 */
package towerDefense;

import java.util.*;
import towerDefense.bloon.*;
import towerDefense.board.*;
import towerDefense.tower.Tower;
import towerDefense.tower.effectTower.*;
import towerDefense.tower.projectileTower.*;

/**
 * Runner for the third deliverable (variant A). Creates a board, spawns bloons
 * and places a set of towers, then starts the game simulation.
 */
public class Livrable3a {

    /**
     * Default constructor.
     */
    public Livrable3a() {
        super();
    }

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
        if (args.length < 3) {
            Livrable2a.usage();
        }
        int x = Integer.parseInt(args[0]);
        int y = Integer.parseInt(args[1]);
        int nbBloons = Integer.parseInt(args[2]);

        Board board = new RandomPathBoard(x, y);
        board.generatePath();
        board.display();
        Game game = new Game(board);
        Random r = new Random();
        for (int i = 0; i < nbBloons; i++) {
            int speed = r.nextInt(3) + 1;
            game.addBloons(new Bloon(speed, 2, board.getPath()[0]));
        }

        for (int k = 0; k < 2; k++) {
            int i = r.nextInt(x);
            int j = r.nextInt(y);
            while (board.isAPathPosition(i, j)) {
                i = r.nextInt(x);
                j = r.nextInt(y);
            }
            Tower dartTower = new DartTower(board.getCell(i, j));
            game.addTowers(dartTower);
        }

        for (int k = 0; k < 2; k++) {
            int i = r.nextInt(x);
            int j = r.nextInt(y);
            while (board.isAPathPosition(i, j)) {
                i = r.nextInt(x);
                j = r.nextInt(y);
            }
            Tower gTower = new GorillaTower(board.getCell(i, j));
            game.addTowers(gTower);
        }

        for (int k = 0; k < 2; k++) {
            int i = r.nextInt(x);
            int j = r.nextInt(y);
            while (board.isAPathPosition(i, j)) {
                i = r.nextInt(x);
                j = r.nextInt(y);
            }
            Tower mTower = new MonkeyTower(board.getCell(i, j));
            game.addTowers(mTower);
        }

        for (int k = 0; k < 2; k++) {
            int i = r.nextInt(x);
            int j = r.nextInt(y);
            while (board.isAPathPosition(i, j)) {
                i = r.nextInt(x);
                j = r.nextInt(y);
            }
            Tower nTower = new NeedleTower(board.getCell(i, j));
            game.addTowers(nTower);
        }

        for (int k = 0; k < 2; k++) {
            int i = r.nextInt(x);
            int j = r.nextInt(y);
            while (board.isAPathPosition(i, j)) {
                i = r.nextInt(x);
                j = r.nextInt(y);
            }
            Tower sTower = new SlowTower(board.getCell(i, j));
            game.addTowers(sTower);
        }

        for (int k = 0; k < 2; k++) {
            int i = r.nextInt(x);
            int j = r.nextInt(y);
            while (board.isAPathPosition(i, j)) {
                i = r.nextInt(x);
                j = r.nextInt(y);
            }
            Tower iTower = new IceTower(board.getCell(i, j));
            game.addTowers(iTower);
        }

        game.displayBloons();
        game.playARound();

    }
}
