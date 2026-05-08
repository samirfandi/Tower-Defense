package towerDefense.action;
import towerDefense.Game;
import towerDefense.NoMoneyException;
import towerDefense.board.Board;
import towerDefense.board.Cell;
import towerDefense.board.InvalidPositionException;
import towerDefense.tower.Tower;
import towerDefense.util.Input;
import towerDefense.util.Towers;

/**
 * Action exécutable dans la boucle de jeu (achat, vente, vue, évolution, etc.).
 *
 * <p>La méthode utilitaire {@link #buyTower(Game, Towers, int)} factorise l'achat avec position
 * aléatoire ({@code mode &gt; 0}) ou saisie utilisateur ({@code mode == 0}).
 */
public abstract class Action {

    /**
     * Constructeur réservé aux sous-classes concrètes d'actions.
     */
    protected Action() {
    }

    /**
     * Exécute l'action (effet de bord sur {@link Game} / {@link towerDefense.Player}).
     *
     * @throws Exception en cas d'échec (E/S, placement, etc.)
     */
    public abstract void execute() throws Exception;

    /**
     * Libellé affiché dans les menus de choix ({@link towerDefense.util.ListChooser}).
     *
     * @return description courte de l'action
     */
    @Override
    public abstract String toString();

    /**
     * Lit un entier sur l'entrée standard en réessayant après erreur de format.
     *
     * @param prompt message affiché avant la saisie
     * @return entier valide saisi par l'utilisateur
     */
    private static int readIntSafe(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Input.readInt(); 
            } catch (java.io.IOException e) {
                System.out.println("Please, enter a number");
            }
        }
    }
     /**
     * Buys a tower and places it on the board.
     * The position can be random or chosen by the user.
     *
     * @param game the current game
     * @param type the type of tower to buy
     * @param i if > 0, use random position; otherwise ask user input
     * @throws Exception if an error occurs during tower placement or input handling
     */
    public void buyTower(Game game, Towers type, int i) throws Exception {
        System.out.println("Executing action : buy " + type);

        Board board = game.getBoard();
        Cell cell;

        if(i>0){
            while (true) {
            try {
                int x = (int) (Math.random()*game.getBoard().getWidth());
                int y = (int) (Math.random()*game.getBoard().getheight());
                cell = board.getCell(x, y);
                break;
            } catch (InvalidPositionException e) {
            }
        }
        }
        else{
        while (true) {
            try {
                int x = readIntSafe("x ?");
                int y = readIntSafe("y ?");

                cell = board.getCell(x, y);
                break;

            } catch (InvalidPositionException e) {
                System.out.println("Invalid position: " + e.getMessage());
            }
        }
    }

        try {
            int before = game.getPlayer().getCredits();
            game.getPlayer().buyATower(type, cell);
            Tower t = game.getPlayer().getBuyTowers()
                    .get(game.getPlayer().getBuyTowers().size() - 1);

            int after = game.getPlayer().getCredits();

            System.out.println(t + " has been bought (money: " 
                + before + " -> " + after + ")");

        } catch (NoMoneyException e) {
            System.out.println("you don't have enough money to buy this tower");
        }
    }
}