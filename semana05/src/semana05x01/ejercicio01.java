package semana05x01;
import java.util.Scanner;
public class ejercicio01 {

    static boolean digito(char c) {
        return c >= '0' && c <= '9';
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un caracter: ");
        char c = sc.next().charAt(0);

        if (digito(c))
            System.out.println("Es un digito");
        else
            System.out.println("No es un digito");
    }
}

