package semana07x01;
import java.util.Scanner;
public class actividad02x08 {

    static Scanner sc = new Scanner(System.in);

    static String leerNombre(String mensaje) {
        System.out.print(mensaje);
        String nombre = sc.nextLine();
        int espacio = nombre.indexOf(' ');
        while (espacio <= 0 || espacio != nombre.lastIndexOf(' ') || espacio == nombre.length() - 1) {
            System.out.println("El nombre completo debe tener 1 espacio en blanco.");
            System.out.println("El nombre completo no debe comenzar con un espacio en blanco.");
            System.out.println("El nombre completo no debe terminar con un espacio en blanco.");
            System.out.print(mensaje);
            nombre = sc.nextLine();
            espacio = nombre.indexOf(' ');
        }
        return nombre;
    }

    public static void main(String[] args) {
        String nombre1 = leerNombre("¿Nombre Completo 1? ");
        String nombre2 = leerNombre("¿Nombre Completo 2? ");

        int espacio1 = nombre1.indexOf(' ');
        int espacio2 = nombre2.indexOf(' ');

        String pila1 = nombre1.substring(0, espacio1);
        String apellido1 = nombre1.substring(espacio1 + 1);
        String pila2 = nombre2.substring(0, espacio2);
        String apellido2 = nombre2.substring(espacio2 + 1);

        System.out.println(pila1 + " " + apellido2);
        System.out.println(pila2 + " " + apellido1);
    }
}

