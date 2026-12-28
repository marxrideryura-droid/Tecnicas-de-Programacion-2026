package semana07x01;
import java.util.Scanner;
public class actividad02x07 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Frase? ");
        String frase = sc.nextLine();
        while (frase.length() < 10 || frase.length() > 40) {
            System.out.println("La frase debe tener 10 caracteres como mínimo.");
            System.out.println("La frase debe tener 40 caracteres como máximo.");
            System.out.print("¿Frase? ");
            frase = sc.nextLine();
        }

        int n = frase.length();

        System.out.println("Rotaciones hacia la derecha:");
        String actual = frase;
        for (int i = 0; i < n; i++) {
            System.out.println(actual);
            actual = actual.charAt(n - 1) + actual.substring(0, n - 1);
        }

        System.out.println("Rotaciones hacia la izquierda:");
        actual = frase;
        for (int i = 0; i < n; i++) {
            System.out.println(actual);
            actual = actual.substring(1) + actual.charAt(0);
        }
    }
}

