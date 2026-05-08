/**
 * Dart tower that fires fast, single-target projectiles.
 */
package towerDefense.tower.projectileTower;

import java.util.HashMap;
import java.util.Map;
import towerDefense.board.Cell;
import towerDefense.tower.ProjectileTower;
import towerDefense.tower.util.Projectile;
import towerDefense.tower.util.TowersUpgrades;

/**
 * Dart Tower class.
 *
 * This tower has:
 * - cost: 200
 * - range: 100
 * - fire speed: 1000 ms
 *
 * It shoots darts at bloons.
 */
public class DartTower extends ProjectileTower {

    private static int powerIncrease = 2;

    /**
     * Default firing cadence (in milliseconds) for this tower.
     */
    public static final int DEFAULT_CADENCE = 2000;

    /**
     * Map containing the upgrade costs for this tower.
     * Each upgrade type is associated with its price in credits.
     */
    public static final Map<TowersUpgrades, Integer> upgrades = new HashMap<>() {
        {
            put(TowersUpgrades.POWER, 300);
            put(TowersUpgrades.CADENCE, 200);
        }
    };

    /**
     * Creates a new Dart Tower.
     *
     * @param cell the cell where the tower is placed
     */
    public DartTower(Cell cell) {
        super(cell);
        this.cadence = DEFAULT_CADENCE;
        this.cost = 500;
        this.raduis = 100000;
        this.projectile = Projectile.VerySharpDart;
    }

    /**
     * Returns the available upgrades and their costs for this tower.
     *
     * @return a map linking each upgrade type to its cost
     */
    @Override
    public Map<TowersUpgrades,Integer> getUpgrades(){
        return DartTower.upgrades;
    }

    /**
     * Increases the damage of the tower's projectiles.
     */
    public void upgradeDamage() {
        this.projectile.change(this.projectile.getDamage() + powerIncrease);
    }

    /**
     * Increases the firing speed of the tower.
     */
    public void upgradeCadence() {
        if (this.canIncreaseCadence) {
            this.cadence = this.cadence / (1.25);
            this.canIncreaseCadence = false;
            System.out.println(this.toString() + " has increased fire rate (cadence) by 25%");
        }
    }

    /**
     * Resets firing speed to default value.
     */
    public void downgradeCadence() {
        if (!this.canIncreaseCadence) {
            this.cadence = DEFAULT_CADENCE;
            System.out.println(this.toString() + " has reset fire rate (cadence)");
        }
    }

    /**
     * Reduces the damage of the projectile.
     */
    public void downgradeDamage() {
        this.projectile.change(4);
    }
}