package towerDefense.action;
import towerDefense.Game;
import towerDefense.util.Towers;

/**
 * Action for purchasing an Ice Tower.
 */
public class BuyIceTower extends Action{
    private Game game;
    private int i;

    /**
     * Creates an Ice Tower purchase action.
     * @param game game instance
     * @param i placement mode
     */
    public BuyIceTower(Game game, int i){
        this.game = game;
        this.i = i;
    }

    /**
     * Returns a description of the action.
     */
    public String toString(){
        return "buy a new IceTower (cost: 400)";
    }

    /**
     * Executes the Ice Tower purchase.
     * @throws Exception if an error occurs during tower placement or input handling
     */
    public void execute() throws Exception{
        this.buyTower(this.game, Towers.IceTower, this.i);
    }
}