package semana07x01;
import java.util.Scanner;

public class actividad02x06 {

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

        for (int i = 1; i <= frase.length(); i++) {
            System.out.println(frase.substring(0, i));
        }
    }
}

