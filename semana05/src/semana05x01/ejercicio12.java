package semana05x01;
import java.util.Locale;
import java.util.Scanner;

public class ejercicio12 {

    static double potencia(double base, int exponente) {
        double resultado = 1;
        for (int i = 1; i <= exponente; i++) {
            resultado = resultado * base;
        }
        return resultado;
    }

    static double funcion(double x) {
        double denominador = potencia(x, 5) * (Math.exp(1.435) / x - 1);
        return 1 / denominador;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        System.out.print("Ingrese x (distinto de 0): ");
        double x = sc.nextDouble();

        if (x == 0)
            System.out.println("x no puede ser 0");
        else
            System.out.println("f(x) = " + funcion(x));
    }
}

