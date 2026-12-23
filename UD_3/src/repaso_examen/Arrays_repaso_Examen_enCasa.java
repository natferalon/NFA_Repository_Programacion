package repaso_examen;

import java.util.Scanner;

/*Crea un método que reciba la matriz de productos, el número de departamento y un precio mínimo. 
 * El método deberá devolver el valor total de las existencias de aquellos productos del departamento seleccionado 
 * cuyo precio unitario sea igual o superior al precio mínimo.

Por ejemplo, si seleccionamos Informática y un precio mínimo de 20 €, deberíamos obtener 2.650 €,
 correspondientes al ordenador y al teclado. */

public class Arrays_repaso_Examen_enCasa {
public static void main(String[] args) {
	
	Scanner sc=new Scanner(System.in);
	
	
	String[][] productos = {
		    {"Ordenador,850,3", "Raton,15,8", "Teclado,25,4"}, // num: 0 -> Informatica
		    {"Camiseta,20,5", "Pantalon,35,4", "Abrigo,80,2"},// num: 1 -> Ropa
		    {"Mesa,120,3", "Silla,45,6", "Armario,250,2"}// num: 2 -> Oficina
		};
	
	System.out.println(" ¿A que departamento desea acceder?");
	int numDepartamento= sc.nextInt();
	
	System.out.println("Marque un precio mínimo: ");
	int precioMin= sc.nextInt();
	
	System.out.println("El valor total en dicho departamento tras aplicar los filtros de precio minimo seria -> "+valorTotal(productos,numDepartamento,precioMin)+" €");
	
	
}
public static int valorTotal(String[][] productos, int numDepartamento, int precioMin) {
	
	int valorTotal=0;
	
	for (int j = 0; j < productos[numDepartamento].length; j++) {
					
		String[] elemntoDepartamento= productos[numDepartamento][j].split(",");
		
		int precio= Integer.parseInt(elemntoDepartamento[1]);
		int cantidad= Integer.parseInt(elemntoDepartamento[2]);
		
		if(precio>=precioMin) {
			valorTotal+=precio*cantidad;
		}
		
	}
	
	
	
	return valorTotal;
	
}
}
