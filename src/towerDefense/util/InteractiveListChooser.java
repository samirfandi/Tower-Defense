package towerDefense.util;

import java.util.List;

/**
 * Choix interactif sur l'entrée standard : affiche une liste numérotée et lit un indice via {@link Input}.
 *
 * <p>L'option {@code 0} termine la phase d'achat et retourne {@code null} ; les indices valides
 * sont {@code 1} … {@code list.size()}.
 *
 * @param <T> type des éléments
 */
public class InteractiveListChooser<T> implements ListChooser<T> {

	/**
	 * Crée un sélecteur utilisant l'entrée standard pour chaque choix.
	 */
	public InteractiveListChooser() {
	}

	/**
	 * {@inheritDoc}
	 *
	 * @return l'élément à la position {@code choice - 1}, ou {@code null} si liste vide ou choix {@code 0}
	 */
	@Override
	public T choose(String msg, List<? extends T> list) {
		// is there is not possible choice, null is returned
		if (list.isEmpty()) {
			return null;
		}
		// shows the items until the user made a valid choice
		int choice = -1;
		while ((choice < 0) || (choice > list.size())) {
			System.out.println(msg);
			System.out.println("      0 - start round");
			int index = 1;
			for (T element : list) {
				System.out.println("      " + (index++) + " - " + element);
			}
			System.out.println("            choice ?");
			try {
				choice = Input.readInt();
			} catch (java.io.IOException e) {
				System.out.println("Please, enter a number between 0 and " + (index-1));
			}
		}
		if (choice == 0) {
				return null;
		}
		return list.get(choice-1);
	}
}
