package arrays;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Tarea3_4 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Juego: La cámara secreta");

		System.out.print("Introduzca la longitud de la clave secreta: ");
		int longitudNum = sc.nextInt();
//-------------------------------------------------------------------------------------------------------------
		int[] claveSecreta = GenerarClaveSecreta(longitudNum);
		System.out.println("Clave generada. ¿Intentas acertarla?, tiene {" + longitudNum + "} de longitud");
//-------------------------------------------------------------------------------------------------------------
		int[] claveUsuario = new int[longitudNum];

		do {
			System.out.println("\n Introduce una clave: ");

			for (int i = 0; i < claveUsuario.length; i++) {
				claveUsuario[i] = sc.nextInt();

				while (claveUsuario[i] < 1 || claveUsuario[i] > 5) {// Un while para que no deje que el ususario meta un
																	// número mayor a 5 ya que la clave solo va a estar
																	// formadas por números del 1 al 5
					System.out.println("Número no válido. Introduce uno del 1 al 5:");
					claveUsuario[i] = sc.nextInt();
				}
			}
			for (int i = 0; i < claveUsuario.length; i++) {
				if (claveUsuario[i] == claveSecreta[i]) {
					System.out.println("{ " + claveUsuario[i] + " } es igual");

				} else if (claveUsuario[i] > claveSecreta[i]) {
					System.out.println("{ " + claveUsuario[i] + " } es mayor");// Esta diciendo que el número
																				// introducido por el usuario es mayor
																				// al secreto

				} else {
					System.out.println("{ " + claveUsuario[i] + " } es menor");
				}
			}

		} while (!Arrays.equals(claveUsuario, claveSecreta));

		System.out.println("\n¡Has acertado la clave secreta!");

	}

//-------------------------------------------------------------------------------------------------------------
	public static int[] GenerarClaveSecreta(int longitudNum) {

		int[] claveSecreta = new int[longitudNum];

		Random claveRandom = new Random();

		for (int i = 0; i < claveSecreta.length; i++) {
			claveSecreta[i] = claveRandom.nextInt(5) + 1;
		}

		return claveSecreta;

	}

}
