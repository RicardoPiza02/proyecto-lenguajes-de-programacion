import java.util.Scanner;

public class numerosPrimos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("¿Cuántos números primos desea encontrar?: ");
        int n = sc.nextInt();

        int encontrados = 0;
        int numeroActual = 2;

        System.out.print("Resultado: ");
        while (encontrados < n) {
            if (esPrimo(numeroActual)) {
                System.out.print(numeroActual + " ");
                encontrados++;
            }
            numeroActual++;
        }
    }

    // Función pura/estática para determinar si un número es primo
    public static boolean esPrimo(int num) {
        if (num < 2) return false;
        // Solo verificamos hasta la raíz cuadrada para optimizar
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }
}