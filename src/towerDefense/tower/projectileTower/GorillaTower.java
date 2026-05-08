/**
 * Gorilla tower (heavy hitter) implementation.
 */
package towerDefense.tower.projectileTower;

import java.util.*;
import towerDefense.board.Cell;
import towerDefense.tower.ProjectileTower;
import towerDefense.tower.util.*;

/**
 * Gorilla Tower class.
 *
 * This tower has:
 * - cost: 1200
 * - range: 200
 * - fire speed: 300 ms
 *
 * It is a strong tower with a fast fire rate.
 */
public class GorillaTower extends ProjectileTower {

    /**
     * Default firing cadence (in milliseconds) for this tower.
     */
    public static final int DEFAULT_CADENCE = 300;

    /**
     * Default attack range for this tower.
     */
    public static final int DEFAULT_RADUIS = 200;

    /**
     * Map containing the upgrade costs for this tower.
     * Each upgrade type is associated with its price in credits.
     */
    public static final Map<TowersUpgrades, Integer> upgrades = new HashMap<>() {
        {
            put(TowersUpgrades.RADUIS, 400);
            put(TowersUpgrades.POWER, 600);
        }
    };

    /**
     * Creates a new Gorilla Tower.
     *
     * @param cell the cell where the tower is placed
     */
    public GorillaTower(Cell cell) {
        super(cell);
        this.cadence = 300;
        this.raduis = 200;
        this.cost = 1200;
        this.projectile = Projectile.SharpDart;
    }

    /**
     * Returns the available upgrades and their costs for this tower.
     *
     * @return a map linking each upgrade type to its cost
     */
    @Override
    public Map<TowersUpgrades,Integer> getUpgrades(){
        return BombTower.upgrades;
    }

    /**
     * Increases the range of the tower by 20%.
     */
    public void upgradeRaduis() {

        if (this.canIncreaseRaduis) {
            this.raduis *= 1.5;
            this.canIncreaseRaduis = false;
            System.out.println(this.toString() + " has increased range by 50%");
        }

    }

    /**
     * Resets the range to default value.
     */
    public void downgradeRaduis() {

        if (!this.canIncreaseRaduis) {
            this.cadence = DEFAULT_RADUIS;
            this.canIncreaseCadence = true;
            System.out.println(this.toString() + " has reset range");
        }

    }

    /**
     * Increases firing speed of the tower.
     */
    public void upgradeCadence() {
        this.cadence = (this.cadence / 3);
    }

    /**
     * Resets firing speed to default value.
     */
    public void downgradeCadence() {
        this.cadence = DEFAULT_CADENCE;
    }

    /**
     * Increases damage of the projectile.
     */
    public void upgradePuissance() {
        this.projectile.change(this.projectile.getDamage() + 2);
    }

    /**
     * Resets projectile damage.
     */
    public void downgradePuissance() {
        this.projectile.change(2);
    }
}