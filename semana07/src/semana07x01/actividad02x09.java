package semana07x01;
import java.util.Scanner;
public class actividad02x09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String nombreCompleto;
        int espacio1;
        int espacio2;
        boolean valido;

        do {
            System.out.print("¿Nombre Completo? ");
            nombreCompleto = sc.nextLine();
            espacio1 = nombreCompleto.indexOf(' ');
            espacio2 = nombreCompleto.indexOf(' ', espacio1 + 1);

            valido = espacio1 > 0
                    && espacio2 > espacio1 + 1
                    && espacio2 < nombreCompleto.length() - 1
                    && nombreCompleto.indexOf(' ', espacio2 + 1) == -1;

            if (!valido) {
                System.out.println("El nombre completo debe tener 2 espacios en blanco.");
                System.out.println("El nombre completo no debe contener 2 espacios en blanco seguidos.");
                System.out.println("El nombre completo no debe comenzar con un espacio en blanco.");
                System.out.println("El nombre completo no debe terminar con un espacio en blanco.");
            }
        } while (!valido);

        String nombre = nombreCompleto.substring(0, espacio1);
        String apellido1 = nombreCompleto.substring(espacio1 + 1, espacio2);
        String apellido2 = nombreCompleto.substring(espacio2 + 1);

        System.out.println(apellido1 + " " + apellido2 + ", " + nombre);
        System.out.println(("" + apellido1.charAt(0) + apellido2.charAt(0) + nombre.charAt(0)).toUpperCase());
    }
}

