package towerDefense;

import java.util.ArrayList;
import towerDefense.board.*;
import towerDefense.tower.*;
import towerDefense.tower.effectTower.*;
import towerDefense.tower.projectileTower.*;
import towerDefense.tower.util.TowersUpgrades;
import towerDefense.util.*;

/**
 * Joueur : vies, crédits et liste des tours possédées (également la liste utilisée par {@link Game}
 * pour les attaques).
 *
 * <p>Les achats lèvent {@link NoMoneyException} ; les autres opérations affichent un message
 * en cas d'erreur (crédits insuffisants, index invalide).
 *
 * @see Game#getPlayer()
 */
public class Player {

    /** Nombre de vies initial. */
    private static int LIFE = 20;

    /** Crédits initiaux. */
    private static int CREDITS = 2500;

    private int lifes;
    private int credits;
    private ArrayList<Tower> buyTowers;

    /**
     * Creates a new player with default life and credits.
     */
    public Player() {
        this.lifes = LIFE;
        this.credits = CREDITS;
        this.buyTowers = new ArrayList<>();
    }

    /**
     * Returns the number of lives of the player.
     *
     * @return remaining lives
     */
    public int getLifes() {
        return this.lifes;
    }

    /**
     * Returns the current amount of credits.
     *
     * @return credits
     */
    public int getCredits() {
        return this.credits;
    }

    /**
     * Returns the list of towers owned by the player.
     *
     * @return list of owned towers
     */
    public ArrayList<Tower> getBuyTowers() {
        return this.buyTowers;
    }

    /**
     * Buys a tower of the given type and places it on a cell.
     *
     * @param towerType type of tower to buy
     * @param c cell where the tower is placed
     * @throws NoMoneyException if the player does not have enough credits
     */
    public void buyATower(Towers towerType, Cell c) throws NoMoneyException {

        switch (towerType) {

            case IceTower:
                IceTower t = new IceTower(c);
                if (credits - t.getCost() < 0) {
                    throw new NoMoneyException();
                }
                this.credits -= t.getCost();
                this.buyTowers.add(t);
                break;

            case SlowdownTower:
                SlowTower t2 = new SlowTower(c);
                if (credits - t2.getCost() < 0) {
                    throw new NoMoneyException();
                }
                this.credits -= t2.getCost();
                this.buyTowers.add(t2);
                break;

            case BombTower:
                BombTower t3 = new BombTower(c);
                if (credits - t3.getCost() < 0) {
                    throw new NoMoneyException();
                }
                this.credits -= t3.getCost();
                this.buyTowers.add(t3);
                break;

            case TackShooter:
                NeedleTower t4 = new NeedleTower(c);
                if (credits - t4.getCost() < 0) {
                    throw new NoMoneyException();
                }
                this.credits -= t4.getCost();
                this.buyTowers.add(t4);
                break;

            case DartMonkey:
                MonkeyTower t5 = new MonkeyTower(c);
                if (credits - t5.getCost() < 0) {
                    throw new NoMoneyException();
                }
                this.credits -= t5.getCost();
                this.buyTowers.add(t5);
                break;

            case SniperMonkey:
                DartTower t6 = new DartTower(c);
                if (credits - t6.getCost() < 0) {
                    throw new NoMoneyException();
                }
                this.credits -= t6.getCost();
                this.buyTowers.add(t6);
                break;

            case SuperMonkey:
                GorillaTower t7 = new GorillaTower(c);
                if (credits - t7.getCost() < 0) {
                    throw new NoMoneyException();
                }
                this.credits -= t7.getCost();
                this.buyTowers.add(t7);
                break;
        }
    }

    /**
     * Sells a tower at a given index and refunds its cost.
     *
     * @param i index of the tower to sell
     */
    public void sellATower(int i) {
        if (i > buyTowers.size()) {
            System.out.println("Impossible to sell a tower, change the index !!\n");
        } else {
            Tower t = buyTowers.get(i);
            this.credits += t.getCost();
            buyTowers.remove(i);
        }
    }

    /**
     * Upgrades a tower using its index and upgrade type.
     *
     * @param i index of the tower
     * @param upgrade type of upgrade
     */
    public void upgradeATower(int i, TowersUpgrades upgrade) {

        if (i < 0 || i >= buyTowers.size()) {
            System.out.println("Impossible to sell a tower, change the index !!\n");
        } else {

            ProjectileTower tower = (ProjectileTower) buyTowers.get(i);
            Integer cost = ProjectileTower.upgrades.get(upgrade);

            if (cost == null) {
                System.out.println("This upgrade does not exist for this tower!");
                return;
            }

            if (this.credits < cost) {
                System.out.println("Not enough credits for this upgrade!");
                return;
            }

            this.credits -= cost;

            switch (upgrade) {
                case RADUIS:
                    tower.upgradeRaduis();
                    break;
                case POWER:
                    tower.upgradeDamage();
                    break;
                case CADENCE:
                    tower.upgradeCadence();
                    break;
            }

            System.out.println("Upgrade applied! Credits: " + this.credits);
        }
    }

    /**
     * Upgrades a tower directly using a tower reference.
     *
     * @param tower tower to upgrade
     * @param upgrade type of upgrade
     */
    public void upgradeATowerP(Tower tower, TowersUpgrades upgrade) {

        if (!(tower instanceof ProjectileTower)) {
            return;
        }

        Integer cost = tower.getUpgrades().get(upgrade);

        if (cost == null) {
            System.out.println("This upgrade does not exist for this tower!");
            return;
        }

        if (this.credits < cost) {
            System.out.println("Not enough credits for this upgrade!");
            return;
        }

        this.credits -= cost;

        switch (upgrade) {
            case RADUIS:
                tower.upgradeRaduis();
                break;
            case POWER:
                tower.upgradeDamage();
                break;
            case CADENCE:
                tower.upgradeCadence();
                break;
        }
    }

    /**
     * Adds credits to the player.
     *
     * @param value amount to add
     */
    public void increaseCredit(int value) {
        this.credits += value;
    }

    /**
     * Diminue les vies du joueur de {@code value} sans passer en dessous de zéro.
     *
     * @param value nombre de vies à retirer (les valeurs négatives sont traitées comme 0)
     */
    public void reduceHealth(int value) {
        int loss = Math.max(0, value);
        this.lifes = Math.max(0, this.lifes - loss);
    }
}