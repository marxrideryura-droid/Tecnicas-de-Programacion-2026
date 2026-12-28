package semana07x01;
import java.util.Scanner;
public class actividad02x12 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Frase? ");
        String frase = sc.nextLine();
        while (frase.length() < 10 || frase.length() > 60) {
            System.out.println("La frase debe tener 10 caracteres como mínimo.");
            System.out.println("La frase debe tener 60 caracteres como máximo.");
            System.out.print("¿Frase? ");
            frase = sc.nextLine();
        }

        String[] palabras = frase.split(" ");
        String invertida = "";
        for (int i = palabras.length - 1; i >= 0; i--) {
            invertida = invertida + palabras[i];
            if (i > 0) {
                invertida = invertida + " ";
            }
        }

        System.out.println("Frase Invertida: " + invertida);
    }
}
