package towerDefense; import java.util.*; 
import towerDefense.board.*; 
import towerDefense.tower.Tower; 
import towerDefense.tower.effectTower.*; 
import towerDefense.tower.projectileTower.*; 

/**A class Livrable4a */
public class Livrable4a extends Livrable { 
    /** Constructor of the class Livrable4a */
    public Livrable4a() { 
        super(0); 
    }

/**
 * Displays correct usage of the program and exits.
 * This method is called when invalid command line arguments are provided.
 */
@Override
public void usage() {
    System.out.println("Usage : java Livrable4a <width> <heigth> <nbBloons>(width ,heigth et nbBloons des entiers)");
    System.exit(0);
}

/**
 * Adds towers randomly on the board while avoiding path cells.
 *
 * <p>This method places multiple types of towers (Dart, Gorilla, Monkey,
 * Needle, Slow, Ice) at random valid positions on the board.
 * A position is rejected if it belongs to the enemy path.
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
        while (board.isAPathPosition(i, j)) {
            i = r.nextInt(w);
            j = r.nextInt(h);
        }
        Tower dartTower = new DartTower(board.getCell(i, j));
        dartTower.displaySimpleTower();
        this.game.addTowers(dartTower);
    }

    for (int k = 0; k < 2; k++) {
        int i = r.nextInt(w);
        int j = r.nextInt(h);
        while (board.isAPathPosition(i, j)) {
            i = r.nextInt(w);
            j = r.nextInt(h);
        }
        Tower gTower = new GorillaTower(board.getCell(i, j));
        gTower.displaySimpleTower();
        this.game.addTowers(gTower);
    }

    for (int k = 0; k < 2; k++) {
        int i = r.nextInt(w);
        int j = r.nextInt(h);
        while (board.isAPathPosition(i, j)) {
            i = r.nextInt(w);
            j = r.nextInt(h);
        }
        Tower mTower = new MonkeyTower(board.getCell(i, j));
        mTower.displaySimpleTower();
        this.game.addTowers(mTower);
    }

    for (int k = 0; k < 2; k++) {
        int i = r.nextInt(w);
        int j = r.nextInt(h);
        while (board.isAPathPosition(i, j)) {
            i = r.nextInt(w);
            j = r.nextInt(h);
        }
        Tower nTower = new NeedleTower(board.getCell(i, j));
        nTower.displaySimpleTower();
        this.game.addTowers(nTower);
    }

    for (int k = 0; k < 2; k++) {
        int i = r.nextInt(w);
        int j = r.nextInt(h);
        while (board.isAPathPosition(i, j)) {
            i = r.nextInt(w);
            j = r.nextInt(h);
        }
        Tower sTower = new SlowTower(board.getCell(i, j));
        sTower.displaySimpleTower();
        this.game.addTowers(sTower);
    }

    for (int k = 0; k < 2; k++) {
        int i = r.nextInt(w);
        int j = r.nextInt(h);
        while (board.isAPathPosition(i, j)) {
            i = r.nextInt(w);
            j = r.nextInt(h);
        }
        Tower iTower = new IceTower(board.getCell(i, j));
        iTower.displaySimpleTower();
        this.game.addTowers(iTower);
    }
}
}