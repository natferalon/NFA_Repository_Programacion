package arrays;

import java.util.Arrays;

public class Tarea3_6 {

	static int[] sinRepetidos(int tabla[]) {// El metodo devuelve una tabla nueva con los elementos de tabla sin
											// repetidos
		int[] resultado = new int[0]; // empiezo con una tabla vacía

		for (int i = 0; i < tabla.length; i++) {
										// Comprueba si es stá ya tabla[i] en resultado
			boolean repetido = false;
			for (int j = 0; j < resultado.length; j++) {
				if (resultado[j] == tabla[i]) {
					repetido = true;
				}
			}
			
			if (!repetido) {// Si no está, ampliamos la tabla en 1 y lo añadimos al final
				resultado = Arrays.copyOf(resultado, resultado.length + 1);
				resultado[resultado.length - 1] = tabla[i];
			}
		}

		return resultado;
	}

	public static void main(String[] args) {
		int[] datos = { 5, 3, 5, 8, 3, 1, 5 };

		System.out.println("Original:      " + Arrays.toString(datos));
		System.out.println("Sin repetidos: " + Arrays.toString(sinRepetidos(datos)));
	}
}