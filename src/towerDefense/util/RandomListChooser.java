package towerDefense.util;

import java.util.List;
import java.util.Random;

/**
 * Implémentation de {@link ListChooser} par tirage aléatoire.
 *
 * <p>Avec probabilité {@code 1 / (n + 1)}, retourne {@code null} (« aucune action ») ;
 * sinon retourne l'élément d'indice {@code pick - 1} après affichage des options.
 *
 * @param <T> type des éléments
 */
public class RandomListChooser<T> implements ListChooser<T> {

    private final Random random = new Random();

    /**
     * Crée un sélecteur avec un générateur aléatoire interne distinct par instance.
     */
    public RandomListChooser() {
    }

    /**
     * {@inheritDoc}
     *
     * <p>La liste vide produit immédiatement {@code null} sans affichage.
     */
    @Override
    public T choose(String msg, List<? extends T> list) {
        if (list.isEmpty()) {
            return null;
        }
        int pick = random.nextInt(list.size() + 1); // 0..size
        if (pick == 0) {
            return null;
        }
        System.out.println(msg);
        System.out.print("[0 - none");
        int index = 1;
        for (T element : list) {
            System.out.print(", " + (index++) + " - " + element);
        }
        System.out.println("]");
        return list.get(pick - 1);
    }

}
