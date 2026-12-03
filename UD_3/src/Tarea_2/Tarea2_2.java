package Tarea_2;

import java.util.Scanner;

public class Tarea2_2 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		String cad = " ";
		String palabra = " ";
		boolean continuar = true;
		String fin = "Fin";

		do {
			System.out.println("Introduce una frase, escribe Fin para terminar:");
			palabra = sc.next();

			if (palabra.equalsIgnoreCase(fin)) {
				continuar = false;
			} else {
				cad = cad + " " + palabra;//[cad=cad.concat(palabra+" ")]
			}

		} while (continuar);//(!palabra.toLowerCase().equals("fin"))

		System.out.println("Cadena-> " + cad);

	}
}
