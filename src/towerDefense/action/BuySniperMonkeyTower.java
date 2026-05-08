package towerDefense.action;

import towerDefense.Game;
import towerDefense.util.Towers;

/**
 * Action for purchasing a SniperMonkey Tower.
 */
public class BuySniperMonkeyTower extends Action{
    private Game game;
    private int i;

    /**
     * Creates a SniperMonkey Tower purchase action.
     * @param game game instance
     * @param i placement mode
     */
    public BuySniperMonkeyTower(Game game, int i){
        this.game = game;
        this.i = i;
    }

    /**
     * Returns a description of the action.
     */
    public String toString(){
        return "buy a new SniperMonkey tower (cost: 500)";
    }

    /**
     * Executes the SniperMonkey Tower purchase.
     * @throws Exception if an error occurs during tower placement or input handling
     */
    public void execute() throws Exception{
        this.buyTower(this.game, Towers.SniperMonkey, this.i);
    }
}