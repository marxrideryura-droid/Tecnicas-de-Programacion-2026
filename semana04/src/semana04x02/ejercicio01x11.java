package semana04x02;
import java.util.Scanner;

public class ejercicio01x11 {
    public static double calcularSueldoBruto(int categoria, double horasNormales, double horasExtras) {
        double tarifaNormal = 0;
        double tarifaExtra = 0;

        if (categoria == 1) {
            tarifaNormal = 39.95;
            tarifaExtra = 49.95;
        } else if (categoria == 2) {
            tarifaNormal = 29.95;
            tarifaExtra = 39.95;
        } else if (categoria == 3) {
            tarifaNormal = 19.95;
            tarifaExtra = 29.95;
        }

        return (horasNormales * tarifaNormal) + (horasExtras * tarifaExtra);
    }
    public static double calcularSueldoNeto(int categoria, double sueldoBruto) {
        double retencion = 0;

        if (categoria == 1) {
            retencion = 0.16;
        } else if (categoria == 2) {
            retencion = 0.14;
        } else if (categoria == 3) {
            retencion = 0.12;
        }

        return sueldoBruto * (1 - retencion);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Número de Empleados? ");
        int numEmpleados = sc.nextInt();

        for (int i = 1; i <= numEmpleados; i++) {
            System.out.println("EMPLEADO " + i + ":");
            System.out.print("¿Categoría? ");
            int cat = sc.nextInt();
            System.out.print("¿Horas Normales? ");
            double hNormales = sc.nextDouble();
            System.out.print("¿Horas Extraordinarias? ");
            double hExtras = sc.nextDouble();

            boolean catValida = (cat >= 1 && cat <= 3);
            boolean horasValidas = (hNormales >= 0 && hExtras >= 0);

            if (catValida && horasValidas) {
                double bruto = calcularSueldoBruto(cat, hNormales, hExtras);
                double neto = calcularSueldoNeto(cat, bruto);

                System.out.printf("Sueldo Bruto: %.2f euros\n", bruto);
                System.out.printf("Sueldo Neto: %.2f euros\n", neto);
            } else {
                System.out.println("Algún dato del empleado no es válido:");
                if (!catValida) {
                    System.out.println("La categoría debe estar comprendida entre 1 y 3.");
                }
                if (hNormales < 0) {
                    System.out.println("Las horas normales deben ser positivas.");
                }
                if (hExtras < 0) {
                    System.out.println("Las horas extraordinarias deben ser positivas.");
                }
            }
        }

        sc.close();
    }
}

