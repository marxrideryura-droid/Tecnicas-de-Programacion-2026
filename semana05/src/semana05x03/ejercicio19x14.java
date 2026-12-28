package semana05x03;
import java.util.Scanner;
public class ejercicio19x14 {


    static int vocales(String cd) {
        if (cd.length() == 0) {
            return 0;
        }

        char letra = Character.toLowerCase(cd.charAt(0));
        int cantidad = "aeiouáéíóú".indexOf(letra) >= 0 ? 1 : 0;

        return cantidad + vocales(cd.substring(1));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa una cadena: ");
        String texto = sc.nextLine();

        System.out.println("Cantidad de vocales: " + vocales(texto));
    }
}

