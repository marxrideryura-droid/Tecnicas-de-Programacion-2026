package semana05x01;
import java.util.Locale;
import java.util.Scanner;

public class ejercicio13 {

    static double potencia(double base, int exponente) {
        if (exponente < 0)
            return 1 / potencia(base, -exponente);
        double resultado = 1;
        for (int i = 1; i <= exponente; i++) {
            resultado = resultado * base;
        }
        return resultado;
    }

    static double funcion(double x, int n) {
        if (x >= 0)
            return x + potencia(x, n) / n - potencia(x, n + 2) / (n + 2);
        else
            return potencia(x, n + 1) / (n + 1) - potencia(x, n - 1) / (n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        System.out.print("Ingrese x: ");
        double x = sc.nextDouble();
        System.out.print("Ingrese n (entero positivo): ");
        int n = sc.nextInt();

        if (n <= 0 || (x < 0 && n == 1))
            System.out.println("Valor de n no valido (division entre 0)");
        else
            System.out.println("Resultado = " + funcion(x, n));
    }
}

