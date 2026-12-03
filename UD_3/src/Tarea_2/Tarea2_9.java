package Tarea_2;

public class Tarea2_9 {
public static void main(String[] args) {
	
	String palabra= "Alibí Alixar";
	
	int numero=5000;
	
	StringBuilder cadena=new StringBuilder(palabra);
	
	System.out.println(cadena);
	
	int longitudCad=cadena.length();
	
	System.out.println("Capacidad -> "+cadena.capacity());
	System.out.println("Longitud -> "+cadena.length());
	System.out.println("Cadena modificada-> "+cadena.replace(0,longitudCad, "Chicharrones de Chiclana"));
	System.out.println("Cadena modificada-> "+cadena.replace(0,longitudCad, "Hay "+numero+ " Chicharrones"));
	
	
}
}
