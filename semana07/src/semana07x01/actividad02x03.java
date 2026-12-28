package semana07x01;
import java.util.Scanner;
public class actividad02x03{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Frase? ");
        String frase = sc.nextLine();
        while (frase.length() > 60) {
            System.out.println("La frase debe tener 60 caracteres como máximo.");
            System.out.print("¿Frase? ");
            frase = sc.nextLine();
        }

        String vocales = "";
        String consonantes = "";
        for (int i = 0; i < frase.length(); i++) {
            char c = frase.charAt(i);
            if ("AEIOUaeiou".indexOf(c) >= 0) {
                vocales = vocales + c;
            } else if ("BCDFGHJKLMNÑPQRSTVWXYZbcdfghjklmnñpqrstvwxyz".indexOf(c) >= 0) {
                consonantes = consonantes + c;
            }
        }

        System.out.println("La frase tiene " + vocales.length() + " letras vocales.");
        System.out.println("Letras Vocales: " + vocales);
        System.out.println("La frase tiene " + consonantes.length() + " letras consonantes.");
        System.out.println("Letras Consonantes: " + consonantes);
    }
}

