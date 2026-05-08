/**
 * Projectile utilities used by projectile towers.
 *
 * <p>Represents moving projectiles and their collision behaviour.
 */
package towerDefense.tower.util;

/**
 * Types of projectiles used by projectile towers. Each constant carries
 * an associated damage value.
 */
public enum Projectile {
    /** Fast low-damage needle projectile. */
    Needle(1),
    /** Explosive bomb with moderate damage. */
    Bomb(2),
    /** Additional bomb variant with moderate damage. */
    ExtraBomb(2),
    /** Standard dart projectile with low damage. */
    Dart(1),
    /** Sharper dart with increased damage. */
    SharpDart(2),
    /** Very sharp dart with high damage. */
    VerySharpDart(4);

    private int damage;

    Projectile (int damage){
        this.damage = damage;
    }

    /**
     * Return the damage dealt by this projectile type.
     * @return damage value (integer)
     */
    public int getDamage(){
        return this.damage ;
    }

    /** 
     * Increase the damage of this projectile type by a fixed amount. 
     * @param newDamage the amount to increase the damage by
     */
    public void change(int newDamage){
        this.damage = newDamage;
    }

}
