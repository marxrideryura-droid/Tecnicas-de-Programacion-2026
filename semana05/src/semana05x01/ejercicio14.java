package semana05x01;
import java.util.Locale;
import java.util.Scanner;

public class ejercicio14 {

    static double areaTriangulo(double a, double b, double c) {
        double p = (a + b + c) / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        System.out.print("Lado a: ");
        double a = sc.nextDouble();
        System.out.print("Lado b: ");
        double b = sc.nextDouble();
        System.out.print("Lado c: ");
        double c = sc.nextDouble();

        if (a + b > c && a + c > b && b + c > a)
            System.out.println("Area = " + areaTriangulo(a, b, c));
        else
            System.out.println("Con esos lados no se forma un triangulo");
    }
}

