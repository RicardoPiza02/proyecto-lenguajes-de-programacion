public class numerosPrimos {
    private boolean esPrimo(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public void mostrarPrimos(int limite) {
        int encontrados = 0, actual = 2;
        while (encontrados < limite) {
            if (esPrimo(actual)) {
                System.out.print(actual + " ");
                encontrados++;
            }
            actual++;
        }
    }

    public static void main(String[] args) {
        new numerosPrimos().mostrarPrimos(10);
    }
} 