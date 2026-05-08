/**
 * Exception types thrown when a board is invalid.
 */
package towerDefense.board;

/**
 * exception when x or y is out of the range of the board
 */
public class InvalidBoardException extends Exception {
    /** Constructs a new exception with no detail message
     */
    public InvalidBoardException() {
      super();
    }
    
    /** Constructs a new exception with the specified detail message
     * @param message the specified detail message
     */
    public InvalidBoardException(String message) {
      super(message);
   }
}
