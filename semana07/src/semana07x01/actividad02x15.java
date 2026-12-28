package semana07x01;
import java.util.Scanner;
public class actividad02x15 {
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

        String vocales = "AEIOU";
        int[] veces = new int[5];
        int maximo = 0;

        for (int v = 0; v < 5; v++) {
            for (int i = 0; i < frase.length(); i++) {
                if (frase.charAt(i) == vocales.charAt(v)) {
                    veces[v]++;
                }
            }
            if (veces[v] > maximo) {
                maximo = veces[v];
            }
        }

        String masFrecuentes = "";
        for (int v = 0; v < 5; v++) {
            if (veces[v] == maximo && maximo > 0) {
                masFrecuentes = masFrecuentes + vocales.charAt(v) + " ";
            }
        }

        System.out.println("Letras Vocales con más Apariciones: " + masFrecuentes.trim());
        System.out.println("Número de Apariciones: " + maximo);
    }
}

