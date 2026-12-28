package semana04x02;
import java.util.Scanner;

public class ejercicio01x06 {
 
    static int contarNumeroDivisores(int n) {
        int contador = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) contador++;
        }
        return contador;
    }
 
    static boolean esPrimo(int n) {
        return n > 1 && contarNumeroDivisores(n) == 2;
    }
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("¿Número Inicial? ");
        int inicial = sc.nextInt();
        System.out.print("¿Número Final? ");
        int fin = sc.nextInt();
 
        if (inicial <= 0 || fin <= 0) {
            System.out.println("Los dos números deben ser positivos.");
        } else if (inicial > fin) {
            System.out.println("El número inicial debe ser menor o igual que el número final.");
        } else {
            int contador = 0;
            for (int i = inicial; i <= fin; i++) {
                if (esPrimo(i)) {
                    System.out.print(i + " ");
                    contador++;
                    if (contador % 15 == 0) System.out.println();
                }
            }
            System.out.println("\nNúmero de Primos: " + contador);
        }
    }
}

