package TareasCasa;

import java.util.Scanner;

class restNoValidaException extends Exception{
	public restNoValidaException (String mensaje) {
		super(mensaje);
	}
	}

public class Calculadora_2 {
	public static void main(String[] args) throws restNoValidaException {
		
		Scanner sc=new Scanner (System.in);
		
		int calculadora = 0;
		
		int a ;
		int b ;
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
			a=sc.nextInt();
			System.out.println("Introduzca el segundo número: ");
			b=sc.nextInt();
			
			switch(calculadora){
			
			case 1:
				
				System.out.println("El resultado de su operación es -> "+suma(a,b));
				break;
			case 2:
				
				System.out.println("El resultado de su operación es -> "+resta(a,b));
				
				
				break;
			case 3:
				
				System.out.println("El resultado de su operación es -> "+multiplicacion(a,b));
				break;
			case 4:
				try {
					System.out.println("El resultado de su operación es -> "+division(a,b));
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
			public static int resta (int a, int b) throws restNoValidaException {
				if (b>a) {
					throw new restNoValidaException("ERROR. Resta no válida");
				}
				return a-b;
				
			}
			public static int multiplicacion (int a, int b) {
				return a*b;
			}
			public static int division (int a, int b) {
				return a/b;
			}
			
			
			}

