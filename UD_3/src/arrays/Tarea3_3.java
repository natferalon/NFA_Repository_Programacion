package arrays;

import java.util.Scanner;

public class Tarea3_3 {
public static void main(String[] args) {
	
	Scanner sc=new Scanner(System.in);
	
	System.out.println("¿Cuantos números debe introducir el ususario?");
	int n=sc.nextInt();
	
	System.out.println("-------------------------------------------------");
	
	int[] numUsuario=new int[n];
	
	System.out.println("Porfavor, introduzca {"+n+"} números para continuar: ");
	
	for(int i=0; i<numUsuario.length; i++) {
		numUsuario[i]=sc.nextInt();
	}
	
	for(int i=0; i<numUsuario.length; i++) {
		System.out.println("En la posición "+i+" se ha introducido el número -> "+numUsuario[i]);
	}
	System.out.println("---------------------------------------------------------------------------");
	
	int numPositivo = 0;
	int sumaNumPositivos=0;
	int numNegativo = 0;
	int sumaNumNegativos=0;
	int numCeros= 0;
	
	for(int i=0; i<numUsuario.length; i++) {
	if(numUsuario[i]>0) {
		sumaNumPositivos=sumaNumPositivos+numUsuario[i];
		numPositivo++;
		}
	if (numUsuario[i]<0) {
		sumaNumNegativos=sumaNumNegativos+numUsuario[i];
		numNegativo++;
		}
	if (numUsuario[i]==0) {
		numCeros++;
	}
	}
//-------------------------------------------------------------------------------------------------------------
	double mediaPos=sumaNumPositivos/numPositivo;
	double mediaNeg=sumaNumNegativos/numNegativo;
	
	System.out.println("\nSuma de los números positivos-> "+sumaNumPositivos);
	System.out.println("Media de los números positivos introducidos-> "+mediaPos);
	System.out.println("\nSuma de los números negativos-> "+sumaNumNegativos);
	System.out.println("Media de los números negativos introducidos-> "+mediaNeg);	
	System.out.println("\nNúmero de 0 introducidos-> "+numCeros);
	
}
}