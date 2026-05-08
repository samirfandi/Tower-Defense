package towerDefense.action;

import towerDefense.tower.Tower;

/**
 * Action allowing to remove an upgrade from an existing tower (downgrade).
 */
public class DowngradeTowerAction extends Action {
    private Tower tower;

    /**
     * Builds a tower downgrade action.
     *
     * @param tower the tower that will lose its upgrade.
     */
    public DowngradeTowerAction(Tower tower) {
        this.tower = tower;
    }

    
    /**
     * Executes the tower downgrade and displays a message.
     */
    public void execute() {
        this.tower.downgradeCadence();
        System.out.println("-> Action: Evolution removed from " + tower.getClass().getSimpleName() +
                " in (" + tower.getCurrentCell().getX() + ", " + tower.getCurrentCell().getY() + ")");
    }

    
    /**
     * Returns a description of this action.
     * 
     * @return a description of the downgrade.
     */
    public String toString() {
        return "Downgrade the tower " + tower.getClass().getSimpleName();
    }
}