package towerDefense.action;

import towerDefense.Game;
import towerDefense.util.Towers;

/**
 * Action for purchasing a TackShooter Tower.
 */
public class BuyTackShooterTower extends Action{
    private Game game;
    private int i;

    /**
     * Creates a TackShooter Tower purchase action.
     * @param game game instance
     * @param i placement mode
     */
    public BuyTackShooterTower(Game game, int i){
        this.game = game;
        this.i = i;
    }

    /**
     * Returns a description of the action.
     */
    public String toString(){
        return "buy a new TackShooter tower (cost: 350)";
    }

    /**
     * Executes the TackShooter Tower purchase.
     * @throws Exception if an error occurs during tower placement or input handling
     */
    public void execute() throws Exception{
        this.buyTower(this.game, Towers.TackShooter, this.i);
    }
}