package towerDefense.action;

import towerDefense.Game;
import towerDefense.board.InvalidPositionException;

/**
 * Action to display the current game state.
 */
public class View extends Action{

    private Game game;

    /**
     * Creates a view action.
     * @param game the current game instance
     */
    public View(Game game){
        this.game = game;
    }

    /**
     * Returns a text description of the action.
     */
    public String toString(){
        return "View";
    }

    /**
     * Shows player information and the game board.
     */
    public void execute() throws InvalidPositionException{
        System.out.println("Player Lifes : " +this.game.getPlayer().getLifes());
        System.out.println("Player money : " +this.game.getPlayer().getCredits());
        this.game.getBoard().display();
    }
}