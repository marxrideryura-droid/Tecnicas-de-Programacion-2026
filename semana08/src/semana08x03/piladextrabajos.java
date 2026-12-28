package semana08x03;
import java.util.*;

public class pilaxcola
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> pila = new ArrayList<>();   // cada elemento: "Pedro 12"
        int suma = 0, revisados = 0, op;
        do {
            System.out.print("\n1.Entregar  2.Revisar  3.Mostrar pila  0.Salir: ");
            op = sc.nextInt();
            if (op == 1) {
                System.out.print("Estudiante y nota (ej: Pedro 12): ");
                pila.add(sc.next() + " " + sc.nextInt());                 // apilar: entra por arriba
            } else if (op == 2) {
                if (pila.isEmpty()) System.out.println("No hay trabajos.");
                else {
                    String e = pila.remove(pila.size() - 1);              // desapilar: sale el ultimo
                    suma += Integer.parseInt(e.split(" ")[1]);
                    revisados++;
                    System.out.println("Revisado: " + e + " | Promedio: " + (double) suma / revisados);
                }
            } else if (op == 3) {
                for (int i = pila.size() - 1; i >= 0; i--) System.out.println("| " + pila.get(i) + " |");
            }
        } while (op != 0);
    }
}