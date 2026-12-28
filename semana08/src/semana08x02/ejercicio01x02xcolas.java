package semana08x02;
import java.util.Random;
import java.util.Scanner;

public class ejercicio01x02xcolas {

    static ColaCircular colaDeNegativos(ColaCircular original) {
        ColaCircular negativos = new ColaCircular(100);
        int n = original.tamano();
        for (int i = 0; i < n; i++) {
            int x = original.desencolar();
            if (x < 0) negativos.encolar(x);
            original.encolar(x);               
        }
        return negativos;
    }

    public static void main(String[] args) {
        Random rnd = new Random();
        ColaCircular cola = new ColaCircular(100);
        for (int i = 0; i < 100; i++) {
            cola.encolar(rnd.nextInt(51) - 25);   
        }
        System.out.println("Cola original:\n" + cola);

        Scanner sc = new Scanner(System.in);
        System.out.print("\nDesea formar otra cola con los negativos? (s/n): ");
        if (sc.nextLine().equalsIgnoreCase("s")) {
            ColaCircular negativos = colaDeNegativos(cola);
            System.out.println("Cola de negativos (" + negativos.tamano() + " elementos):\n" + negativos);
        }
    }
}