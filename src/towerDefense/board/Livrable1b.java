/**
 * Deliverable-specific helpers for board-related exercises.
 */
package towerDefense.board;

/**
 * A deliverable class for testing StraightPathBoard
 */
public class Livrable1b {

    /**
     * Default constructor for Livrable1b
     */
    public Livrable1b() {
    }

    /**
     * Print usage information and exit
     */
    public static void usage() {
        System.out.println("Usage : java RandomPathBoardMain <width> <heigth> (width et heigth des entiers)");
        System.exit(0);
    }

    /**
     * Main method to create and display a StraightPathBoard
     * @param args command line arguments: width, height, and number of paths
     * @throws InvalidPositionException if an invalid position is accessed
     */
    public static void main(String[] args) throws InvalidPositionException {
        if (args.length < 3) {
            Livrable1b.usage();
        }
        try{
            StraightPathBoard board = new StraightPathBoard(Integer.parseInt(args[0]), Integer.parseInt(args[1]), Integer.parseInt(args[2]));
            board.generatePath();
            board.display();
        }catch(InvalidBoardException e){
            System.out.println(e.getMessage());
        }
    }
}

