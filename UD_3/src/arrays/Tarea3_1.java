package arrays;

import java.util.Scanner;

public class Tarea3_1 {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		double[] numDecimal = new double[5];

		System.out.println("Introduce 5 números decimales: ");
		// numDecimal=sc.nextDouble(); MAL!! Al hacer esto estaba intentando asignar un
										// número decimal al array entero cosa que es incompatible ya que estoy
										// intentando asignar un dato a un array de 5 datos.
		
		for(int i=0;i<numDecimal.length;i++) {
			numDecimal[i]=sc.nextDouble();
		}
		
		for(int i=0;i<numDecimal.length;i++) 
			System.out.println("El número introducido en la posición "+i+" es -> "+numDecimal[i]);
		
//-------------------------------------------------------------------------------------------------------------		
		//Alternativa
		
		System.out.println("\nAlternativa");
		for(double elementos:numDecimal)
			System.out.println(elementos);
		
	}
}
