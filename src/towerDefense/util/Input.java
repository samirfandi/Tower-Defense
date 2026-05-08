package towerDefense.util;

import java.util.Scanner;

/**
 * Lecture simple sur l'entrée standard (une instance temporaire par appel statique).
 *
 * <p>{@link #readInt()} consomme l'entrée ; en cas de format invalide, la ligne est ignorée
 * et une {@link java.io.IOException} est levée pour permettre une nouvelle tentative.
 */
public class Input {

	/** Scanner associé à une instance créée pour un seul appel. */
	private Scanner scanner;

	/** Construit un lecteur sur {@link System#in}. */
	public Input() {
	   this.scanner = new Scanner(System.in);
	}
	
	/**
	 * Lit le prochain token comme chaîne (sans l'espace ou saut de ligne final).
	 *
	 * @return chaîne saisie
	 */
	public static String readString() {
      return new Input().localReadString();
	}
	
	private String localReadString() {
		return this.scanner.next();
	}

	
	/**
	 * Lit un entier. Si la saisie n'est pas un entier, avance le scanner et lève une exception.
	 *
	 * @return entier lu
	 * @throws java.io.IOException si le token courant n'est pas un entier valide
	 */
	public static int readInt() throws java.io.IOException {
	   return new Input().localReadInt();
	}
	
	private int localReadInt() throws java.io.IOException {
		try {
			return this.scanner.nextInt();
		} catch (Exception e) {
			this.scanner.skip(".*");
			throw new java.io.IOException();
		}
	}	
}
