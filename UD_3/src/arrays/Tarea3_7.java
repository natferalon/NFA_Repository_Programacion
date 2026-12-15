package arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Tarea3_7 {
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		int[][] notas = new int[3][5];                      /*{ // 5 Notas, 1 por cada alumno (5 alumnos)
													{ 5, 4, 6, 7, 7 }, // Primer trimestre
													{ 6, 5, 7, 8, 8 }, // Segundo trimestre
													{ 7, 6, 8, 9, 9 }// Tercer Trimestre
											};*/
		System.out.println("Introduce las notas (números enteros) de los alumnos por trimestre: ");
		for(int i=0; i<notas.length;i++) {
			for(int j=0; j<notas[i].length; j++) {
				System.out.print("-> " );
				notas[i][j]=sc.nextInt();
				
			}
		}

		notasTrimestre(notas);
		System.out.println("\n----------------------------------------------------------------");
		mediaNotasTrimestre(notas);
		System.out.println("\n----------------------------------------------------------------");
		mediaAlumnos(notas);

		/*
		 * Apuntes: notas.length -> Mira cuantos arrays tengo dentro de mi array
		 * principal(osea, filas) notas[0].length-> Mira el numero de elementos del
		 * primer array que esta dentro de la matriz(osea, las columnas de la primera
		 * fila) notas[i].length-> Mira el numero de elementos situados en la posición i
		 * notas[i][j]-> Mira el valor concreto situado en la fila i y la columna j
		 */
	}

	public static void notasTrimestre(int[][] notas) {
		System.out.println("NOTAS: ");
		System.out.println(" ");
		
		for (int i = 0; i < notas.length; i++) {
			for (int j = 0; j < notas[i].length; j++) {
				// System.out.print(notas[i][j]+" ");
//			System.out.print("Primer Trimestre: "+notas[0][j]);
//			System.out.print("\nSegundo Trimestre: "+notas[1][j]);
//			System.out.print("\nTercer Trimestre: "+notas[2][j]);

			}

			System.out.println((i + 1) + "º Trimestre " + Arrays.toString(notas[i]));
		}

//	//System.out.println(Arrays.deepToString(notas));
//	String visual="";
//	for(int i=0; i<notas.length; i++) {
//		visual+="[";
//		for (int j=0; j<notas[i].length; j++) {
//			visual+=notas[i][j]+",";
//		}
//		visual+="]\n";
//	}
//	System.out.println(visual);
//	
//	for (int i = 0; i < notas.length; i++) {
//		
//		System.out.println(i+1+" "+Arrays.toString(notas[i]));
//	}	
//	
//	for (int i = 0; i < notas.length; i++) {
//		
//        System.out.println("Alumno: " + notas[i] + 
//                           " | Nota: " + notas[i][0]);
//    }
	}

	public static void mediaNotasTrimestre(int[][] notas) {

		System.out.println("MEDIAS POR TRIMESTRE :");// Para la suma por trimestre, i permanece fijo, y j va
														// cambiendo/recorriendo sus posiciones, con esto recorro
														// la matriz horizontalmente, por eso he inicializado suma
														// dentro del for i, para que cuando se sumen todas las
														// posiciones de j en una posición de i se reinicie la cuenta

		System.out.println(" ");
		
		for (int i = 0; i < notas.length; i++) {
			int suma = 0;
			for (int j = 0; j < notas[i].length; j++) {

				suma += notas[i][j];

			}
			// double media = suma / 5.0;// No se me puede olvidar el .0 si no perderia los
			// decimales
			double media = (double) suma / notas[i].length;// De esta forma si cambio la matriz en el futuro no afecta
															// al codigo.
			System.out.println("Media " + (i + 1) + "º Trimestre -> " + media);
		}

	}

	public static void mediaAlumnos(int[][] notas) {

		System.out.println("MEDIA ANUAL POR ALUMNO :");
		System.out.println(" ");
		
		for(int j=0; j<notas[0].length; j++) {
			
			int sumaNotasAlumnos=0;
			
			for (int i = 0; i < notas.length; i++) {
				
				sumaNotasAlumnos+=notas[i][j];
				
			}
			
			double media= (double)sumaNotasAlumnos/notas.length;
			//System.out.println(sumaNotasAlumnos);
			System.out.println("Alumno "+(j+1)+" su media es -> "+media);
		}
		
	}

}
