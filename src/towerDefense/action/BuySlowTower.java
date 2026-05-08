package towerDefense.action;

import towerDefense.Game;
import towerDefense.util.Towers;

/**
 * Action for purchasing a Slowdown Tower.
 */
public class BuySlowTower extends Action{
    private Game game;
    private int i;

    /**
     * Creates a Slowdown Tower purchase action.
     * @param game game instance
     * @param i placement mode
     */
    public BuySlowTower(Game game, int i){
        this.game = game;
        this.i = i;
    }

    /**
     * Returns a description of the action.
     */
    public String toString(){
        return "buy a new SlowdownTower (cost: 500)";
    }

    /**
     * Executes the Slowdown Tower purchase.
     * @throws Exception if an error occurs during tower placement or input handling
     */
    public void execute() throws Exception{
        this.buyTower(this.game, Towers.SlowdownTower, this.i);
    }
}