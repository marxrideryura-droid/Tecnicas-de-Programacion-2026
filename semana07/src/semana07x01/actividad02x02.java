package semana07x01;
import java.util.Scanner;
public class actividad02x02{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Frase? ");
        String frase = sc.nextLine();
        while (frase.length() > 60) {
            System.out.println("La frase debe tener 60 caracteres como máximo.");
            System.out.print("¿Frase? ");
            frase = sc.nextLine();
        }

        String signos = "";
        for (int i = 0; i < frase.length(); i++) {
            char c = frase.charAt(i);
            if (".,;:-'\"()[]{}¿?¡!".indexOf(c) >= 0) {
                signos = signos + c;
            }
        }

        System.out.println("La frase tiene " + signos.length() + " signos de puntuación.");
        System.out.println("Signos de Puntuación: " + signos);
    }
}

