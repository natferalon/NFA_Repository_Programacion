package arrays;

import java.util.Arrays;

public class Tarea3_9 {
public static void main(String[] args) {
	
	int[] apuestaPrimitiva= {3,16,11,4,25,10};
	int[] combinacionGanadora= {2,11,16,27,45,48};
	
	System.out.println("Tu primitiva es -> "+Arrays.toString(apuestaPrimitiva));
	System.out.println("\nLa combinación ganadora es -> "+Arrays.toString(combinacionGanadora));
	
	System.out.println(" ");
	
	System.out.println("-------------------------------------------------------------------------");
	
	numeroAciertos(apuestaPrimitiva,combinacionGanadora);
	
}
public static void numeroAciertos(int[] apuestaPrimitiva, int[] combinacionGanadora) {
	
	int numeroAciertos=0;
	
	
	for (int i = 0; i < apuestaPrimitiva.length; i++) {
		for (int j = 0; j < combinacionGanadora.length; j++) {
			
			if(apuestaPrimitiva[i]==combinacionGanadora[j]) {
				numeroAciertos++;
			}	
		}
		
	}
	System.out.println("El numero de aciertos es -> { "+numeroAciertos+" }");
}
}
