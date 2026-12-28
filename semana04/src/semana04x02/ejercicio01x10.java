package semana04x02;
import java.util.Locale;
import java.util.Scanner;
 
public class ejercicio01x10{
 
    static double calcularCargoPorEstacionar(double horas) {
        double cargo = 2.00;
        if (horas > 3) {
            double extra = horas - 3;
            int horasExtra = (int) Math.ceil(extra);
            cargo = cargo + horasExtra * 0.50;
        }
        if (cargo > 10.00) cargo = 10.00;
        return cargo;
    }
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US); //
 
        System.out.print("¿Número de Conductores? ");
        int n = sc.nextInt();
 
        for (int i = 1; i <= n; i++) {
            System.out.println("CONDUCTOR " + i + ":");
            System.out.print("¿Tiempo en Horas? ");
            double horas = sc.nextDouble();
 
            if (horas >= 0 && horas <= 24) {
                System.out.printf("Cargo por Estacionar: %.2f euros%n", calcularCargoPorEstacionar(horas));
            } else {
                System.out.println("El tiempo debe estar comprendido entre 0 y 24 horas.");
            }
        }
    }
}


