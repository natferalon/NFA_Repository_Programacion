package Tarea_2;

import java.util.Scanner;

public class Tarea2_3 {
public static void main(String[] args) {
	
	Scanner sc=new Scanner(System.in);
	
	String frase;
	
	System.out.println("Introduce una frase ->");
	frase=sc.nextLine();
	
	//if(frase.charAt(frase.length()/2)==' ')
	
	int longitud=frase.length()/2;
	
	 System.out.println("->" +longitud);
	 
	 	
	System.out.println("El caracter del centro es -> "+frase.charAt(longitud));
	
	if(frase.charAt(longitud)==' ') {
		System.out.println("Es un espacio");
		}else {
			System.out.println("Es un caracter");
		}
}
}
