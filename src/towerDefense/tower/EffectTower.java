/**
 * Effect tower base class and related logic.
 *
 * <p>
 * Effect towers apply status effects (slow, ice, etc.) to bloons.
 */
package towerDefense.tower;

import towerDefense.bloon.Bloon;
import towerDefense.board.Cell;

/**
 * Abstract Effect Tower class.
 *
 * Towers that apply effects to bloons (slow, freeze, etc.). No projectiles.
 *
 */
public abstract class EffectTower extends Tower {

    /**
     * Make new Effect Tower
     *
     * @param cell the cell of the tower
     */
    public EffectTower(Cell cell) {
        super(cell);
    }

    /**
     * Apply special effect to bloons
     *
     * @param b bloon to apply effect on
     */
    public abstract void applyEffect(Bloon b);

    /**
     * Attack one bloon by applying the effect.
     *
     * @param b bloon to attack
     */
    public void attackBloon(Bloon b) {
        this.applyEffect(b);
    }

}
