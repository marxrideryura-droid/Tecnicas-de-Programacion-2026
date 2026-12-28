package semana04x02;
import java.util.Scanner;

public class ejercicio01x01 { 
    static int obtenerMinimo(int a, int b, int c) {
        int min = a;
        if (b < min) min = b;
        if (c < min) min = c;
        return min;
    }
 
    static int obtenerMaximo(int a, int b, int c) {
        int max = a;
        if (b > max) max = b;
        if (c > max) max = c;
        return max;
    }
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("¿Número Entero A? ");
        int a = sc.nextInt();
        System.out.print("¿Número Entero B? ");
        int b = sc.nextInt();
        System.out.print("¿Número Entero C? ");
        int c = sc.nextInt();
 
        System.out.println("Mínimo: " + obtenerMinimo(a, b, c));
        System.out.println("Máximo: " + obtenerMaximo(a, b, c));
    }
}

