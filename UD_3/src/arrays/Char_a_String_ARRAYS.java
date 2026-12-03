package arrays;

public class Char_a_String_ARRAYS {

	public static void main(String[] args) {
		char[] letras= {'H','o','l', 'a'};
		letras[0]='i';//Esta cambiando el char en la posición 3 a 'i'
		
		String palabra=new String(letras);//Esta pasando el array de caracteres a un string
		
		System.out.println(palabra);// Imprime "Holi" por que previamente cambiamos el caracter 'a' por una 'i'
		
	}
	
}
