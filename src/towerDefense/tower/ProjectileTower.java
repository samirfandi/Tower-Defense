/**
 * Projectile tower base class and related logic.
 *
 * <p>
 * Projectile towers fire projectiles at bloons.
 */
package towerDefense.tower;

import static java.lang.Math.max;
import java.util.HashMap;
import java.util.Map;
import towerDefense.bloon.Bloon;
import towerDefense.board.Cell;
import towerDefense.tower.util.Projectile;
import towerDefense.tower.util.TowersUpgrades;

/**
 * Abstract Projectile Tower class.
 * <p>
 * Towers that shoot projectiles at bloons.
 *
 */
public abstract class ProjectileTower extends Tower {

    /**
     * Map containing the upgrade costs for this tower.
     * Each upgrade type is associated with its price in credits.
     */
    public static final Map<TowersUpgrades, Integer> upgrades = new HashMap<>();

    /**
     * Whether this tower is allowed to increase its radius (raduis) during
     * upgrades.
     */
    protected boolean canIncreaseRaduis;

    /**
     * Whether this tower is allowed to increase its firing cadence during
     * upgrades.
     */
    protected boolean canIncreaseCadence;
    /**
     * Whether this tower is allowed to increase its Damage during
     * upgrades.
     */
    protected boolean canIncreaseDamage;

    /**
     * Projectile used by this tower
     */
    protected Projectile projectile;

    /**
     * Make new Projectile Tower
     *
     * @param cell the cell of the tower
     */
    public ProjectileTower(Cell cell) {
        super(cell);
        this.canIncreaseCadence = true;
        this.canIncreaseRaduis = true;
        this.canIncreaseDamage = true;
    }

    /**
     * Change projectile
     */
    /**
     * Change the projectile used by this tower.
     *
     * @param projectile the new projectile type
     */
    public void changeProjectile(Projectile projectile) {
        this.projectile = projectile;
    }

    /**
     * Attack one bloon with projectile
     *
     * @param b bloon to attack
     */
    public void attackBloon(Bloon b) {
        int neWhealth = b.getHealth() - this.projectile.getDamage();
        b.changeHealth(max(0, neWhealth));
        System.out.println(this.toString() + " +> shoots at Bloon at ("
                + b.getCurrentCell().getX() + " ," + b.getCurrentCell().getY() + ")");
    }

    /**
     * Get the projectile type used by this tower.
     *
     * @return the projectile type used by this tower
     */
    public Projectile getProjectile() {
        return this.projectile;
    }

    /**
     * Get the damage of the projectile used by this tower.
     *
     * @return the damage of the projectile used by this tower
     */
    public int getDamage() {
        return this.projectile.getDamage();
    }

    /**
     * Display detailed information about this projectile tower, including the
     * projectile type and its damage in addition to the generic tower stats.
     */
    @Override
    public void displayTower() {
        String projectileInfo = (this.projectile != null)
                ? this.projectile.name() + " (damage=" + this.projectile.getDamage() + ")"
                : "none";
        System.out.println(
                this.getClass().getSimpleName()
                + " at (" + this.getCurrentCell().getX() + ", " + this.getCurrentCell().getY() + ")"
                + " | cost=" + this.cost
                + " | range=" + this.raduis
                + " | fire rate=" + this.cadence + " ms"
                + " | projectile=" + projectileInfo
        );
    }

    /**
     * Upgrades the firing rate (cadence) of the tower. Subclasses can override
     * this method to implement specific upgrade behavior.
     */
    public void upgradeCadence() {
        // default implementation does nothing
    }

    /**
     * Upgrades the power (Puissance) of the tower. Subclasses can override this
     * method to implement specific upgrade behavior.
     */
    public void upgradeDamage() {
        // default implementation does nothing
    }

    /**
     * Upgrades the raduis (Portée) of the tower. Subclasses can override this
     * method to implement specific upgrade behavior.
     */
    public void upgradeRaduis() {
        // default implementation does nothing
    }
}
