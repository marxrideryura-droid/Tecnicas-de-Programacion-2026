package semana12;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.Scanner;

public class Sem12x01{

    static final String ARCHIVO = "agenda.txt";

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- AGENDA DE CONTACTOS ---");
            System.out.println("1. Registrar contacto");
            System.out.println("2. Mostrar contactos");
            System.out.println("3. Salir");
            System.out.print("Elige una opcion: ");

            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {

                case 1:
                    registrarContacto(teclado);
                    break;

                case 2:
                    mostrarContactos();
                    break;

                case 3:
                    System.out.println("Hasta luego.");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 3);

        teclado.close();
    }

    public static void registrarContacto(Scanner teclado) {

        System.out.print("Ingrese el nombre: ");
        String nombre = teclado.nextLine();

        System.out.print("Ingrese el telefono: ");
        String telefono = teclado.nextLine();

        try {
            FileWriter archivo = new FileWriter(ARCHIVO, true);
            PrintWriter escribir = new PrintWriter(archivo);

            escribir.println(nombre + " | " + telefono);

            escribir.close();
            archivo.close();

            System.out.println("Contacto guardado correctamente.");

        } catch (IOException e) {
            System.out.println("Error al guardar el contacto.");
        }
    }

    public static void mostrarContactos() {

        File archivo = new File(ARCHIVO);

        if (!archivo.exists()) {
            System.out.println("La agenda esta vacia.");
            return;
        }

        try {
            Scanner lector = new Scanner(archivo);

            System.out.println("\n--- CONTACTOS REGISTRADOS ---");

            while (lector.hasNextLine()) {
                String linea = lector.nextLine();
                System.out.println(linea);
            }

            lector.close();

        } catch (IOException e) {
            System.out.println("Error al leer el archivo.");
        }
    }
}
