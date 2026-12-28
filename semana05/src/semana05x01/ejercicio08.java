package semana05x01;
import java.util.Scanner;

public class ejercicio08 {

    static void factoresPrimos(int n) {
        System.out.print("Factores primos: ");
        int divisor = 2;
        while (n > 1) {
            while (n % divisor == 0) {
                System.out.print(divisor + " ");
                n = n / divisor;
            }
            divisor++;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un entero positivo: ");
        int n = sc.nextInt();

        if (n > 0)
            factoresPrimos(n);
        else
            System.out.println("Debe ser positivo");
    }
}

