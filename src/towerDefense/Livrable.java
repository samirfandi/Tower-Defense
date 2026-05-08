/**
 * Utility / entry classes for Tower Defense deliverables.
 *
 * <p>
 * Small runner or deliverable-specific classes used for grading or demos.
 */
package towerDefense;

import java.util.*;

import towerDefense.action.*;
import towerDefense.bloon.Bloon;
import towerDefense.board.*;
import towerDefense.tower.Tower;
import towerDefense.util.InteractiveListChooser;
import towerDefense.util.RandomListChooser;

/**
 * Classe de base des livrables et des exécutables Tower Defense (modes A/B, interactif ou aléatoire).
 *
 * <p>Fournit la création de partie ({@link #createGame}, {@link #createGameR}), les étapes
 * « joueur » / affichage des ballons / simulation ({@link #step1()}, {@link #randomStep1()},
 * {@link #step2()}, {@link #Step3()}), ainsi qu'une simulation longue {@link #play()} avec
 * évolutions de tours.
 *
 * @see Game
 * @see towerDefense.board.RandomPathBoard
 * @see towerDefense.board.StraightPathBoard
 */
public abstract class Livrable {

    /**
     * Partie en cours partagée par les sous-classes concrètes.
     */
    public Game game;

    /**
     * Type de plateau : {@code 0} pour un chemin aléatoire ({@link towerDefense.board.RandomPathBoard}),
     * valeur non nulle pour plusieurs chemins droits ({@link towerDefense.board.StraightPathBoard}).
     */
    private final int type;

    /**
     * Crée un livrable avec le type de plateau indiqué.
     *
     * @param type {@code 0} = plateau A, sinon plateau B (chemins multiples)
     */
    public Livrable(int type) {
        this.type = type;
    }

    /**
     * Crée une partie complète : génère le plateau, les ballons, puis appelle {@link #addTowers()}
     * pour le livrable concret.
     *
     * @param nbBloons nombre de ballons passé à {@link Game#addAllBloons(int)}
     * @param w largeur du plateau
     * @param h hauteur du plateau
     * @param nbPath nombre de chemins pour un plateau B ({@link towerDefense.board.StraightPathBoard})
     * @throws InvalidBoardException si la configuration du plateau est invalide
     * @throws InvalidPositionException si une tour est placée sur une position invalide
     */
    public void createGame(int nbBloons, int w, int h, int nbPath)
                throws InvalidBoardException, InvalidPositionException {
            Board board;
            if (this.type == 0) {
                board = new RandomPathBoard(w, h);
            } else {
                // On utilise la variable nbPath ici
                board = new StraightPathBoard(w, h, nbPath);
            }

            board.generatePath();

            Game res = new Game(board);
            res.addAllBloons(nbBloons);
            this.game = res;
        }


    

    /**
     * Crée une partie sans placement automatique de tours : génère le plateau,
     * instancie {@link Game} et appelle {@link Game#addAllBloons(int)}.
     *
     * <p>Pour le type B, le nombre de chemins droits est dérivé de {@code nbBloons}
     * (voir constructeur de {@link towerDefense.board.StraightPathBoard}).
     *
     * @param nbBloons nombre de ballons à spawner
     * @param w largeur du plateau
     * @param h hauteur du plateau
     * @throws InvalidBoardException si les dimensions sont invalides
     * @throws InvalidPositionException si une position est invalide
     */
    public void createGameR(int nbBloons, int w, int h)
            throws InvalidBoardException, InvalidPositionException {

        Board board;

        if (this.type == 0) {
            board = new RandomPathBoard(w, h);
        } else {
            board = new StraightPathBoard(w, h, nbBloons);
        }

        board.generatePath();

        Game res = new Game(board);
        res.addAllBloons(nbBloons);
        this.game = res;
    }

    /**
     * Étape 1 (mode aléatoire) : enchaîne des actions tirées par {@link towerDefense.util.RandomListChooser}
     * jusqu'au choix « aucune » ({@code null}), puis enchaîne {@link #step2()} et {@link #Step3()}.
     *
     * @throws Exception si une action échoue (placement, entrées, etc.)
     */
    public void randomStep1() throws Exception {
        System.out.println("===== Step 1 : player plays");

        boolean running = true;
        RandomListChooser<Action> rlc = new RandomListChooser<>();

        List<Action> l = new ArrayList<>();
        l.add(new View(this.game));
        l.add(new BuyIceTower(this.game, 1));
        l.add(new BuySlowTower(this.game, 1));
        l.add(new BuyBombTower(this.game, 1));
        l.add(new BuyDartMonkeyTower(this.game, 1));
        l.add(new BuySniperMonkeyTower(this.game, 1));
        l.add(new BuySuperMonkeyTower(this.game, 1));
        l.add(new BuyTackShooterTower(this.game, 1));
        l.add(new SellTowerB(this.game));
        l.add(new UpgradeTowerB(this.game));

        while (running) {
            Action choix = rlc.choose("Which action ?", l);

            if (choix == null) {
                System.out.println("No more action");
                step2();
                Step3();
                running = false;
            } else {
                choix.execute();
            }
        }
    }

