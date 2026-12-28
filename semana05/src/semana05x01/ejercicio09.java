package semana05x01;
import java.util.Scanner;

public class ejercicio09 {

    static void cambiarBase(int n, int b) {
        String digitos = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String resultado = "";
        int resto = n;

        if (resto == 0)
            resultado = "0";
        while (resto > 0) {
            resultado = digitos.charAt(resto % b) + resultado;
            resto = resto / b;
        }
        System.out.println(n + " en base " + b + " = " + resultado);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese n (positivo): ");
        int n = sc.nextInt();
        System.out.print("Ingrese la base b (2 a 36): ");
        int b = sc.nextInt();

        if (n >= 0 && b >= 2 && b <= 36)
            cambiarBase(n, b);
        else
            System.out.println("Datos no validos");
    }
}

