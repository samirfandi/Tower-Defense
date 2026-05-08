/**
 * Exception indicating an invalid position on the board.
 */
package towerDefense.board;

/**
 * exception when x or y is out of the range of the board
 */
public class InvalidPositionException extends Exception {
    /** Constructs a new exception with no detail message
     */
    public InvalidPositionException() {
      super();
    }
    
    /** Constructs a new exception with the specified detail message
     * @param message the specified detail message
     */
    public InvalidPositionException(String message) {
      super(message);
   }
}
