/**
 * Bomb tower that fires explosive projectiles.
 */
package towerDefense.tower.projectileTower;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import towerDefense.bloon.Bloon;
import towerDefense.board.Cell;
import towerDefense.board.PathCell;
import towerDefense.tower.ProjectileTower;
import towerDefense.tower.util.Projectile;
import towerDefense.tower.util.TowersUpgrades;

/**
 * Bomb Tower class.
 *
 * This tower has:
 * - cost: 600
 * - range: 150
 * - fire speed: 1800 ms
 *
 * It shoots bombs at bloons.
 */
public class BombTower extends ProjectileTower {

    /**
     * Explosion radius expressed in Manhattan distance (in cells).
     */
    public static final int DEFAULT_CADENCE = 1800;

    /**
     * Default attack range for this tower.
     */
    public static final int DEFAULT_RADUIS = 150;

    /**the bomb radius of the bombTower */
    private int bombRaduis;

    /**
     * Map containing the upgrade costs for this tower.
     * Each upgrade type is associated with its price in credits.
     */
    public static final Map<TowersUpgrades, Integer> upgrades = new HashMap<>() {
        {
            put(TowersUpgrades.RADUIS, 250);
            put(TowersUpgrades.POWER, 200);
            put(TowersUpgrades.CADENCE, 300);
        }
    };

    /**
     * Creates a new Bomb Tower.
     *
     * @param cell the cell where the tower is placed
     */
    public BombTower(Cell cell) {
        super(cell);
        this.cadence = DEFAULT_CADENCE;
        this.cost = 600;
        this.raduis = DEFAULT_RADUIS;
        this.bombRaduis = 1;
        this.projectile = Projectile.Bomb;
    }

    /**
     * Returns the upgrade values of this tower.
     *
     * @return map of upgrades
     */
    @Override
    public Map<TowersUpgrades,Integer> getUpgrades(){
        return BombTower.upgrades;
    }

    /**
     * Gets the explosion radius of the bomb.
     *
     * @return explosion radius
     */
    public int getBombRaduis() {
        return this.bombRaduis;
    }

    /**
     * Attacks all bloons in the bomb area around a main target.
     *
     * @param center the center bloon of the explosion
     * @param candidates list of bloons that may be hit
     */
    public void attackArea(Bloon center, List<Bloon> candidates) {
        Objects.requireNonNull(center, "center bloon must not be null");
        for (Bloon other : candidates) {
            if (other != null && isInBombArea(center, other)) {
                super.attackBloon(other);
            }
        }
    }

    /**
     * Checks if a bloon is inside the bomb explosion area.
     *
     * @param center the center bloon
     * @param other the bloon to check
     * @return true if inside explosion range, false otherwise
     */
    private boolean isInBombArea(Bloon center, Bloon other) {
        PathCell c = center.getCurrentCell();
        PathCell o = other.getCurrentCell();
        int dx = Math.abs(c.getX() - o.getX());
        int dy = Math.abs(c.getY() - o.getY());
        return dx + dy <= bombRaduis;
    }

    /**
     * Increases firing speed of the tower by 25%.
     */
    public void upgradeCadence() {
        if (this.canIncreaseCadence) {
            this.cadence = this.cadence / (1.25);
            this.canIncreaseCadence = false;
            System.out.println(this.toString() + " has increased fire rate (cadence) by 25%");
        }
    }

    /**
     * Increases range of the tower.
     */
    public void upgradeRaduis() {
        if (this.canIncreaseRaduis) {
            this.raduis *= 1.5;
            this.canIncreaseRaduis = false;
            System.out.println(this.toString() + " has increased range by 50%");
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
     * Resets range to default value.
     */
    public void downgradeRaduis() {
        if (!this.canIncreaseRaduis) {
            this.raduis = DEFAULT_RADUIS;
            System.out.println(this.toString() + " has reset range");
        }
    }

    /**
     * Increases damage of the projectile.
     */
    public void upgradeDamage() {
        this.projectile.change(this.projectile.getDamage() + 1);
    }

    /**
     * Resets projectile damage.
     */
    public void downgradeDamage() {
        this.projectile.change(2);
    }
}