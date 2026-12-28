package semana07x01;
import java.util.Arrays;
import java.util.Scanner;
public class actividad02x16{
    static Scanner sc = new Scanner(System.in);

    static String leerPalabra(String mensaje) {
        String palabra;
        boolean valida;
        do {
            System.out.print(mensaje);
            palabra = sc.nextLine();
            valida = palabra.length() > 0;
            for (int i = 0; i < palabra.length(); i++) {
                if ("ABCDEFGHIJKLMNÑOPQRSTUVWXYZ".indexOf(palabra.charAt(i)) < 0) {
                    valida = false;
                }
            }
            if (!valida) {
                if (palabra.contains(" ")) {
                    System.out.println("La palabra no debe contener ningún espacio en blanco.");
                }
                System.out.println("La palabra debe contener todo letras mayúsculas.");
            }
        } while (!valida);
        return palabra;
    }

    public static void main(String[] args) {
        String palabra1 = leerPalabra("¿Palabra 1? ");
        String palabra2 = leerPalabra("¿Palabra 2? ");

        char[] letras1 = palabra1.toCharArray();
        char[] letras2 = palabra2.toCharArray();
        Arrays.sort(letras1);
        Arrays.sort(letras2);

        if (Arrays.equals(letras1, letras2)) {
            System.out.println("Las palabras " + palabra1 + " y " + palabra2 + " son anagramas.");
        } else {
            System.out.println("Las palabras " + palabra1 + " y " + palabra2 + " no son anagramas.");
        }
    }
}

