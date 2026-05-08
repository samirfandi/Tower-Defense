package towerDefense;

/**
 * Exception thrown when the player does not have enough money
 * to perform an action (for example buying a tower).
 */
public class NoMoneyException extends Exception {

    /**
     * Creates a NoMoneyException without a message.
     */
    public NoMoneyException() {
        super();
    }

    /**
     * Creates a NoMoneyException with a custom message.
     *
     * @param msg the error message
     */
    public NoMoneyException(String msg) {
        super(msg);
    }
}