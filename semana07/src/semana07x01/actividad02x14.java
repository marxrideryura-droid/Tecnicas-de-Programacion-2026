package semana07x01;
import java.util.Scanner;
public class actividad02x14{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String frase;
        boolean hayMinusculas;

        do {
            System.out.print("¿Frase? ");
            frase = sc.nextLine();
            hayMinusculas = false;
            for (int i = 0; i < frase.length(); i++) {
                if ("abcdefghijklmnñopqrstuvwxyz".indexOf(frase.charAt(i)) >= 0) {
                    hayMinusculas = true;
                }
            }
            if (hayMinusculas) {
                System.out.println("La frase no debe contener ninguna letra minúscula.");
            }
        } while (hayMinusculas);

        String alfabeto = "ABCDEFGHIJKLMNÑOPQRSTUVWXYZ";
        int distintas = 0;
        String detalle = "";

        for (int i = 0; i < alfabeto.length(); i++) {
            char letra = alfabeto.charAt(i);
            int veces = 0;
            for (int j = 0; j < frase.length() - 1; j++) {
                if (frase.charAt(j) == letra && frase.charAt(j + 1) == letra) {
                    veces++;
                }
            }
            if (veces == 1) {
                distintas++;
                detalle = detalle + "La letra doble " + letra + letra + " aparece 1 vez.\n";
            } else if (veces > 1) {
                distintas++;
                detalle = detalle + "La letra doble " + letra + letra + " aparece " + veces + " veces.\n";
            }
        }

        System.out.println("La frase tiene " + distintas + " letras dobles distintas:");
        System.out.print(detalle);
    }
}

