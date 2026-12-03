package TareaClase;

public class Ejemplo_4 {
public static void main(String[] args) {
	int c;
	int a=1;
	int b=0;
	
	try {
		//Genera una ArithmrticException:
		//c=a/b;
		
		//Genera una NullPointerException:
		String nombre=null;
		System.out.println(nombre.length());
	}catch(ArithmeticException e) {//La captura de Exteption(generica) siempre
		System.out.println("Primera "+e.getMessage());
	}catch(Exception e) {
		System.out.println("Segunda "+e.getMessage());
	}
}
}
