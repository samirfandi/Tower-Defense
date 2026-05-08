package towerDefense.action;
import towerDefense.Game;
import towerDefense.util.Towers;

/**
 * Action for purchasing a Bomb Tower.
 */
public class BuyBombTower extends Action{
    private Game game;
    private int i;

    /**
     * Creates a Bomb Tower purchase action.
     * @param game game instance
     * @param i placement mode (random or manual)
     */
    public BuyBombTower(Game game, int i){
        this.game = game;
        this.i = i;
    }

    /**
     * Returns a description of the action.
     */
    public String toString(){
        return "buy a new Bomb tower (cost: 600)";
    }

    /**
     * Executes the Bomb Tower purchase.
     * @throws Exception if an error occurs during tower placement or input handling
     */
    public void execute() throws Exception{
        this.buyTower(this.game, Towers.BombTower, this.i);
    }
}