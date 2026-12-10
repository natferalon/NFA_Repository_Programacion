package arrays;

import java.util.Random;
import java.util.Scanner;

public class Ejercicio_pracicar_digi {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		final int FILAS = 6;
		final int COLUMNAS = 4;

		int[][] matriz = new int[FILAS][COLUMNAS];

		Random generador = new Random();

		for (int i = 0; i < matriz.length; i++) {
			for (int j = 0; j < matriz[i].length; j++) {
				matriz[i][j] = generador.nextInt(1, 100);// Un valor entre 1(incluido) y 100(Excluido). Es decir, me va
															// agenerar un número random entyre esos dos valores cuyo
															// primer valor esta incluido y el segundo valor excluido
			}
		}
		
		for (int i = 0; i < matriz.length; i++) {
			for (int j = 0; j < matriz[i].length; j++) {
				
				if(matriz[i][j]<10) {
					System.out.print("[ "+matriz[i][j]+" ]");
				}else {
					System.out.print("[ "+matriz[i][j]+" ]");
				}
				
			}
			System.out.println();
		}
		
		System.out.println("---------------------------------------------------------------------------");
		System.out.print("\nIntroduzca el número que desea buscar : ");
		int numero=sc.nextInt();
		
		boolean encontrado=false;
		
		for (int i = 0; i < matriz.length; i++) {
			for (int j = 0; j < matriz[i].length; j++) {
				
				if(matriz[i][j]==numero) {
					
				}
				
			}
			}
		

	}

	public static void numeroRandom() {
		Random generador = new Random();

	}
}
