package semana07x01;
import java.util.Scanner;
public class actividad02x10 {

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

        String texto = frase.trim();
        int palabras = 0;
        if (texto.length() > 0) {
            palabras = 1;
            
            for (int i = 0; i < texto.length() - 1; i++) {
                if (texto.charAt(i) == ' ' && texto.charAt(i + 1) != ' ') {
                    palabras++;
                }
            }
        }

        System.out.println("La frase tiene " + palabras + " palabras.");
    }
}

