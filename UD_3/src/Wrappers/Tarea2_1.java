package Wrappers;

import java.util.Scanner;

public class Tarea2_1 {
	public static void main(String[] args) {

		String palabra1;
		String palabra2;

		Scanner sc = new Scanner(System.in);

		System.out.println("Introduce una palabra");
		palabra1=sc.next();
		System.out.println("Introduce otra palabra");
		palabra2=sc.next();
		
		System.out.println("Longitud de tu primera palabra -> "+palabra1.length());
		System.out.println("Longitud de tu segunda palabra -> "+palabra2.length());
		
		if(palabra1.length()>palabra2.length()) {
			System.out.println("Tu priemra palabra es más larga");
		}else if (palabra1.length()<palabra2.length()){
			System.out.println("Tu segunda palabra es más larga");
		}else {
			System.out.println("Tus palabras son iguales");
		}

	}
}
