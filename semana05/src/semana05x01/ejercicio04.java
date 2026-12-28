package semana05x01;
import java.util.Locale;
import java.util.Scanner;
public class ejercicio04 {

    static double areaCirculo(double radio) {
        return Math.PI * radio * radio;
    }
    static double areaCuadrado(double lado) {
        return lado * lado;
    }
    static double areaRectangulo(double base, double altura) {
        return base * altura;
    }
    static double areaTriangulo(double base, double altura) {
        return base * altura / 2;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        System.out.println("1. Circulo");
        System.out.println("2. Cuadrado");
        System.out.println("3. Rectangulo");
        System.out.println("4. Triangulo");
        System.out.print("Elija la figura: ");
        int figura = sc.nextInt();
        if (figura == 1) {
            System.out.print("Radio: ");
            double r = sc.nextDouble();
            System.out.println("Area = " + areaCirculo(r));
        } else if (figura == 2) {
            System.out.print("Lado: ");
            double l = sc.nextDouble();
            System.out.println("Area = " + areaCuadrado(l));
        } else if (figura == 3) {
            System.out.print("Base: ");
            double b = sc.nextDouble();
            System.out.print("Altura: ");
            double h = sc.nextDouble();
            System.out.println("Area = " + areaRectangulo(b, h));
        } else if (figura == 4) {
            System.out.print("Base: ");
            double b = sc.nextDouble();
            System.out.print("Altura: ");
            double h = sc.nextDouble();
            System.out.println("Area = " + areaTriangulo(b, h));
        } else {
            System.out.println("Figura no valida");
        }
    }
}

