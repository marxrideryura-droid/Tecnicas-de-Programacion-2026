package semana12;
import java.util.Random;
import java.util.Scanner;

public class baraja_de_cartas{
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        Random aleatorio = new Random();

        int[] numeros = {1, 2, 3, 4, 5, 6, 7, 10, 11, 12};

        String[] palos = {
            "Oros", "Copas", "Espadas", "Bastos"
        };

        int opcion = -1;

        while (opcion != 0) {

            System.out.println("=BARAJA ESPAÑOLA= ");
            System.out.println("0) Salir del programa");
            System.out.println("1) Extraer una carta");
            System.out.print("Seleccione una opcion: ");

            opcion = entrada.nextInt();

            switch (opcion) {

                case 0:
                    System.out.println("Programa finalizado.");
                    break;

                case 1:

                    int numero = numeros[
                        aleatorio.nextInt(numeros.length)
                    ];

                    String palo = palos[
                        aleatorio.nextInt(palos.length)
                    ];

                    System.out.println("\nCarta extraida:");

                    if (numero == 1) {
                        System.out.println("Carta: As");
                    } else if (numero == 10) {
                        System.out.println("Carta: Sota");
                    } else if (numero == 11) {
                        System.out.println("Carta: Caballo");
                    } else if (numero == 12) {
                        System.out.println("Carta: Rey");
                    } else {
                        System.out.println("Numero: " + numero);
                    }

                    System.out.println("Palo: " + palo);

                    break;

                default:
                    System.out.println("Opcion no valida.");
            }
        }

        entrada.close();
    }
}