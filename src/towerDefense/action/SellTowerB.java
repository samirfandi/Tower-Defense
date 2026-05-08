package towerDefense.action;

import java.util.ArrayList;
import java.util.List;

import towerDefense.Game;
import towerDefense.tower.Tower;
import towerDefense.util.RandomListChooser;

/**
 * Action to sell a tower using random selection.
 */
public class SellTowerB extends Action{
    private Game game;

    /**
     * Creates a sell tower action.
     * @param game the current game instance
     */
    public SellTowerB(Game game){
        this.game = game;
    }

    /**
     * Returns a text description of the action.
     */
    public String toString(){
        return "sell an existing tower";
    }

    /**
     * Executes the action to sell a random tower.
     */
    public void execute(){
        System.out.println("Executing action : sell an existing tower");
        RandomListChooser<Tower> chooser = new RandomListChooser<>();
        List<Tower> list = this.game.getTowers();
        List<Tower> choices = new ArrayList<>();
        choices.addAll(list);
        Tower selected = chooser.choose("Which tower to sell ?", choices);
        if(selected == null){
            System.out.println("there is no tower to sell");
            return;
        }
        int i = this.game.getTowers().indexOf(selected);
        int before = this.game.getPlayer().getCredits();
        this.game.getPlayer().sellATower(i);
        int after = this.game.getPlayer().getCredits();

        System.out.println(selected.toString()+" has been sold (money: "+ before + " -> " + after + ")");
    }
}