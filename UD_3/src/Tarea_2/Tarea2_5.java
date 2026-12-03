package Tarea_2;

import java.util.Scanner;

public class Tarea2_5 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Por favor, introduzca su nombre y apellidos:");
		String nombreCompleto = sc.nextLine().toLowerCase();

		String nombreSinVocales = nombreCompleto.replaceAll("[aeiouáéíóú]", "");// en el primer parametro pones lo que
																				// quieres que el metodo busque en tu
																				// frase, entre []. En el segundo
																				// parametro ponemos lo que deseamos que
																				// sustituya y ponga en el lugar de en
																				// este caso la vocal.

		System.out.println("Su nombre sin vocales -> " + nombreSinVocales);
	}
}
