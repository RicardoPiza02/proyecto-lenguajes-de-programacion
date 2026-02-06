import java.util.*;

public class listaNombres {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Set<String> nombresSet = new HashSet<>();

        while (true) {
            System.out.print("Ingrese nombre: ");
            String nombre = sc.nextLine().trim();
            if (nombre.isEmpty()) break;
            
            if (!nombresSet.add(nombre)) {
                System.out.println("El nombre ya existe.");
            }
        }

        List<String> listaOrdenada = new ArrayList<>(nombresSet);
        Collections.sort(listaOrdenada);
        System.out.println("Lista: " + listaOrdenada);
    }
}