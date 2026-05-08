package towerDefense.bloon;

/**
 * Behaviour contract for movable entities in the Tower Defense game.
 * <p>
 * Implementations are expected to advance their internal position/state when
 * {@link #move()} is called, typically once per game tick.
 */
public interface Movable {

    /**
     * Advance the object by one movement step (e.g. one game tick). The concrete
     * implementation decides how far and under which conditions the object moves.
     */
    void move();
    //int getSpeed();
    //int getHealth();
    //void startMove();
    //boolean canMove();
    //Cell getCurrentCell();
    //boolean isStillInGame();
    //boolean isDestroy();
    //int nbRestCell();
    //int getCurrentSubdivision();
    //void changeHealth(int max);
}
