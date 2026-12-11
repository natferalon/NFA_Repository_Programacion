package arrays;

import java.util.Arrays;
import java.util.Random;

public class Tarea5_Caballos {
public static void main(String[] args) {
	
	String[] nombresCaballos= {"Rayo","Pegaso","Trueno","Relámpago","Tornado"};
	
	int[] puntuacion=new int[5];
	
	System.out.println("Ronda 1");
	
	//System.out.println(tiradaRandom(puntuacion));
	//mostrarArray(tiradaRandom(puntuacion));
	mostrarArrayString(nombresCaballos);
//	System.out.println(Arrays.toString(tiradaRandom(puntuacion)));
//	Arrays.toString(tiradaRandom(puntuacion));
//	Arrays.toString(mostrarArrayString(nombresCaballos));
	
	
	
}
public static String[][] arryBidimensional(String[] a, int[] b ){
	
	String [][] arrayBi= new String[5][5];
	
	for (int i = 0; i < arrayBi.length; i++) {
		
		for (int j = 0; j < arrayBi.length; j++) {
			
		}
	}
	
	return null;
	
}
public static int[] tiradaRandom(int[] puntuacion) {
	
	Random numero=new Random();
	
	for (int i = 0; i < puntuacion.length; i++) {
		puntuacion[i] = numero.nextInt(3) + 1;
		
	}
	Arrays.toString(puntuacion)
;	return puntuacion;
}
//public static int[] mostrarArray(int[] a) {
//	
//	for (int mostrar: a) {
//		System.out.println(mostrar);
//	}
//	
//}
public static String[] mostrarArrayString(String[] a) {
	
	for( String mostrar:a) {
		System.out.println(mostrar);
	}
	return a;
	
}
}
