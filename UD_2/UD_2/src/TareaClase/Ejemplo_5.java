package TareaClase;

public class Ejemplo_5 {
public static void main(String[] args) {
	
	int c;
	int a=1;
	int b=0;
	
	try {
		c=a/b;
	}catch(ArithmeticException e) {//La captura de Exteption(generica) siempre
		System.out.println("Primer catch");
	}finally {
		System.out.println("Acciones para finalzar el programa de forma ordenada");
	}

	System.out.println("¿Llega aquí?");
}
}
