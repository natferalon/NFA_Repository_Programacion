package arrays;

import java.util.Scanner;

public class Futbol {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		final int MAX_JUGADORES = 3;

		String[] jugadores = new String[MAX_JUGADORES];

		int[] goles = new int[MAX_JUGADORES];

		for (int i = 0; i < jugadores.length; i++) {
			System.out.println("Jugador: ");
			jugadores[i] = sc.next();// lo que metas por consola guardalo en i

			System.out.println("Goles: ");
			goles[i] = sc.nextInt();
		}

		for (int i = 0; i < jugadores.length; i++) // Este for es para imprimirlo por consola
			System.out.printf("Jugador: %s goles: %d%n", jugadores[i], goles[i]);

		System.out.println("\n->El jugador pichichi es : " + pichichi(jugadores, goles));// "\n" = salto de linea
		// He creado el metodo pichichi pero se lo aplico a las dos variables que tengo
		// creadas en el main

	}

	static String pichichi(String[] jug, int[] gol) {

		String pichichi = null;
		int max_goles = 0;

		for (int i = 0; i < gol.length; i++) {
			if (gol[i] > max_goles) {
				pichichi = jug[i];
				max_goles = gol[i];
			}
		}

		return pichichi + " Goles: "+max_goles;

	}

}
