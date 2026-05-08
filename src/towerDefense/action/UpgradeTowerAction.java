package towerDefense.action;

import towerDefense.tower.Tower;

/**
 * Action allowing to improve the statistics of an existing tower.
 */
public class UpgradeTowerAction extends Action {
    private Tower tower;

    /**
     * Builds a tower upgrade action.
     *
     * @param tower the tower that will receive the upgrade.
     */
    public UpgradeTowerAction(Tower tower) {
        this.tower = tower;
    }

    
    /**
     * Executes the tower upgrade and displays a message.
     */
    public void execute() {
        this.tower.upgradeCadence();
        System.out.println("-> Action : Évolution appliquée à " + tower.getClass().getSimpleName() +
                " en (" + tower.getCurrentCell().getX() + ", " + tower.getCurrentCell().getY() + ")");
    }

    
    /**
     * Returns a description of this action.
     * 
     * @return a description of the development.
     */
    public String toString() {
        return "Évoluer la tour " + tower.getClass().getSimpleName();
    }
}