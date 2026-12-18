package arrays;

import java.util.Scanner;

public class Tarea4_2 {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

		String[] palabras = new String[8];
		String[] colores = { "verde", "rojo", "azul", "amarillo", "naranja", "rosa", "negro", "blanco", "morado" };
		String[] resultado = new String[8];

		System.out.println("Array ORIGINAL: ");
		pedirPalabras(palabras, sc);
		mostrarIndiceArrays(palabras);
		mostrarElementoArray(palabras);

		// -------------------------------------------------------------------------

		System.out.println("\n\nArray RESULTADO: ");

		int posicion=0;
		
		for (int i = 0; i < palabras.length;i++) {
			boolean esColor=false;
			for(int j=0; j < colores.length;j++) {
				if(colores[j].equals(palabras[i])) {
				
				esColor=true;
				//System.out.print(resultado[i]);
			}else {
				int z= resultado.length-1;
				resultado[z]=palabras[i];
				z--;
			}
				}
			if(esColor==true) {
				resultado[posicion]=palabras[i];
				posicion++;
				}
		}
			
				
	mostrarIndiceArrays(resultado);
	mostrarElementoArray(resultado);
		
	}
	

	public static void pedirPalabras(String[] a, Scanner sc) {
		System.out.println("Introduce 8 palabras ");

		for (int i = 0; i < a.length; i++) {
			System.out.print("-> ");
			a[i] = sc.next();

		}
	}

	public static void mostrarIndiceArrays(String[] a) {
		for (int i = 0; i < a.length; i++) {

			System.out.print("| " + i + " |");

		}
	}

	public static void mostrarElementoArray(String[] a) {
		System.out.println();
		for (int i = 0; i < a.length; i++) {
			System.out.print("| " + a[i] + " |");
		}
	}
}
