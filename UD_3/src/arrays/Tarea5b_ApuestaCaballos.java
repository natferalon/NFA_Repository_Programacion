package arrays;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Tarea5b_ApuestaCaballos {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		String[] nombresCaballos = { "Rayo", "Pegaso", "Trueno", "Relámpago", "Tornado" };

		int[] puntuacion = new int[5];

		int numRonda = 1;
		int rondasTotales = 0;
		boolean ganador = false;
		String nombreCaballoGanador = null;

		System.out.println("Carrera de caballos");
		
		System.out.println("¡HAGAN SUS APUESTAS!");
		apuestas(nombresCaballos);
		
		String enter;
		do {

			System.out.println("Pulsa enter para continuar: ");
			enter = sc.nextLine();

			System.out.println("Ronda " + numRonda);

			Imprimir(nombresCaballos, tiradaRandom(puntuacion));

			int mejorPuntuacion = 0;// Inicializo la variable fuera del for y a 0 para que por cada iteración de la
									// i (en caso de superar los 20)se reinicie la cuenta

			for (int i = 0; i < puntuacion.length; i++) {

				if (puntuacion[i] >= 20) {
					if (puntuacion[i] > mejorPuntuacion) {// Con este ifestoy corrigiendo/evitando un error en el caso
															// de que
															// en la misma ronda dos caballos lleguen a 20 o superen los
															// 20
						ganador = true;
						nombreCaballoGanador = nombresCaballos[i];
						mejorPuntuacion = puntuacion[i];// Con esto estoy actualizando la variable para que en el caso
														// de superar los 20 en alguna iteración de la i, se
														// quede/guarde la puntuación más alta para en el caso de que 2
														// caballos superen los 20, gane el que más puntos lleve
					}
				}

			}
			numRonda++;
			rondasTotales++;
			System.out.println("---------------------------------------------------");
		} while (!ganador);

		System.out.println("Caballo Ganador -> " + nombreCaballoGanador);
		System.out.println("Total Rondas disputadas -> " + rondasTotales);

	}
public static void apuestas(String[] a) {
	Scanner sc = new Scanner(System.in);
	
	double totalApostado= 0.0;
	double dineroRestante=20.0;
	int seleccionCaballo;
	double importeApuesta;
	String opcion;
	boolean continuar=true;
	
	do {
		System.out.println("Caballos Disponibles: ");
		
		for (int i = 0; i < a.length; i++) {
			System.out.print((i+1)+". ");
			System.out.println(a[i]);
		}
		
		System.out.println("\nTotal apostado: "+totalApostado);
		System.out.println("Dinero restante: "+dineroRestante);
		System.out.print("Seleccione caballo (1-5): ");
		seleccionCaballo=sc.nextInt();
		System.out.print("Importe a apostar: ");
		importeApuesta=sc.nextDouble();
		if(importeApuesta>dineroRestante) {
			System.out.println("Supera el límite de 20€");
		}else {
			totalApostado+=importeApuesta;
			dineroRestante-=importeApuesta;
		}
		System.out.print("¿Desea realizar otra apuesta? (s/n): ");
		opcion=sc.next().toLowerCase();
		
		switch (opcion) {
		case "n": {
			continuar=false;
		break;
		}
		default:
			throw new IllegalArgumentException("Opcion no valida: " + opcion);
		}
		
	} while ((dineroRestante!=0.0)||(continuar==true));
}
	public static void Imprimir(String[] a, int[] b) {

		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i]);
			for (int j = 0; j < b[i]; j++) {
				System.out.print("#");
			}
			System.out.println();
		}

	}

	public static int[] tiradaRandom(int[] puntuacion) {

		Random numero = new Random();

		for (int i = 0; i < puntuacion.length; i++) {
			puntuacion[i] += numero.nextInt(3) + 1;

		}
		Arrays.toString(puntuacion);
		return puntuacion;
	}

	public static String[] mostrarArrayString(String[] a) {

		for (String mostrar : a) {// Esta es la otra forma que hay de recorrer el array, como dijo el profesor
			System.out.println(mostrar);
		}
		return a;

	}

}
