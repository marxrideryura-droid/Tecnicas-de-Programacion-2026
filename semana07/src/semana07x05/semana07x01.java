package semana07x05;
import java.util.ArrayList;
import java.util.Scanner;

public class semana07x01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> lista = new ArrayList<>();
        int opcion;

        do {
            System.out.println(" MENÚ DE OPCIONES");
            System.out.println("===================");
            System.out.println("1. Insertar elemento al inicio");
            System.out.println("2. Insertar elemento al final");
            System.out.println("3. Insertar elemento en una posición");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Elemento a insertar: ");
                    int x = sc.nextInt();
                    lista.add(x);
                    break;
                case 2:
                    System.out.println("Elemento a insertar: ");
                    int y = sc.nextInt();
                    lista.add(y);
                    break;
                case 3:
                    System.out.print("Elemento a insertar: ");
                    int z = sc.nextInt();
                    System.out.println("Posición (0 a " + lista.size() + "): ");
                    int pos = sc.nextInt();
                    if (pos >= 0 && pos <= lista.size()) {
                        lista.add(pos, z);
                    } else {
                        System.out.println("Posición no válida");
                    }
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        } while (opcion != 0);

        sc.close();
    }
}
