/**
 * Deliverable-specific helpers for board-related exercises.
 */
package towerDefense.board;

/**
 * A deliverable class for testing RandomPathBoard
 */
public class Livrable1a {

    /**
     * Default constructor for Livrable1a
     */
    public Livrable1a() {
    }

    /**
     * Print usage information and exit
     */
    public static void usage() {
      System.out.println("Usage : java Livrable1a <width> <heigth> (width et heigth des entiers)");
      System.exit(0);
   }

    /**
     * Main method to create and display a RandomPathBoard
     * @param args command line arguments: width and height of the board
     * @throws InvalidPositionException if an invalid position is accessed
     */
    public static void main(String[] args) throws InvalidPositionException {
        if (args.length < 2){
            Livrable1a.usage();
        }
        try{
            RandomPathBoard board = new RandomPathBoard(Integer.parseInt(args[0]), Integer.parseInt(args[1]));
            board.generatePath();
            board.display();
        } catch(InvalidBoardException e){
            System.out.println(e.getMessage());
        }
    }
}
