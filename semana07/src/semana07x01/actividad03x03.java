package semana07x01;
import java.util.Scanner;

public class actividad03x03 {
    static boolean tieneFormatoValido(String codigo) {
        return codigo.matches("[BCDFGHJKLMNPQRSTVWXYZ]{6}-[0-9]{4}");
    }

    static boolean tieneContenidoValido(String codigo) {
        String letras = codigo.substring(0, 6);
        boolean empiezaBien = letras.startsWith("ZRG") || letras.startsWith("HSC") || letras.startsWith("TRL");
        boolean terminaBien = letras.endsWith("PQ") || letras.endsWith("MD") || letras.endsWith("GR");

        int suma = 0;
        for (int i = 7; i < 11; i++) {
            suma = suma + (codigo.charAt(i) - '0');
        }
        return empiezaBien && terminaBien && suma >= 20;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int validos = 0;
        int invalidos = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.print("¿Código de Caracteres " + i + "? ");
            String codigo = sc.nextLine();

            if (!tieneFormatoValido(codigo)) {
                System.out.println("El formato del Código de Caracteres no es válido.");
                invalidos++;
            } else if (!tieneContenidoValido(codigo)) {
                System.out.println("El contenido del Código de Caracteres no es válido.");
                invalidos++;
            } else {
                System.out.println("El Código de Caracteres es válido.");
                validos++;
            }
        }

        System.out.println("Códigos Válidos: " + validos);
        System.out.println("Códigos Inválidos: " + invalidos);
    }
}

