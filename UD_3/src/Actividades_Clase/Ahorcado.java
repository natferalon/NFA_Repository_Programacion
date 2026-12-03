package Actividades_Clase;

import java.util.Scanner;

public class Ahorcado {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		String palabraSecreta = "semana";

		System.out.println("Comencemos el juego:");

		String palabrasPuntos = ".".repeat(palabraSecreta.length());
		System.out.println(palabrasPuntos);

		System.out.println("¿Intentas adivinarla?");

		boolean acertado = false;
		char letra;

		StringBuilder textoModificado = new StringBuilder(palabrasPuntos);// (StringBuilder)Es una clase de Java, igual
																			// que Scanner
																			// (textoModificable) Es el nombre de la
																			// variable que estoy declarando
		int intentos=9;												// (new) Estoy diciendo que es un nuevo objeto
		int intentosRealizados=0;												
																	// (StringBuilder(palabrasPuntos))Le estoy
																			// diciendo que copie esto en el nuevo
																			// objeto

		do {
			System.out.println("Introduce una letra:");
			letra = Character.toLowerCase(sc.next().charAt(0));

			for (int i = 0; i <= palabraSecreta.length() - 1; i++) { // Recorro todas las posiciones de la palabra
																		// secreta.
				if (letra == palabraSecreta.charAt(i)) {// Compruebo si la letra coincide y, cuando coincide, modifico
														// la posición
					textoModificado.setCharAt(i, letra);					
				}
								
			}
			if (textoModificado.toString().equals(palabraSecreta)) {
				acertado=true;
				System.out.println("CORRECTO!!");
			}else {
				System.out.println("Te quedan {" +(intentos-intentosRealizados)+"} intentos");
			}
			
			intentosRealizados++;
			System.out.println(textoModificado);
		} while (!(acertado||intentosRealizados==intentos));

	}

}
