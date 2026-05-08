package towerDefense.util;

import java.util.List;

/**
 * Stratégie de choix d'un élément dans une liste (interaction clavier ou tirage aléatoire).
 *
 * @param <T> type des éléments proposés
 */
public interface ListChooser<T> {

    /**
     * Retourne un élément de {@code list}, ou {@code null} si la liste est vide ou si l'utilisateur
     * / le tirage signifie « passer » (convention : choix 0 dans les implémentations fournies).
     *
     * @param msg question ou titre affiché devant les options
     * @param list candidats (non modifié)
     * @return l'élément choisi, ou {@code null}
     */
    T choose(String msg, List<? extends T> list);
}
