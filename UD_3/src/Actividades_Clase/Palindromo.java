package Actividades_Clase;

public class Palindromo {
	public static void main(String[] args) {
		String original = "Dabale arroz a la zorra el Abad";
		String sinEspacios = original.replace(" ", "");

		System.out.println("Frase original -> " + original);
		System.out.println("Frase sinEspacios -> " + sinEspacios);
		String textoreves = textoAlreves(sinEspacios);

	}

	private static String textoAlreves(String sinEspacios) {
		String textoreves = "";
		for (int i = sinEspacios.length() - 1; i >= 0; i--) {

			textoreves = textoreves + sinEspacios.charAt(i);

		}
		return textoreves;
	}

	public static boolean esPalindromo(String texto,String reves) {

		if(texto.equals(reves)) {
			return true;
		}
		return false;
	}
}

//class noValidaException extends Exception{
//public noValidaException (String mensaje) {
//	super(mensaje);
//}