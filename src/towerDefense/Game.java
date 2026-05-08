package towerDefense;

import java.util.*;
import towerDefense.bloon.*;
import towerDefense.board.*;
import towerDefense.tower.*;

/**
 * Contrôleur principal d'une simulation Tower Defense.
 *
 * <p>Conserve l'état de la partie : {@link Board}, liste des
 * {@link towerDefense.bloon.Bloon}, tours placées (via {@link Player#getBuyTowers()}),
 * crédits et vies du joueur. Orchestre chaque tick : ciblage, attaques des tours,
 * déplacement des ballons, crédit gagné si destruction, perte de vie si sortie du chemin.
 *
 * <p><b>Boucles de manche :</b>
 * <ul>
 *   <li>{@link #round()} — utilisée par les démos (ex. {@link Livrable#Step3()}) : s'arrête
 *       quand il n'y a plus de ballon actif ou quand les vies sont à zéro.</li>
 *   <li>{@link #playARound()} — enchaîne les ticks jusqu'à ce que tous les ballons soient
 *       terminés ou détruits, puis appelle {@link #newRound()}.</li>
 * </ul>
 *
 * @see Player
 * @see towerDefense.bloon.Bloon
 */
public class Game {

    /** Points de vie retirés au joueur lorsqu'un ballon atteint la fin du chemin. */
    private static final int BLOONOUTEDMINUS = 1;

    /** Crédits ajoutés au joueur lorsqu'un ballon est détruit. */
    private static final int BLOONDESTROYEDBONUS = 10;

    private final Board board;
    private List<Bloon> bloons;
    private final List<Tower> towers;

    private List<Bloon> initBloons;
    private List<Bloon> destroyedBloons;
    private List<Bloon> outedBloons;

    private final Player player;

    /** Compteur de tick pour {@link #playARound()} et {@link #theBloonsMove(int)}. */
    private int timer = 0;

    /** Horloge affichée par {@link #timer()} pendant {@link #round()}. */
    private int timer1 = 0;

    /**
     * Creates a new Game.
     *
     * @param board the game board
     */
    public Game(Board board) {
        this.board = board;
        this.bloons = new ArrayList<>();
        this.initBloons = new ArrayList<>();
        this.player = new Player();
        this.towers = this.player.getBuyTowers();
        this.destroyedBloons = new ArrayList<>();
        this.outedBloons = new ArrayList<>();
    }

    /**
     * Returns the player.
     *
     * @return the player
     */
    public Player getPlayer() {
        return this.player;
    }

    /**
     * Returns the initial bloons list.
     *
     * @return list of initial bloons
     */
    public List<Bloon> getInitBloons() {
        return this.initBloons;
    }

    /**
     * Returns the game board.
     *
     * @return the board
     */
    public Board getBoard() {
        return this.board;
    }

    /**
     * Returns the towers in the game.
     *
     * @return list of towers
     */
    public List<Tower> getTowers() {
        return this.towers;
    }

    /**
     * Adds a bloon to the game.
     *
     * @param bloon the bloon to add
     */
    public void addBloons(Bloon bloon) {
        this.bloons.add(bloon);
    }

    /**
     * Crée {@code nbBloons} ballons avec vitesse et PV aléatoires dans {@code [1, 10]},
     * en les répartissant en round-robin sur les chemins du plateau
     * (indice {@code k} modulo le nombre de chemins).
     *
     * <p>Réinitialise {@link #bloons} et une copie initiale {@link #initBloons} pour
     * {@link #resetBloons()}. Ne fait rien si {@code nbBloons <= 0} ou s'il n'y a pas de chemin.
     *
     * @param nbBloons nombre total de ballons à créer
     */
    public void addAllBloons(int nbBloons) {
        Random r = new Random();
        List<PathCell>[] paths = this.board.getPath();

        this.bloons = new ArrayList<>();
        this.initBloons = new ArrayList<>();

        if (paths == null || paths.length == 0 || nbBloons <= 0) {
            return;
        }

        for (int k = 0; k < nbBloons; k++) {
            List<PathCell> path = paths[k % paths.length];

            int speed = r.nextInt(10) + 1;
            int pv = r.nextInt(10) + 1;

            Bloon bloon = new Bloon(speed, pv, path);
            Bloon copy = new Bloon(speed, pv, path);

            this.bloons.add(bloon);
            this.initBloons.add(copy);
        }
    }

    /**
     * Returns bloons that are out of the path.
     *
     * @return list of outed bloons
     */
    public List<Bloon> getOutedBloons() {
        return outedBloons;
    }

    /**
     * Returns destroyed bloons.
     *
     * @return list of destroyed bloons
     */
    public List<Bloon> getDestroyedBloons() {
        return destroyedBloons;
    }

