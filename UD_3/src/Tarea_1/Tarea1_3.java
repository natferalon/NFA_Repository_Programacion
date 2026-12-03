package Tarea_1;

import java.util.Scanner;

public class Tarea1_3 {
	public static void main(String[] args) throws opcionErroneaException {

		Scanner sc = new Scanner(System.in);

		boolean repetir=true;
		
		
			
			do {
				try {
				System.out.println("¿Que desea del cilindro ?");
				System.out.println("1. Área ");
				System.out.println("2. Volumen ");
				System.out.print("Selecione 1 o 2 -> ");
				int opcion = sc.nextInt();

				switch (opcion) {
				case 1:
					CalculoAreaCilindro();
					repetir = false;
					break;
				case 2:
					CalculoVolumenCilindro();
					repetir = false;
					break;
				default:
					throw new opcionErroneaException("ERROR. Opción no valida.");
				}

			} 
			catch (opcionErroneaException e) {
				System.out.println(e.getMessage());
			}

		} while (repetir ==true);

	}

	public static void CalculoAreaCilindro() {
		Scanner sc = new Scanner(System.in);

		final double pi = Math.PI;

		System.out.println("Para calcular el área del cilindro, debe introducir su base y altura :");
		System.out.print("Base(r)= ");
		double base = sc.nextDouble();
		System.out.print("Altura(h)= ");
		double altura = sc.nextDouble();

		double area1 = 2 * pi * base;
		double area2 = altura + base;
		double areaTotal = area1 * area2;

		System.out.println("El area [2*pi*r*(h+r)] de su cilindro es -> " + areaTotal);

	}

	public static void CalculoVolumenCilindro() {

		Scanner sc = new Scanner(System.in);

		final double pi = Math.PI;

		System.out.println("Para calcular el volumen del cilindro, debe introducir su base y altura :");
		System.out.print("Base(r)= ");
		int base = sc.nextInt();
		System.out.print("Altura(h)= ");
		double altura = sc.nextDouble();

		int baseAlCuadrado = base * base;
		double volumen = pi * baseAlCuadrado * altura;

		System.out.println("El volumen [pi*r^2*h] de su cilindro es -> " + volumen);
	}
}

class opcionErroneaException extends Exception {
	public opcionErroneaException(String mensaje) {
		super(mensaje);
	}
}
