package arrays;

public class String_a_char_ARRAYS {

	public static void main(String[] args) {
		String saludo= "Hola";
		char[] caracteres = saludo.toCharArray();
		
		for (int i=0; i<caracteres.length; i++) {
			System.out.println(caracteres[i]);
		}
		
		System.out.println();
		
		//Alternativa
		
		for(char c:caracteres) {
			System.out.println(c);
		}
		
	}
	
}
