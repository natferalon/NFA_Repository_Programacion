package Tarea_2;

import java.util.Scanner;

public class Tarea2_7 {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	
	
	System.out.println("Comencemos el juego 'Acierta la contraseña'");
	System.out.println("Jugador uno, introduce una contraseña:");
	String contraJugador1=sc.next().toLowerCase();
	String contraseña=contraJugador1;
	
			
	System.out.println("Jugador dos, intenta adivinar la contraseña ");
	int numeroCaracteres=contraseña.length();
	System.out.println("Tiene "+numeroCaracteres+" caracteres");
	char pista1=contraseña.charAt(0);
	System.out.println("Empieza por la letra ->"+pista1);
	char pista2=contraseña.charAt(contraseña.length()-1);
	System.out.println("Y termina por la letra ->"+pista2);
	System.out.println("¿Cual crees que es?");
	String respuesta=sc.next().toLowerCase();
	
	if(respuesta.equals(contraseña)) {
		System.out.println("-> ACERTASTE!!");
	}else if(respuesta.length()>contraseña.length()) {
		System.out.println("-> FALLASTE!! Es menor");
	}else if(respuesta.length()<contraseña.length()) {
		System.out.println("-> FALLASTE!! Es mayor");
	}
	
}
}