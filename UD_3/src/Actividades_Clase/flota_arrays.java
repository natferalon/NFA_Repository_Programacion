package Actividades_Clase;

import java.util.Arrays;

public class flota_arrays {
public static void main(String[] args) {
	
	//tablero();
	


	
}

public static char tablero() {
	char [] posicion=new char[15];
	
	posicion[0]= 'a';
	posicion[1]= 'b';
	posicion[2]= 'c';
	posicion[3]= 'd';
	posicion[4]= 'e';
	posicion[5]= 'f';
	posicion[6]= 'g';
	posicion[7]= 'h';
	posicion[8]= 'i';
	posicion[9]= 'j';
	posicion[10]= 'k';
	posicion[11]= 'n';
	posicion[12]= 'm';
	posicion[13]= 'o';
	posicion[14]= 'p';
	
	for(int i=0; i<posicion.length;i++) 
		System.out.println("En la posición "+i+" se encuentra el caracter "+posicion[i]);
	
	
	return posicion;
}

public static barco() {
	
}
}
