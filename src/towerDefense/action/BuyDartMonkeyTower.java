package towerDefense.action;
import towerDefense.Game;
import towerDefense.util.Towers;

/**
 * Action for purchasing a DartMonkey Tower.
 */
public class BuyDartMonkeyTower extends Action{
    private Game game;
    private int i;

    /**
     * Creates a DartMonkey Tower purchase action.
     * @param game game instance
     * @param i placement mode
     */
    public BuyDartMonkeyTower(Game game, int i){
        this.game = game;
        this.i = i;
    }

    /**
     * Returns a description of the action.
     */
    public String toString(){
        return "buy a new DartMonkey tower (cost: 200)";
    }

    /**
     * Executes the DartMonkey Tower purchase.
     * @throws Exception if an error occurs during tower placement or input handling
     */
    public void execute() throws Exception{
        this.buyTower(this.game, Towers.DartMonkey, this.i);
    }
}