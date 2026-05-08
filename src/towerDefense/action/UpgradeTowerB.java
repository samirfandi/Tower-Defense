package towerDefense.action;

import java.util.ArrayList;
import java.util.List;

import towerDefense.Game;
import towerDefense.tower.Tower;
import towerDefense.tower.util.TowersUpgrades;
import towerDefense.util.RandomListChooser;

/**
 * Action to upgrade a tower using random selection.
 */
public class UpgradeTowerB extends Action {

    private Game game;

    /**
     * Creates an upgrade tower action.
     * @param game the current game instance
     */
    public UpgradeTowerB(Game game){
        this.game = game;
    }

    /**
     * Returns a text description of the action.
     */
    public String toString(){
        return "upgrade a tower";
    }

    /**
     * Executes the action to upgrade a random tower.
     */
    public void execute(){
        System.out.println("Executing action : upgrade a tower");
        RandomListChooser<Tower> chooser1 = new RandomListChooser<>();
        List<Tower> list = this.game.getTowers();
        List<Tower> choices = new ArrayList<>();
        choices.addAll(list);
        Tower selected = chooser1.choose("Which tower to upgrade ?", choices);
        if(selected == null){
            System.out.println("there is no tower to upgrade or you decide to not upgrade any tower");
            return;
        }
        RandomListChooser<TowersUpgrades> chooser2 = new RandomListChooser<>();
        List<TowersUpgrades> l = new ArrayList<>();
        l.add(TowersUpgrades.CADENCE);
        l.add(TowersUpgrades.POWER);
        l.add(TowersUpgrades.RADUIS);
        TowersUpgrades choice = chooser2.choose("which type of upgrade", l);
        int before = this.game.getPlayer().getCredits();
        this.game.getPlayer().upgradeATowerP(selected, choice);
        int after = this.game.getPlayer().getCredits();
        System.out.println("Upgrade applied (money: " + before + " -> " + after + ")");
    }
}