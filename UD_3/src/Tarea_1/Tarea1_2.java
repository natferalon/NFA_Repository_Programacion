package Tarea_1;

import java.util.Scanner;

public class Tarea1_2 {
public static void main(String[] args) {
	
	numerosComprendidos();
	
}
public static void numerosComprendidos() {
	Scanner sc=new Scanner(System.in);
	
	System.out.println("Introduce un numero :");
	int primerNumero=sc.nextInt();
	System.out.println("Introduce otro numero: ");
	int segundoNumero=sc.nextInt();
	for(int i=primerNumero;i<=segundoNumero;i++) {
		System.out.println("-> "+i);
	}
}
}
