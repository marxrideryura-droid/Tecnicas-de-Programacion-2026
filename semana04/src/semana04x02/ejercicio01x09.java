package semana04x02;
import java.util.Scanner;

public class ejercicio01x09 {
 
    static int calcularMaximoComunDivisor(int a, int b) {
        while (b != 0) {
            int resto = a % b;
            a = b;
            b = resto;
        }
        return a;
    }
 
    static int calcularMinimoComunMultiplo(int a, int b) {
        return a * b / calcularMaximoComunDivisor(a, b);
    }
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int continuar;
 
        do {
            System.out.print("¿Primer Número? ");
            int a = sc.nextInt();
            System.out.print("¿Segundo Número? ");
            int b = sc.nextInt();
 
            if (a > 0 && b > 0) {
                System.out.println("Máximo Común Divisor de " + a + " y " + b + ": "
                        + calcularMaximoComunDivisor(a, b));
                System.out.println("Mínimo Común Múltiplo de " + a + " y " + b + ": "
                        + calcularMinimoComunMultiplo(a, b));
            } else {
                System.out.println("Los dos números deben ser positivos.");
            }
 
            System.out.print("¿Desea procesar otro par de números (0 para salir)? ");
            continuar = sc.nextInt();
        } while (continuar > 0);
    }
}

