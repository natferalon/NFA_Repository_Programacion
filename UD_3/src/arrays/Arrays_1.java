package arrays;

import java.util.Arrays;

public class Arrays_1 {

	public static void main(String[] args) {
		 naturales();
		//nombres();
		//colores();
	}

	static void naturales() {
		int[] naturales = { 2, 4, 6, 8 };
		int suma = 0;
		for (int i = 0; i < naturales.length; i++) {
			System.out.println("i= " + i + ": " + naturales[i]);
			suma += naturales[i];
		}
		System.out.println("La suma es: " + suma);

	}

	static void nombres() {
		// Declaración del array sin valor
		String[] nombres = new String[4]; // Puedo crear arrays de dos formas, la primera es de esta forma, instanciando
											// un string o de la siguente forma:

		// Asigno lo svalores de los nombres en el array nombre
		nombres[0] = "Berta";
		nombres[1] = "Antonio";
		nombres[2] = "Carlos";
		nombres[3] = "Paco"; // He declarado 4 String, por lo que dentro de ese array solo habrá 4 valores,
								// siendo 0 la primera posición.

		// -----------------------------------------------------------------------------------------------------------

		String[] chicas = { "Natalia", "Ana" }; // La segunda forma seria esta, asignando los valores directamente

		System.out.println("Primer elemento: " + nombres[0]);
		Arrays.sort(nombres);// Ordena los arrays alfa. , Antinio pasaría a ser la primera posición.
		System.out.println("Primer elemento sort: " + nombres[0]);
		
		System.out.println("Segundo elemento en chicas: "+chicas[1]);

	}
	static void colores() {
		//Arrays con valores definidos directamente
		String[] colores = {"Rojo", "Verde", "Azul"};
		
		System.out.println("Referencia al array en memoria: "+colores);
		System.out.println("Sin ordenar: "+Arrays.toString(colores));
		Arrays.sort(colores);
		System.out.println("Ordenado: "+Arrays.toString(colores));
		
		
		//natalia aprueba de una vez
	}

}
