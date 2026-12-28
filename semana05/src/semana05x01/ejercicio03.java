package semana05x01;
import java.util.Locale;
import java.util.Scanner;

public class ejercicio03 {

    static double redondeo(double cantidad, int decimales) {
        double factor = Math.pow(10, decimales);
        return Math.round(cantidad * factor) / factor;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        System.out.print("Ingrese la cantidad: ");
        double cantidad = sc.nextDouble();
        System.out.print("Ingrese los decimales: ");
        int decimales = sc.nextInt();

        System.out.println("Resultado: " + redondeo(cantidad, decimales));
    }
}