    /**
     * Displays the first and last path cells.
     */
    public void displayFirstLastPathCell() {
        System.out.println("Starting cell: (" +
                board.getPath()[0].get(0).getX() + "," +
                board.getPath()[0].get(0).getY() + ")");

        System.out.println("End cell: (" +
                board.getPath()[0].get(board.getPathSize() - 1).getX() + "," +
                board.getPath()[0].get(board.getPathSize() - 1).getY() + ")");
    }

    /**
     * Démarre une nouvelle manche : {@link #resetBloons()}, remise à zéro du timer principal
     * et des listes de suivi des ballons sortis / détruits.
     */
    public void newRound() {
        this.resetBloons();
        this.timer = 0;
        this.destroyedBloons = new ArrayList<>();
        this.outedBloons = new ArrayList<>();
    }

    /**
     * Reconstruit la liste des ballons à partir des survivants (non présents dans
     * {@link #destroyedBloons}), en recréant des copies avec la même vitesse, PV initiaux et chemin.
     */
    public void resetBloons() {
        this.initBloons = new ArrayList<>();

        for (Bloon b : this.bloons) {
            if (!coontains(destroyedBloons, b)) {
                Bloon copy_b = new Bloon(b.getSpeed(), b.getInitHealth(), b.getPath());
                this.initBloons.add(copy_b);
            }
        }

        this.bloons = this.initBloons;
    }

    /**
     * Adds a tower to the game.
     *
     * @param tower the tower to add
     */
    public void addTowers(Tower tower) {
        this.towers.add(tower);
    }

    /**
     * Returns all bloons in the game.
     *
     * @return list of bloons
     */
    public List<Bloon> getBloons() {
        return this.bloons;
    }

    /**
     * Displays bloons statistics (speed and health).
     */
    public void displayBloons() {
        System.err.println(" ====== Bloons ===== ");
        int i = 0;
        for (Bloon bloon : this.getBloons()) {
            System.out.println("bloon " + i + " speed: " + bloon.getSpeed()
                    + " health: " + bloon.getHealth());
            i++;
        }
    }

    /**
     * Displays bloons positions.
     */
    public void displayBloonsPosition() {
        int i = 0;
        for (Bloon bloon : this.getBloons()) {
            if (bloon.canMove()) {
                System.out.println("bloon " + i + " at (" +
                        bloon.getCurrentCell().getX() + "," +
                        bloon.getCurrentCell().getY() + ")");
                i++;
            }
        }
    }

    /**
     * Indique s'il n'y a plus aucun ballon encore « en jeu » (ni en déplacement, ni non terminé).
     *
     * @return {@code true} si aucun ballon ne vérifie {@link towerDefense.bloon.Bloon#isStillInGame()}
     */
    public boolean NoBloonsInThePath() {
        for (Bloon bloon : this.bloons) {
            if (bloon.isStillInGame()) {
                return false;
            }
        }
        return true;
    }

    /**
     * Returns bloons that are still moving.
     *
     * @return list of moving bloons
     */
    public List<Bloon> getBloonInThePath() {
        List<Bloon> res = new ArrayList<>();

        for (Bloon bloon : this.bloons) {
            if (bloon.canMove()) {
                res.add(bloon);
            }
        }

        return res;
    }

    /**
     * Returns bloons on tower target cells.
     *
     * @param tower the tower used
     * @return list of targeted bloons
     */
    public List<Bloon> getBloonsOnTargets(Tower tower) {
        List<Bloon> res = new ArrayList<>();
        List<PathCell> target = this.board.getPathCible(tower);

        for (Bloon bloon : this.getBloonInThePath()) {
            if (target.contains(bloon.getCurrentCell())) {
                res.add(bloon);
            }
        }

        return res;
    }

    /**
     * Choisit un ballon à attaquer parmi les candidats : priorité au plus avancé vers la sortie
     * (moins de cellules restantes), puis à la subdivision la plus grande ; en cas d'égalité,
     * tirage aléatoire parmi ceux à la même position logique.
     *
     * @param bloons ballons atteignables par une tour
     * @return le ballon ciblé, ou {@code null} si la liste est vide
     */
    public Bloon bloonFired(List<Bloon> bloons) {
        if (bloons.isEmpty()) {
            return null;
        }

        int rest = 100;
        int subdivision = 0;
        List<Bloon> inSameCell = new ArrayList<>();

        for (Bloon bloon : bloons) {
            int i = bloon.nbRestCell();
            int j = bloon.getCurrentSubdivision();

            if (i == rest && j == subdivision) {
                inSameCell.add(bloon);
            } else if (i < rest || (i == rest && j > subdivision)) {
                inSameCell.clear();
                inSameCell.add(bloon);
                rest = i;
                subdivision = j;
            }
        }

        Random r = new Random();
        return inSameCell.get(r.nextInt(inSameCell.size()));
    }

