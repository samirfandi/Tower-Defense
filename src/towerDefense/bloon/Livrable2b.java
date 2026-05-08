/**
 * Deliverable-specific helpers for bloon-related exercises.
 */
package towerDefense.bloon;

/**
 * Entry point for Tower Defense variant B with a straight-path board.
 */
class Livrable2b{

    /**
     * Main entry point. Runs a GameB with default parameters.
     *
     * @param args not used
     */
    public static void main(String[] args) throws Exception {
        

        GameB game= new GameB(10,7,4);
        game.display();
        game.operate();
    }
}