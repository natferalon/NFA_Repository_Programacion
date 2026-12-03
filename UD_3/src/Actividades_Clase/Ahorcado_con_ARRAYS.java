package Actividades_Clase;

import java.util.Scanner;

public class Ahorcado_con_ARRAYS {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		String palabraSecreta = "semana";
		char[] caracteresPS= palabraSecreta.toCharArray();

		System.out.println("Comencemos el juego:");

		String palabrasPuntos = ".".repeat(caracteresPS.length);
		System.out.println(palabrasPuntos);

		System.out.println("¿Intentas adivinarla?");

		boolean acertado = false;
		char letra;

		StringBuilder textoModificado = new StringBuilder(palabrasPuntos);
		int intentos=9;												
		int intentosRealizados=0;												
																	

		do {
			System.out.println("Introduce una letra:");
			letra = Character.toLowerCase(sc.next().charAt(0));

			for (int i = 0; i <= caracteresPS.length- 1; i++) { 
				if (letra == caracteresPS[i]) {
					textoModificado.setCharAt(i, letra);					
				}
								
			}
			if (textoModificado.toString().equals(palabraSecreta)) {
				acertado=true;
				System.out.println("CORRECTO!!");
			}else {
				System.out.println("Te quedan {" +(intentos-intentosRealizados)+"} intentos");
			}
			
			intentosRealizados++;
			System.out.println(textoModificado);
		} while (!(acertado||intentosRealizados==intentos));
	}

}
