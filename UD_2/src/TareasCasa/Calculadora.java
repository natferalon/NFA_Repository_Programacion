package TareasCasa;

import java.util.Scanner;

public class Calculadora {
public static void main(String[] args) {
	
	Scanner sc=new Scanner (System.in);
	
	int calculadora = 0;
	
	int num1 ;
	int num2 ;
	boolean otraOperación;
	String again;

	
	
//System.out.println("¿Con cuantos números enteros desea operar? (2 o 3) ");
//eleccion=sc.nextInt();
	
	while(otraOperación=true) {
		

		System.out.println("Has iniciado la calculadora, ¿Que operación desea realizar?(1, 2, 3 o 4)");
		System.out.println("1. Sumar");
		System.out.println("2. Restar");
		System.out.println("3. Multiplicar");
		System.out.println("4. Dividir");
		calculadora=sc.nextInt();
		
		System.out.println("Introduzca el primer número: ");
		num1=sc.nextInt();
		System.out.println("Introduzca el segundo número: ");
		num2=sc.nextInt();
		
		switch(calculadora){
		
		case 1:
			
			System.out.println("El resultado de su operación es -> "+suma(num1,num2));
			break;
		case 2:
			
			System.out.println("El resultado de su operación es -> "+resta(num1,num2));
			break;
		case 3:
			
			System.out.println("El resultado de su operación es -> "+multiplicacion(num1,num2));
			break;
		case 4:
			try {
				System.out.println("El resultado de su operación es -> "+division(num1,num2));
			}catch(ArithmeticException e) {
				System.out.println("No se puede dividir entre 0");
			}
			
			break;
		}
		System.out.println("----------------------------------------------------------------");
			System.out.println("¿Desea realizar otra operación? (yes/no)");
			again=sc.next().toLowerCase();
		
			switch(again) {
			case "yes":
				otraOperación=true;
				break;
			case "no":
				otraOperación=false;
				break;
				default:
					System.out.println("ERROR. Opción no valida.");
		System.out.println("|----------------------------------------------------------------|");
			}
							
	}
		
}
		
		public static int suma (int a, int b) {
			return a+b;
		}
		public static int resta (int a, int b) {
			return a-b;
		}
		public static int multiplicacion (int a, int b) {
			return a*b;
		}
		public static int division (int a, int b) {
			return a/b;
		}
}
