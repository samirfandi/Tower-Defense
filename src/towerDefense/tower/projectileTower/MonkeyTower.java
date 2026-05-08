/**
 * Monkey tower basic projectile attacker.
 */
package towerDefense.tower.projectileTower;

import java.util.HashMap;
import java.util.Map;
import towerDefense.board.Cell;
import towerDefense.tower.ProjectileTower;
import towerDefense.tower.util.Projectile;
import towerDefense.tower.util.TowersUpgrades;

/**
 * Monkey Tower class.
 *
 * This tower has:
 * - cost: 350
 * - range: 80
 * - fire speed: 1200 ms
 *
 * It shoots projectiles at bloons.
 */
public class MonkeyTower extends ProjectileTower {

    /**
     * Default firing cadence (in milliseconds) for this tower.
     */
    public static final int DEFAULT_CADENCE = 1200;

    /**
     * Default attack range for this tower.
     */
    public static final int DEFAULT_RADUIS = 80;

    /**
     * Map containing the upgrade costs for this tower.
     * Each upgrade type is associated with its price in credits.
     */
    public static final Map<TowersUpgrades, Integer> upgrades = new HashMap<>() {
        {
            put(TowersUpgrades.RADUIS, 150);
            put(TowersUpgrades.CADENCE, 200);
        }
    };

    /**
     * Creates a new Monkey Tower.
     *
     * @param cell the cell where the tower is placed
     */
    public MonkeyTower(Cell cell) {
        super(cell);
        this.cadence = DEFAULT_CADENCE;
        this.raduis = DEFAULT_RADUIS;
        this.cost = 350;
        this.projectile = Projectile.Dart;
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
     * Increases the firing speed of the tower by 25%.
     */
    public void upgradeCadence() {

        if(this.canIncreaseCadence){
            this.cadence = this.cadence/(1.25);
            this.canIncreaseCadence = false;
            System.out.println(this.toString() +" has increased fire rate (cadence) by 25%");
        }

    }

    /**
     * Increases the range of the tower.
     */
    public void upgradeRaduis() {

        if(this.canIncreaseRaduis){
            this.raduis *= 1.20;
            this.canIncreaseRaduis = false;
            System.out.println(this.toString() +" has increased range by 25%");
        }

    }

    /**
     * Resets firing speed to default value.
     */
    public void downgradeCadence() {

        if(! this.canIncreaseCadence){
            this.cadence = DEFAULT_CADENCE;
            System.out.println(this.toString() +" has reset fire rate (cadence)");
        } 
    }

    /**
     * Resets range to default value.
     */
    public void downgradeRaduis() {

        if(! this.canIncreaseRaduis){
            this.cadence = DEFAULT_RADUIS;
            System.out.println(this.toString() +" has reset range");
        } 
    }

    /**
     * Increases damage of the projectile.
     */
    public void upgradeDamage(){
        this.projectile.change(this.projectile.getDamage()+1);
    }

    /**
     * Resets projectile damage.
     */
    public void downgradeDamage(){
        this.projectile.change(1);
    }
}