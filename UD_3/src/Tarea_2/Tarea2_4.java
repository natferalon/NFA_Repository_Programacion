package Tarea_2;

import java.util.Scanner;

public class Tarea2_4 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Introduzca una frase:");
		String frase = sc.nextLine();
//		frase = sc.nextLine().toCharArray;
		
//		int caracteres = frase.length();
//
//		System.out.println(caracteres);
		
		int espaciosBlancos = 0;
		
		for (int i = 0; i < frase.length(); i++) {

			if (frase.charAt(i) ==' ') {//no estaba utilizando (i)!!!
				//(cadena[i]==' ') array
				
				espaciosBlancos++;//incrementa la cuenta

			}
		}

		System.out.println("Tu frase tiene " + espaciosBlancos + " en blanco. ");

	}
}
