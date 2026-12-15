package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Tarea3_10 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int[] tabla = new int[6];

//		rellenaPares(tabla);

		System.out.println("\nNúmero de impares desechados -> " + rellenaPares(tabla));

	}

	public static int rellenaPares(int[] tabla) {
		Scanner sc = new Scanner(System.in);

		int imparesDesechados = 0;

		System.out.println("Introduce números, solo se guardaran los pares, el resto seran desechados: ");

		for (int i = 0; i < tabla.length;) {// El for no tiene por que llevar el incremento

			System.out.print("-> ");
			tabla[i] = sc.nextInt();

			//boolean par = tabla[i] % 2 == 0;

			if (tabla[i] % 2 == 0) {
				i++;

			} else {
				imparesDesechados++;
			}

		}

		System.out.println("\nArray de numeros pares -> " + Arrays.toString(tabla));
		// System.out.println(imparesDesechados);

		return imparesDesechados;
	}
}
