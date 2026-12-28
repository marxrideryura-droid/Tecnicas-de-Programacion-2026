package semana09x02;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
public class examen02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue<String> cola = new LinkedList<>();
        int op;
        do {
            System.out.println("1. estudiante");
            System.out.println("2. Atender");
            System.out.println("3. Ver cola");
            System.out.println("4. Salir");
            System.out.println("Opción: ");
            op = Integer.parseInt(sc.nextLine());
            if (op == 1) {
                System.out.print("Nombre: ");
                cola.add(sc.nextLine());
            } else if (op == 2) {
                if (cola.isEmpty()) {
                    System.out.println("No hay estudiantes.");
                } else {
                    System.out.println("Atendiendo a " + cola.poll());
                    System.out.println("Recibe: entrada, segundo, postre y agua");
                }
            } else if (op == 3) {
                if (cola.isEmpty()) System.out.println("Cola vacía.");
                else System.out.println("En cola: " + cola);
            }
        } while (op != 0);
    }
}