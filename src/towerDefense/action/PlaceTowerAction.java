package towerDefense.action;

import towerDefense.Game;
import towerDefense.board.InvalidPositionException;
import towerDefense.tower.Tower;

/**
 * Action allowing to place a tower on the game board.
 */
public class PlaceTowerAction extends Action {
    private Game game;
    private Tower tower;

    /**
     * Constructs a tower placement action.
     *
     * @param game  the game instance in which to place the tower.
     * @param tower the tower to place.
     */
    public PlaceTowerAction(Game game, Tower tower) {
        this.game = game;
        this.tower = tower;
    }

    
    /**
     * Executes the placement of the tower on the board and displays a confirmation
     * message.
     */
    public void execute() throws InvalidPositionException{
        if (this.tower.getCurrentCell().isAPath()) { 
            throw new InvalidPositionException("Unable to place a tower on the path in (" 
                + tower.getCurrentCell().getX() + ", " + tower.getCurrentCell().getY() + ")");
        }
        // this.game.addTowers(this.tower);
        System.out.println("-> Action : Placement of " + tower.getClass().getSimpleName() +
                " in (" + tower.getCurrentCell().getX() + ", " + tower.getCurrentCell().getY() + ")");
    }

    
    /**
     * Returns a description of this action.
     * 
     * @return a description of the placement.
     */
    public String toString() {
        return "Place the tower " + tower.getClass().getSimpleName();
    }
}