package semana08x03;
import java.util.*;

public class colaxbanco {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> cola = new ArrayList<>();   
        double total = 0;
        int op;
        do {
            System.out.print("\n1.Llega  2.Atender  3.Mostrar cola  0.Salir: ");
            op = sc.nextInt();
            if (op == 1) {
                System.out.print("Nombre y monto (ej: Juan 100): ");
                cola.add(sc.next() + " " + sc.nextDouble());         
            } else if (op == 2) {
                if (cola.isEmpty()) System.out.println("No hay nadie en la cola.");
                else {
                    String p = cola.remove(0);                       
                    total += Double.parseDouble(p.split(" ")[1]);
                    System.out.println("Atendido: " + p + " | Total atendido: " + total);
                }
            } else if (op == 3) System.out.println("Cola: " + cola);
        } while (op != 0);
    }
}