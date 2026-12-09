package arrays;

import java.util.Scanner;

public class Tarea3_2 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("¿Cuantos números desea introducir?");
		int numeros=sc.nextInt();
//-------------------------------------------------------------------------------------------------------------		
		int[] numEnteros=new int[numeros];
		
		System.out.println("Introduce los "+numeros+ " números :");
		
		for(int i=0;i<numEnteros.length; i++) {
			numEnteros[i]=sc.nextInt();
		}
//-------------------------------------------------------------------------------------------------------------		
		for(int i=numEnteros.length-1;i>=0; i--) {
			System.out.println("En la posición "+i+" se encuentra guardado el número "+numEnteros[i]);
		}
	}
	
}
