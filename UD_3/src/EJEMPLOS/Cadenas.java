package EJEMPLOS;

public class Cadenas {
	public static void main(String[] args) {
		// Métodos de la clase "String"

		String cadena1 = "Natalia";
		String cadena2 = "Fernandez";

		System.out.println(cadena1.concat(cadena2));//De esta forma une 2 cadenas, o puede unir una cadena con otra palabra
		
		System.out.println(cadena1.length()); // Imprime el número de caracteres que tiene esa palabra/frase
		System.out.println(cadena1.indexOf('a'));// Busca la primera aparición ya sea de la posición (0,1,2,...) o de un
													// caracter en especial ('a')
		System.out.println(cadena1.lastIndexOf(0));// Busca la última aparición ya sea de la posición (0,1,2,...) o de
													// un
													// caracter en especial ('a')
		System.out.println(cadena1.charAt(0));// Devuelve el carácter que se encuentra en esa posición

		// Existe una gran diferencia entre indexOf() y charAt(). A Index le das un
		// carácter y te devuelve una posición, y a charAt le das una posición y te
		// devuelve un caracter

		// substring() tiene dos formas de usarse
		// -> Con un parámetro:
		System.out.println(cadena1.substring(2));// Esto dice que te devuelva la palabra/frase desde la posición 2 hacia
													// delante

		// ->Con dos parámetros:
		System.out.println(cadena1.substring(0, 2));// Esto te devuelve los acaracteres que se encuentren entre ambos
													// parámetros

		System.out.println(cadena1.toUpperCase());// Convierte todo a mayusculas
		System.out.println(cadena1.toLowerCase());// Convierte todo a minúsculas

		System.out.println(cadena1.equals(cadena2));// Compara ambas cadenas. Devuelve en booleano(true o false)
		System.out.println(cadena1.equalsIgnoreCase(cadena2));// Igual.Compara ambas cadenas ignorando mayusculas.
		System.out.println(cadena1.compareToIgnoreCase(cadena2));// Compara las 2 cadenas alfabeticamnete. SI es
																	// positivo cad2 va primera, si devuelve 0 ambas
																	// cadenas son iguales, si devuelve un numero
																	// negativo cadena 1 va primera.

		String numero = String.valueOf(5000);
		System.out.println(numero);// Con valueOf he pasado/convertido un número a String. En otro caso, en vez de
									// poner 5000 pongo dentro del parentesis cualquier variable int

		String cadena3 = " Nombre y Apellidos ";
		System.out.println(cadena3.trim());// Elimina los espacios que se encuentran al principio y al final
		System.out.println(cadena3.replaceAll(" ", ""));// En este caso si sustituye todos los espacio y los remplaza
														// por lo que te pida, en este caso yo he sustituido los
														// espacios por nada, es decir, he querido que recorte y elimine
														// esos espacios.

		System.out.println(cadena1.startsWith("Nat"));// Comprueba como empieza una cadena. En este caso estoy
														// comprobando si cadena1 empieza con "Nat", si es así devuelve
														// true, por lo contratrio devuelve false.
		System.out.println(cadena1.endsWith("lia"));// Exactamente igual que la anterior pero comprueba como termina.
													// Devuelve en booleano, lo que es muy bueno en caso de tener que
													// poner en un if para comprobar algo.

		System.out.println(cadena3.contains("Nombre"));// Comprueba si en tu texto(cadena3), contiene "Nombre". Devuelve
														// en booleano, ya que solo comprueba si existe o no.
		System.out.println(cadena3.contains("Natalia"));

		System.out.println(cadena3.replace("Nombre", "Natalia"));// Sustituye una palabra concreta por otra
		System.out.println(cadena1.replace("a", "1"));// Sin embargo replaceAll, puede sustituye un patron de cosas,
														// como todas las a por numeros o eliminar los espacios los
														// espacios

		String cadena4 = "natalia - Fernandez";

		int valor = cadena4.indexOf('-'); // Lo que se quiere conseguir de esta forma es dividir la palabra en dos desde
											// antes del guión y despues de el, quitandole los espacios de antes y
											// despues de la palabra/frase.
		System.out.println(cadena4.substring(0, valor).trim());
		System.out.println(cadena4.substring(valor + 1).trim());

		
	}
}
