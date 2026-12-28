package semana05x01;
import java.util.Scanner;

public class ejercicio10 {

    static long factorial(int m) {
        long f = 1;
        for (int i = 2; i <= m; i++) {
            f = f * i;
        }
        return f;
    }

    static long binomio(int m, int n) {
        return factorial(m) / (factorial(n) * factorial(m - n));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese m (maximo 20): ");
        int m = sc.nextInt();
        System.out.print("Ingrese n (n <= m): ");
        int n = sc.nextInt();

        if (m >= 0 && m <= 20 && n >= 0 && n <= m)
            System.out.println("Coeficiente = " + binomio(m, n));
        else
            System.out.println("Datos no validos");
    }
}

