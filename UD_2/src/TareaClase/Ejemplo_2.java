package TareaClase;

public class Ejemplo_2 {
public static void main(String[] args) {
	int c;
	int a=1;
	int b=0;
	
	try {
		c=a/b;
	}catch(ArithmeticException e) {//La captura de Exteption(generica) siempre
		System.out.println("Primer catch");
	}catch(Exception e) {
		System.out.println("No se puede dividir por cero");
	}

	System.out.println("¿Llega aquí?");
}
}
