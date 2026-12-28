package semana05x01;
import java.util.Locale;
import java.util.Scanner;

public class ejercicio07 {

    static void polarARectangular(double r, double gradosTheta) {
        double radianes = Math.toRadians(gradosTheta);
        double x = r * Math.cos(radianes);
        double y = r * Math.sin(radianes);
        System.out.println("x = " + x);
        System.out.println("y = " + y);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        System.out.print("Ingrese r: ");
        double r = sc.nextDouble();
        System.out.print("Ingrese theta (en grados): ");
        double theta = sc.nextDouble();

        polarARectangular(r, theta);
    }
}


