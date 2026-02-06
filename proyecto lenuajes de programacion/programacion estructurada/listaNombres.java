import java.util.Scanner;
import java.util.Arrays;

public class listaNombres {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nombres = new String[100]; // Tamaño fijo como en C
        int contador = 0;

        // Entrada de datos
        while (true) {
            System.out.print("Ingrese un nombre (o vacío para terminar): ");
            String nombre = sc.nextLine().trim();

            if (nombre.isEmpty()) break;

            if (existeNombre(nombres, contador, nombre)) {
                System.out.println("Error: El nombre ya existe.");
            } else {
                nombres[contador] = nombre;
                contador++;
            }
        }

        // Proceso: Ordenamiento (Burbuja manual)
        ordenarNombres(nombres, contador);

        // Salida
        System.out.println("\nLista ordenada:");
        for (int i = 0; i < contador; i++) {
            System.out.println("- " + nombres[i]);
        }
    }

    // "Procedimiento" estático para verificar duplicados
    public static boolean existeNombre(String[] arr, int tam, String buscado) {
        for (int i = 0; i < tam; i++) {
            if (arr[i].equalsIgnoreCase(buscado)) return true;
        }
        return false;
    }

    // "Procedimiento" estático para ordenar (estilo algorítmico puro)
    public static void ordenarNombres(String[] arr, int tam) {
        for (int i = 0; i < tam - 1; i++) {
            for (int j = i + 1; j < tam; j++) {
                if (arr[i].compareToIgnoreCase(arr[j]) > 0) {
                    String temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
    }
}