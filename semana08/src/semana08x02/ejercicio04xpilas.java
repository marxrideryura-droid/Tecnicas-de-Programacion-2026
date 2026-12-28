package semana08x02;
import java.util.Scanner;
import java.util.Stack;

public class ejercicio04xpilas {
    static final int N = 5;
    static boolean eliminar(Stack<Integer> pila, int j) {
        Stack<Integer> aux = new Stack<>();
        boolean encontrado = false;
        while (!pila.isEmpty() && !encontrado) {
            int dato = pila.pop();
            if (dato == j) encontrado = true;
            else aux.push(dato);
        }
        while (!aux.isEmpty()) pila.push(aux.pop());
        return encontrado;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer>[] pilas = new Stack[N + 1];
        for (int k = 1; k <= N; k++) pilas[k] = new Stack<>();

        System.out.println("Ingrese pares (i j). Termine con i = 0");
        while (true) {
            System.out.print("i: ");
            int i = sc.nextInt();
            if (i == 0) break;
            if (Math.abs(i) > N) {
                System.out.println("  i fuera de rango (1 a " + N + ")");
                continue;
            }
            System.out.print("j: ");
            int j = sc.nextInt();

            if (i > 0) {
                pilas[i].push(j);
            } else if (!eliminar(pilas[-i], j)) {
                System.out.println("  El elemento " + j + " no esta en la pila P" + (-i));
            }
        }

        System.out.println("\nContenido de las pilas (base -> cima):");
        for (int k = 1; k <= N; k++) System.out.println("P" + k + ": " + pilas[k]);
    }
}