    /**
     * Étape 1 (mode interactif) : menu clavier via {@link towerDefense.util.InteractiveListChooser}
     * jusqu'à l'option de fin de phase, puis {@link #step2()} et {@link #Step3()}.
     *
     * @throws Exception si une action ou la lecture clavier échoue
     */
    public void step1() throws Exception {
        System.out.println("===== Step 1 : player plays");

        boolean running = true;
        InteractiveListChooser<Action> rlc = new InteractiveListChooser<>();

        List<Action> l = new ArrayList<>();
        l.add(new View(this.game));
        l.add(new BuyIceTower(this.game, 0));
        l.add(new BuySlowTower(this.game, 0));
        l.add(new BuyBombTower(this.game, 0));
        l.add(new BuyDartMonkeyTower(this.game, 0));
        l.add(new BuySniperMonkeyTower(this.game, 0));
        l.add(new BuySuperMonkeyTower(this.game, 0));
        l.add(new BuyTackShooterTower(this.game, 0));
        l.add(new SellTowerA(this.game));
        l.add(new UpgradeTowerA(this.game));

        while (running) {
            Action choix = rlc.choose("Which action ?", l);

            if (choix == null) {
                System.out.println("No more action");
                step2();
                Step3();
                running = false;
            } else {
                choix.execute();
            }
        }
    }

    /**
     * Step 2: displays all bloons and their stats.
     */
    public void step2() {
        System.out.println("===== Step 2 : spawn ballons");

        List<Bloon> list = game.getBloons();

        for (int i = 0; i < list.size(); i++) {
            Bloon b = list.get(i);
            System.out.println(b.toString(i + 1)
                    + " speed: " + b.getSpeed()
                    + " health: " + b.getHealth());
        }
    }

    /**
     * Étape 3 : lance la simulation d'une manche via {@link Game#round()}.
     *
     * <p>Le nom conserve une majuscule pour compatibilité avec l'ancien code du projet.
     */
    public void Step3() {
        System.out.println("===== Step 3 : ballons run");
        game.round();
    }

    /**
     * Adds towers to the game. The exact towers and their positions depend on the
     * specific deliverable, and should be implemented in the corresponding
     * subclass.
     * 
     * @throws InvalidPositionException if a tower position is invalid
     */
    public abstract void addTowers() throws InvalidPositionException;

    /**
     * Joue une manche après avoir amélioré deux tours (cadence et portée) selon l'indice {@code i}.
     *
     * @param i indice de manche servant à choisir les tours à faire évoluer
     */
    public void playRoundWithTowersEvolution(int i) {

        // board.display();
        this.game.getTowers().get(2 * i).upgradeCadence();
        this.game.getTowers().get(2 * i + 1).upgradeRaduis();
        this.game.playARound();
    }

    /**
     * Joue une manche après avoir rétrogradé deux tours (cadence et portée) selon l'indice {@code i}.
     *
     * @param i indice de manche servant à choisir les tours à rétrograder
     */
    public void playRoundWithOutEvolution(int i) {
        // board.display();
        this.game.getTowers().get(2 * i).downgradeCadence();
        this.game.getTowers().get(2 * i + 1).downgradeRaduis();
        this.game.playARound();
    }

    /**
     * Prints usage message and exits.
     */
    public abstract void usage();

    /**
     * Runs a full simulation: 5 rounds with tower upgrades followed by 5 rounds
     * with tower downgrades.
     * 
     * @throws InvalidPositionException if a tower position is invalid
     */
    public void play() throws InvalidPositionException {

        this.game.displayBloons();

        System.err.println(" ====== Towers ===== ");
        List<Tower> towers = this.game.getTowers();
        for (Tower t : towers) {
            t.displayTower();
        }
        this.game.getBoard().display();

        for (int i = 0; i < 5; i++) {
            System.err.println("=========== ROUND " + (i + 1) + "===============");
            this.playRoundWithTowersEvolution(i);
            game.newRound();
        }
        for (int i = 0; i < 5; i++) {
            System.err.println("=========== ROUND " + (i + 6) + "===============");
            this.playRoundWithOutEvolution(i);
            game.newRound();
        }
    }

    
}

