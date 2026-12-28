package semana07x01;
import java.util.Scanner;
public class actividad02x05 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("(0) Salir del programa.");
            System.out.println("(1) Convertir todos los caracteres de una frase a letras mayúsculas.");
            System.out.println("(2) Convertir todos los caracteres de una frase a letras minúsculas.");
            System.out.print("¿Opción? ");
            opcion = Integer.parseInt(sc.nextLine());

            if (opcion == 1 || opcion == 2) {
                System.out.print("¿Frase? ");
                String frase = sc.nextLine();
                while (frase.length() > 60) {
                    System.out.println("La frase debe tener 60 caracteres como máximo.");
                    System.out.print("¿Frase? ");
                    frase = sc.nextLine();
                }

                if (opcion == 1) {
                    System.out.println("Frase en Mayúsculas: " + frase.toUpperCase());
                } else {
                    System.out.println("Frase en Minúsculas: " + frase.toLowerCase());
                }
            } else if (opcion != 0) {
                System.out.println("La opción de menú debe estar comprendida entre 0 y 2.");
            }
        } while (opcion != 0);
    }
}

