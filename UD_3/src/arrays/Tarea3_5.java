package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Tarea3_5 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int[] serie1 = new int[6];
		int[] serie2 = new int[6];

		System.out.println("Primera serie:");
		for (int i = 0; i < serie1.length; i++) {
			System.out.print("Introduce un entero: ");
			serie1[i] = sc.nextInt();
		}
		Arrays.sort(serie1);
		System.out.println("Tabla 1 ordenada-> " + Arrays.toString(serie1));
//-------------------------------------------------------------------------------------------------------------
		System.out.println("Segunda serie:");
		for (int i = 0; i < serie2.length; i++) {
			System.out.print("Introduce un entero: ");
			serie2[i] = sc.nextInt();
		}
		Arrays.sort(serie2);
		System.out.println("Tabla 2 ordenada: " + Arrays.toString(serie2));
//-------------------------------------------------------------------------------------------------------------
		int[] fusion = new int[serie1.length + serie2.length];// Fusiono las dos tablas
		int i = 0; // posición en serie1
		int j = 0; // posición en serie2
		int k = 0; // posición en fusion

		while (i < serie1.length && j < serie2.length) {// Mientras queden datos en las dos, copiamos el menor
			if (serie1[i] <= serie2[j]) {
				fusion[k] = serie1[i];
				i++;
			} else {
				fusion[k] = serie2[j];
				j++;
			}
			k++;
		}

		while (i < serie1.length) {// Copio lo que haya sobrado de serie1
			fusion[k] = serie1[i];
			i++;
			k++;
		}

		while (j < serie2.length) {// Copio lo que haya sobrado de serie2
			fusion[k] = serie2[j];
			j++;
			k++;
		}

		System.out.println("Tabla fusionada: " + Arrays.toString(fusion));
	}
}