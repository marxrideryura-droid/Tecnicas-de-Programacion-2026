package semana05x01;
import java.util.Locale;
import java.util.Scanner;

public class ejercicio11 {

    static double potencia(double base, int exponente) {
        double resultado = 1;
        for (int i = 1; i <= exponente; i++) {
            resultado = resultado * base;
        }
        return resultado;
    }

    static double funcion(double x) {
        return potencia(2 * potencia(x, 4) - 3, 6);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        System.out.print("Ingrese x: ");
        double x = sc.nextDouble();

        System.out.println("f(x) = " + funcion(x));
    }
}

