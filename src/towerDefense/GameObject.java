package towerDefense;

import towerDefense.board.*;

/**
 * Base class for all concrete game objects (towers, bloons, etc.).
 * <p>
 * Stores the current {@link towerDefense.board.Cell} occupied by the object and
 * provides a common abstraction shared by all in‑game entities.
 */
public abstract class GameObject {

    /**
     * The current cell occupied by this game object.
     */
    protected Cell currentCell;

    /**
     * Crée un objet géolocalisé sur la cellule donnée.
     *
     * @param cell cellule occupée initialement
     */
    public GameObject(Cell cell) {
        this.currentCell = cell;
    }

    /**
     * Constructeur sans cellule ; les sous-classes définissent la position plus tard.
     */
    public GameObject() {
    }

    /**
     * Get the current cell of this game object.
     *
     * @return the current cell occupied by this game object
     */
    public Cell getCurrentCell() {
        return this.currentCell;
    }
}
