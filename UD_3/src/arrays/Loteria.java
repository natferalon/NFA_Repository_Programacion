package arrays;

import java.util.Arrays;
import java.util.Random;

public class Loteria {
public static void main(String[] args) {
	
	
	int[] numeroBoleto=new int[100000];
	
	//System.out.println(numeroAleatorio(numeroBoleto));
	
//	String[] premios= new String
	
	int numpremios=1807;
	//crearBomboPremios(numpremios);
	
	//System.out.println("Premio generado -> ");
	//System.out.println(indicePremioGenerado(crearBomboPremios(numpremios)));
	//indicePremioGenerado(crearBomboPremios(numpremios));
	
	String premioAsignado=null;
	String[] arrayBombo=crearBomboPremios(numpremios); //De esta forma guardo el array que me devuelve mi metodo
	int indicePremio;
	
	
	String[][] PremiosAsignados= new String[numpremios][2];
	for (int i = 0; i < PremiosAsignados.length; i++) {
		for (int j = 0; j < PremiosAsignados.length; j++) {
			PremiosAsignados[i][0]=numeroAleatorio(numeroBoleto);
			
		}
	}
	for (int i = 0; i < PremiosAsignados.length; i++) {
		do {
			indicePremio= indicePremioGenerado(arrayBombo.length);// De esta forma genero el indice del array dentro de sus limites
		} while (arrayBombo[indicePremio]==premioAsignado);
		PremiosAsignados[i][1]=arrayBombo[indicePremio];
		arrayBombo[indicePremio] = premioAsignado;
		}
	
	
	
	for (int i = 0; i < PremiosAsignados.length; i++) { 
		System.out.println("NÚMERO -> "+PremiosAsignados[i][0]+" | PREMIO : "+PremiosAsignados[i][1]);
		
	}
	
}
public static String numeroAleatorio(int[] a) {
	Random numeroAleatorio=new Random();
	
	int numero= numeroAleatorio.nextInt(a.length);
	
	String numeroACadena= String.valueOf(numero);
	return numeroACadena;
	
}
public static String[] crearBomboPremios(int a) {
	
	String[] bomboPremios= new String[a];
	
	bomboPremios[0]="PRIMER PREMIO";
	bomboPremios[1]="SEGUNDO PREMIO";
	bomboPremios[2]="TERCERO PREMIO";
	bomboPremios[3]="CUARTO PREMIO";
	bomboPremios[4]="CUARTO PREMIO";
	
	for (int i = 5; i < 13; i++) {
		bomboPremios[i]="QUINTO PREMIO";
	}
	
	for (int i = 13; i < a; i++) {
		bomboPremios[i]="pedrea";
	}
	
	System.out.println("Bombo de premios creado...");
	
	return bomboPremios;
	
}
public static int indicePremioGenerado(int a) {
	Random premioAleatorio=new Random();
	
	int premioGenerado= premioAleatorio.nextInt(a);
		
	return premioGenerado;
	
}
public static String premioGenerado(String [] a, int b) {
	
	String premioGenerado= null;
	
	for (int i = 0; i < a.length; i++) {
		premioGenerado= a[b];
	}
	
	return premioGenerado;
	
}
public static 
}
