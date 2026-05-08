/**
 * Slow tower implementation that reduces bloon movement speed.
 */
package towerDefense.tower.effectTower;

import java.util.HashMap;
import java.util.Map;
import towerDefense.bloon.Bloon;
import towerDefense.board.Cell;
import towerDefense.tower.EffectTower;

/**
 * Slow Tower class.
 *
 * This tower has:
 * - cost: 500
 * - range: 100
 * - fire speed: 1500 ms
 *
 * It slows down bloons that are in its range.
 */
public class SlowTower extends EffectTower {

    static int nbTimeABlooonCanBeTouched = 5;
    Map<Bloon, Integer> touchedBloon;
    static int slowEffect = 2;

    /**
     * Creates a new Slow Tower.
     *
     * @param cell the cell where the tower is placed
     */
    public SlowTower(Cell cell) {
        super(cell);
        this.cadence = 1500;
        this.cost = 500;
        this.raduis = 100;
        this.touchedBloon = new HashMap<>();
    }

    @Override
    public void attackBloon(Bloon b) {
        super.attackBloon(b);
        System.out.println(this.toString() + " has decreased the speed of Bloon at ("
                + b.getCurrentCell().getX() + " ," + b.getCurrentCell().getY()
                + ") from " + b.getSpeed() + " to " + b.getCurrentSpeed());
    }

    /**
     * Applies the slow effect to a bloon by reducing its speed.
     *
     * @param b the bloon to slow
     */
    public void applyEffect(Bloon b) {
        b.decreaseSpeed(slowEffect);
    }
}