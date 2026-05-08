/**
 * Common tower abstraction for the Tower Defense game.
 *
 * <p>
 * Defines basic tower behaviour such as attack timing and targeting.
 */
package towerDefense.tower;

import java.util.Map;
import towerDefense.GameObject;
import towerDefense.bloon.Bloon;
import towerDefense.board.Cell;
import towerDefense.tower.util.TowersUpgrades;

/**
 * Tour abstraite : coût, portée ({@code raduis}), cadence de tir et compteur de temps jusqu'au prochain tir.
 *
 * <p>Les sous-classes {@link EffectTower} et {@link ProjectileTower} spécialisent les attaques.
 * Les méthodes {@code upgrade*} / {@code downgrade*} sont surchargées par les types concrets.
 */
public abstract class Tower extends GameObject {

    /**
     * Map containing the upgrade costs for this tower.
     * Each upgrade type is associated with its price in credits.
     */
    protected Map<TowersUpgrades,Integer> upgrades;

    /** Cost to buy tower */
    protected int cost;
    /**
     * Range of tower
     */
    protected int raduis;
    /**
     * Time between shots
     */
    protected double cadence;
    /**
     * List of target path cells
     */
    //protected List<PathCell> target ;
    protected int time;
    
    /**
     * Make new tower
     *
     * @param cell the cell of the tower
     */
    public Tower(Cell cell) {
        super(cell);
        this.time = 0;
    }

    /**
     * Retourne le prix d'achat affiché et remboursé à la vente.
     *
     * @return coût en crédits
     */
    public int getCost() {
        return this.cost;
    }

    /**
     * Retourne la portée d'attaque (unités internes du jeu ; orthographe historique {@code raduis}).
     *
     * @return rayon effectif
     */
    public int getRaduis() {
        return this.raduis;
    }

    /**
     * Retourne l'intervalle minimal entre deux tirs (ms), comparé au compteur {@link #time}.
     *
     * @return cadence en millisecondes
     */
    public double getCadence() {
        return this.cadence;
    }

    /**
     * Returns the available upgrades and their costs for this tower.
     *
     * @return a map linking each upgrade type to its cost
     */
    public Map<TowersUpgrades, Integer> getUpgrades() {
        return this.upgrades;
    }

    /**
     * Return whether the tower is ready to attack (time counter reached
     * cadence).
     *
     * @return {@code true} when the tower can attack
     */
    public boolean canAttack() {
        return this.time >= this.cadence;
    }

    /**
     * Increase the internal time counter by the specified amount.
     *
     * @param t time to add (milliseconds)
     */
    public void increaseTime(int t) {
        this.time += t;
    }

    /**
     * Reset the internal time counter to zero (used after firing).
     */
    public void initialiseTime() {
        this.time = 0;
    }

    /**
     * Applique l'effet de cette tour au ballon ciblé (dégâts, ralentissement, gel, etc.).
     *
     * @param b cible ; ne doit pas être {@code null} si appelé depuis la boucle standard
     */
    public abstract void attackBloon(Bloon b);

    /*public void setTarget(List<PathCell> targetList){
        this.target = targetList;
    }*/
    /**
     * Display detailed information about this tower: its concrete type,
     * position and main statistics (cost, range, fire rate).
     */
    public void displayTower() {
        System.out.println(
                this.getClass().getSimpleName()
                + " at (" + this.getCurrentCell().getX() + ", " + this.getCurrentCell().getY() + ")"
                + " | cost=" + this.cost
                + " | range=" + this.raduis
                + " | fire rate=" + this.cadence + " ms"
        );
    }

    /**
     * Display only the type of the tower and its position, in the form
     * {@code TypeTower at (x,y)}.
     */
    public void displaySimpleTower() {
        System.out.println(
                this.getClass().getSimpleName()
                + " at (" + this.getCurrentCell().getX() + ", " + this.getCurrentCell().getY() + ")"
        );
    }

    /**
     * Display only the type of the tower and its position, in the form
     * {@code TypeTower at (x,y)}.
     */
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + " at (" + this.getCurrentCell().getX() + ", " + this.getCurrentCell().getY() + ")";
    }

    /**
     * Increases the tower's firing cadence (fire rate).
     *
     * <p>
     * The base implementation does nothing; subclasses may override this method
     * to implement specific upgrade behavior.
     */
    public void upgradeCadence() {
    }

    /**
     * Increases the tower's range ("raduis").
     *
     * <p>The base implementation does nothing; subclasses may override this
     * method to implement specific upgrade behavior.
     */
    public void upgradeRaduis() {
    }

    /**
     * Augmente les dégâts ou la puissance d'effet ; implémentation par défaut sans effet.
     */
    public void upgradeDamage() {
    }

    /**
     * Decreases the tower's firing cadence (fire rate) back to a lower level.
     *
     * <p>The base implementation does nothing; subclasses may override this
     * method to implement specific downgrade behavior.
     */
    public void downgradeCadence() {
    }

    /**
     * Decreases the tower's range ("raduis") back to a lower level.
     *
     * <p>The base implementation does nothing; subclasses may override this
     * method to implement specific downgrade behavior.
     */
    public void downgradeRaduis() {
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || !(o instanceof Tower)) {
            return false;
        }
        Tower other = (Tower) o;
        return Double.compare(this.cadence, other.cadence) == 0 
            && this.cost == other.cost 
            && this.raduis == other.raduis 
            && this.getCurrentCell().equals(other.getCurrentCell());
    }
}
