package arrays;

import java.util.Scanner;

public class Tarea3_1b {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		String[] nombres = new String[5];

		System.out.println("Introduce 5 nombres: ");
				
		for(int i=0;i<nombres.length;i++) {
			nombres[i]=sc.next();
		}
		
		for(int i=0;i<nombres.length;i++) {
			//System.out.println("El nombre introducido en la posición "+i+" es -> "+nombres[i]);
			if(nombres[i].contains("s")) {//solo los nombres que contengan "s"
				System.out.println("El nombre introducido en la posición "+i+" es -> "+nombres[i]);
				}	
		}
		
//-------------------------------------------------------------------------------------------------------------		
		//Alternativa
		
		System.out.println("\nAlternativa");
		for(String elementos:nombres)
			if(elementos.contains("s")) {
				System.out.println(elementos);
				}	
	}
}
