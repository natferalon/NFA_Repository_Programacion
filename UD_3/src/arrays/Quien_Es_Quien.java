package arrays;

import java.util.Random;
import java.util.Scanner;

public class Quien_Es_Quien {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	
	
	String[] objetivos= {"perro", "gato", "zorro", "león"};
	
	String[][] caracteristicas= {
			{"ladra", "olfatea", "ratrea", "jadea"},
			{"maulla","ronronea","araña","agil"},
			{"astuto","agil","naranja","nocturno"},
			{"depredador","imponente","carnivoro","melena"}
	};
	
	boolean acertado=false;
	String opcion;
	
	System.out.println("Comencemos el juego ¿Quién es Quién?");
	System.out.println("Los objetivos seran los siguientes: \n");
	
	mostrarArray(objetivos);
	
	System.out.println("\n¿Seras capaz de adivinarlo?");
	
	int posicion= generarObjetivoRandom(objetivos);
	
	
	do {
		System.out.println("Introduce una característica: ");
		opcion=sc.next();
		
		for (int i = 0; i < caracteristicas.length; i++) {
			
			
			if(opcion.equals(caracteristicas[posicion])) { 
				
				System.out.println("SI");
				
			}else {
				System.out.println("NO!!");
			}
		}
		
		System.out.println("¿Intentas resolverlo? ¿Quién crees que es?");
		opcion=sc.next();
		
		for (int i = 0; i < objetivos.length; i++) {
			
			if(opcion.equals(objetivos[i])) {
				System.out.println("¡¡¡¡ACERTADO!!!!!");
				acertado=true;
			}
		}
		
	} while (!acertado);
	
}
public static void mostrarArray(String[] a) {
	for (int i = 0; i < a.length; i++) {
		System.out.print((i+1)+". ");
		System.out.println(a[i]);
	}
	}
public static int generarObjetivoRandom(String [] a) {
	Random random= new Random();
	
	int posicion=random.nextInt(a.length);// Para que me genere un numero del 0 al numero de elementos que tenga mi array
	
	//System.out.println(a[posicion]);
	
	return posicion;
	
	}

}
