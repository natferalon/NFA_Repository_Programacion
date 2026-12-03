package Actividades_Clase;

import java.util.Arrays;

public class flota_arrays {
public static void main(String[] args) {
	
	//tablero();
	int [] posicion=new int[15];


	for(int i=0;i<10;i++) {
		posicion[i]=+i;
	}
	System.out.println(Arrays.toString(posicion));
}

public static char tablero() {
	char [] posicion=new char[15];
	for(int i=0;i<10;i++) {
		posicion[i]=(char) ('a'+i);
	}
	
	
	for(int i=0; i<posicion.length;i++) 
		System.out.println("En la posición "+i+" se encuentra el caracter "+posicion[i]);
	
	
	return posicion;
}

public static barco() {
	
}
}
