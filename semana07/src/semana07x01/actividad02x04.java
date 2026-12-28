package semana07x01;
import java.util.Scanner;
public class actividad02x04{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Frase? ");
        String frase = sc.nextLine();
        while (frase.length() > 60) {
            System.out.println("La frase debe tener 60 caracteres como máximo.");
            System.out.print("¿Frase? ");
            frase = sc.nextLine();
        }

        String pares = "";
        String impares = "";
        for (int i = 0; i < frase.length(); i++) {
            if (i % 2 == 0) {
                pares = pares + frase.charAt(i);
            } else {
                impares = impares + frase.charAt(i);
            }
        }

        System.out.println("Los caracteres de posiciones pares de la frase son:");
        System.out.println(pares);
        System.out.println("Los caracteres de posiciones impares de la frase son:");
        System.out.println(impares);
    }
}

