package towerDefense.action;

import towerDefense.Game;
import towerDefense.util.Towers;

/**
 * Action for purchasing a SuperMonkey Tower.
 */
public class BuySuperMonkeyTower extends Action{
    private Game game;
    private int i;

    /**
     * Creates a SuperMonkey Tower purchase action.
     * @param game game instance
     * @param i placement mode
     */
    public BuySuperMonkeyTower(Game game, int i){
        this.game = game;
        this.i = i;
    }

    /**
     * Returns a description of the action.
     */
    public String toString(){
        return "buy a new SuperMonkey tower (cost: 1200)";
    }

    /**
     * Executes the SuperMonkey Tower purchase.
     * @throws Exception if an error occurs during tower placement or input handling
     */
    public void execute() throws Exception{
        this.buyTower(this.game, Towers.SuperMonkey, this.i);
    }
}