    /**
     * Pour chaque tour : si {@link towerDefense.tower.Tower#canAttack()}, sélection d'une cible
     * puis {@link towerDefense.tower.Tower#attackBloon(Bloon)} et réinitialisation du délai ;
     * sinon incrémentation du compteur de temps interne.
     */
    public void theTowersAttackTheBloons() {
        for (Tower tower : this.towers) {
            if (tower.canAttack()) {
                List<Bloon> bloonsOntarget = this.getBloonsOnTargets(tower);
                Bloon b = this.bloonFired(bloonsOntarget);

                if (b != null) {
                    tower.attackBloon(b);
                    tower.initialiseTime();
                }
            } else {
                tower.increaseTime(100);
            }
        }
    }

    /**
     * Teste si {@code b} apparaît dans {@code aList} via {@link Bloon#equals(Object)}.
     *
     * @param aList liste typiquement {@link #destroyedBloons} ou {@link #outedBloons}
     * @param b ballon recherché
     * @return {@code true} si un ballon égal est présent
     */
    public boolean coontains(List<Bloon> aList, Bloon b) {
        for (Bloon bloon : aList) {
            if (bloon.equals(b)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Met à jour chaque ballon : déplacement si {@link towerDefense.bloon.Bloon#canMove()},
     * puis enregistrement unique des destructions (crédit) et des sorties (perte de vie).
     *
     * @param tick index de tick (réservé au débogage ; le déplacement n'en dépend pas actuellement)
     */
    public void theBloonsMove(int tick) {
        int i = 0;

        for (Bloon bloon : this.bloons) {

            if (bloon.canMove()) {
                bloon.move();
            }

            if (bloon.isDestroy()) {
                if (!coontains(destroyedBloons, bloon)) {
                    destroyedBloons.add(bloon);
                    this.player.increaseCredit(BLOONDESTROYEDBONUS);
                }
            } else if (bloon.hasFinished()) {
                if (!coontains(outedBloons, bloon)) {
                    outedBloons.add(bloon);
                    this.player.reduceHealth(BLOONOUTEDMINUS);
                }
            }
            i++;
        }
    }

    /**
     * Enchaîne les ticks (pause 100 ms) jusqu'à ce que {@link #NoBloonsInThePath()} soit vrai,
     * affiche un message puis {@link #newRound()}. Ne vérifie pas les vies du joueur en cours de boucle.
     *
     * <p>Les interruptions de {@link Thread#sleep(long)} sont capturées et imprimées sur la trace.
     */
    public void playARound() {
        try {
            while (!this.NoBloonsInThePath()) {
                this.theTowersAttackTheBloons();
                this.theBloonsMove(this.timer);
                this.timer++;
                Thread.sleep(100);
            }

            System.out.println("The round is finished");
            this.newRound();

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    /**
     * Remet à zéro l'horloge d'affichage {@link #timer1} utilisée par {@link #timer()}.
     */
    public void initializedTimer() {
        this.timer1 = 0;
    }

    /**
     * Affiche la valeur courante de {@link #timer1} puis l'incrémente de 100 (unité d'affichage).
     */
    public void timer() {
        System.out.println("----- time: " + timer1);
        timer1 += 100;
    }

    /**
     * Exécute un pas de simulation via {@link #theBloonsMove(int)} avec {@link #timer},
     * puis affiche les positions des ballons encore actifs (ni sortis ni détruits).
     */
    public void bloonsPositions() {
        System.out.println("----- bloons positions ");
        this.theBloonsMove(timer);

        List<Bloon> list = getBloons();

        for (int i = 0; i < list.size(); i++) {
            Bloon b = list.get(i);

            if (!this.getOutedBloons().contains(b) &&
                !this.getDestroyedBloons().contains(b)) {

                System.out.println("Bloon " + (i + 1) +
                        " at (" + b.getCurrentCell().getX() + ", " +
                        b.getCurrentCell().getY() + ")");
            }
        }
    }

    /**
     * Déclenche une seule passe d'attaques : {@link #theTowersAttackTheBloons()}.
     */
    public void towersShots() {
        System.out.println("----- towers shots ");
        theTowersAttackTheBloons();
    }

    /**
     * Boucle d'une manche « interactive » : à chaque itération, horloge, tirs des tours,
     * {@link #bloonsPositions()}, incrémentation de {@link #timer} et pause 100 ms.
     * S'arrête lorsque tous les ballons sont terminés ou {@link Player#getLifes()} n'est plus positif.
     */
    public void round() {
        try {
            while (!this.NoBloonsInThePath() && this.player.getLifes() > 0) {
                this.timer();
                this.theTowersAttackTheBloons();
                this.bloonsPositions();
                this.timer++;
                Thread.sleep(100);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}