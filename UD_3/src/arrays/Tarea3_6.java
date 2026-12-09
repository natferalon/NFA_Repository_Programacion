package arrays;

import java.util.Arrays;

public class Tarea3_6 {

    // Devuelve una tabla nueva con los elementos de t sin repetidos
    static int[] sinRepetidos(int t[]) {
        int[] resultado = new int[0]; // empezamos con una tabla vacía

        for (int i = 0; i < t.length; i++) {
            // ¿Está ya t[i] en resultado?
            boolean repetido = false;
            for (int j = 0; j < resultado.length; j++) {
                if (resultado[j] == t[i]) {
                    repetido = true;
                }
            }

            // Si no está, ampliamos la tabla en 1 y lo añadimos al final
            if (!repetido) {
                resultado = Arrays.copyOf(resultado, resultado.length + 1);
                resultado[resultado.length - 1] = t[i];
            }
        }

        return resultado;
    }

    public static void main(String[] args) {
        int[] datos = {5, 3, 5, 8, 3, 1, 5};

        System.out.println("Original:      " + Arrays.toString(datos));
        System.out.println("Sin repetidos: " + Arrays.toString(sinRepetidos(datos)));
    }
}