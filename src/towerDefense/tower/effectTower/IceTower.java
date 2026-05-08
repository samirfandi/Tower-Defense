/**
 * Ice tower implementation that applies freezing or slowing effects.
 */
package towerDefense.tower.effectTower;

import java.util.HashMap;
import java.util.Map;
import towerDefense.bloon.Bloon;
import towerDefense.board.Cell;
import towerDefense.tower.EffectTower;

/**
 * Ice Tower class.
 *
 * Tower has: - cost: 400 - range: 100 - fire speed: 1500 ms
 *
 * Freezes bloons in range.
 *
 */
public class IceTower extends EffectTower {

    static int nbTimeABlooonCanBeTouched = 1;
    Map<Bloon, Integer> touchedBloon;

    /**
     * Make new Ice Tower
     *
     * @param cell the cell of the tower
     */
    public IceTower(Cell cell) {
        super(cell);
        this.cadence = 1500;
        this.cost = 400;
        this.raduis = 100;
        this.touchedBloon = new HashMap<>();
    }

    /**
     * Attack the given bloon and apply freezing effect.
     *
     * @param b the bloon to attack and freeze
     */
    @Override
    public void attackBloon(Bloon b) {
        super.attackBloon(b);
        System.out.println(this.toString() + " shoots on Bloon at (" + b.getCurrentCell().getX() + " ," + b.getCurrentCell().getY() + ") and froze it");
    }

    @Override
    /**
     * Apply freezing effect to the given bloon.
     *
     * @param b the bloon to freeze
     */
    public void applyEffect(Bloon b) {
        b.froze();
    }
}
