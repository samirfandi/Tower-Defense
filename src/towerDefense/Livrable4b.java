package towerDefense;
import java.util.*;
import towerDefense.board.*;
import towerDefense.tower.Tower;
import towerDefense.tower.effectTower.*;
import towerDefense.tower.projectileTower.*;

/**A class Livrable 4b */
public class Livrable4b extends Livrable{
    /** Constructor of the class Livrable4b */
    public Livrable4b(){
        super(1);
    }

    /**
 * Displays correct usage of the program and exits.
 * This method is called when the command line arguments are invalid.
 */
@Override
public void usage() {
    System.out.println("Usage : java Livrable3a <width> <heigth> <nbBloons> <nbPaths>(width ,heigth et nbBloons, nbPaths des entiers)");
    System.exit(0);
}

/**
 * Adds towers randomly on the board.
 *
 * <p>This method creates multiple towers of different types and places them
 * at random positions on the board. Unlike other versions, it does not check
 * whether the position is valid or on a path.
 *
 * @throws InvalidPositionException if a generated position is invalid on the board
 */
@Override
public void addTowers() throws InvalidPositionException {
    Board board = this.game.getBoard();
    int w = board.getWidth();
    int h = board.getheight();
    Random r = new Random();

    for (int k = 0; k < 2; k++) {
        int i = r.nextInt(w);
        int j = r.nextInt(h);
        Tower dartTower = new DartTower(board.getCell(i, j));
        this.game.addTowers(dartTower);
    }

    for (int k = 0; k < 2; k++) {
        int i = r.nextInt(w);
        int j = r.nextInt(h);
        Tower dartTower = new DartTower(board.getCell(i, j));
        this.game.addTowers(dartTower);
    }

    for (int k = 0; k < 2; k++) {
        int i = r.nextInt(w);
        int j = r.nextInt(h);
        Tower gTower = new GorillaTower(board.getCell(i, j));
        this.game.addTowers(gTower);
    }

    for (int k = 0; k < 2; k++) {
        int i = r.nextInt(w);
        int j = r.nextInt(h);
        Tower mTower = new MonkeyTower(board.getCell(i, j));
        this.game.addTowers(mTower);
    }

    for (int k = 0; k < 2; k++) {
        int i = r.nextInt(w);
        int j = r.nextInt(h);
        Tower nTower = new NeedleTower(board.getCell(i, j));
        this.game.addTowers(nTower);
    }

    for (int k = 0; k < 2; k++) {
        int i = r.nextInt(w);
        int j = r.nextInt(h);
        Tower sTower = new SlowTower(board.getCell(i, j));
        this.game.addTowers(sTower);
    }

    for (int k = 0; k < 2; k++) {
        int i = r.nextInt(w);
        int j = r.nextInt(h);
        Tower iTower = new IceTower(board.getCell(i, j));
        this.game.addTowers(iTower);
    }
}

/**
 * Program entry point: initializes the game, spawns bloons and runs rounds.
 *
 * @param args command line arguments (width, height, number of bloons)
 * @throws Exception if game initialization or execution fails
 */
public static void main(String[] args) throws Exception {
    Livrable livrable4b = new Livrable4b();

    if (args.length < 4) {
        livrable4b.usage();
    }

    int x = Integer.parseInt(args[0]);
    int y = Integer.parseInt(args[1]);
    int nbBloons = Integer.parseInt(args[2]);

    livrable4b.createGame(nbBloons, x, y, 3);

    for (int i = 0; i < 5; i++) {
        livrable4b.game.newRound();
        System.err.println("=========== ROUND " + (i + 1) + "===============");
        livrable4b.playRoundWithTowersEvolution(i);
    }

    for (int i = 0; i < 5; i++) {
        livrable4b.game.newRound();
        System.err.println("=========== ROUND " + (i + 6) + "===============");
        livrable4b.playRoundWithOutEvolution(i);
    }
}
}