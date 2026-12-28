package semana04x02;
import java.util.Scanner;

public class ejercicio01x05{
 
    static int contarNumeroDivisores(int n) {
        int contador = 0;
        System.out.println("Divisores del número " + n + ":");
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                System.out.print(i + " ");
                contador++;
            }
        }
        System.out.println();
        return contador;
    }
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("¿Número (0 para salir)? ");
        int n = sc.nextInt();
 
        while (n > 0) {
            int total = contarNumeroDivisores(n);
            System.out.println("El número " + n + " tiene " + total + " divisores.");
            System.out.print("¿Número (0 para salir)? ");
            n = sc.nextInt();
        }
    }
}

