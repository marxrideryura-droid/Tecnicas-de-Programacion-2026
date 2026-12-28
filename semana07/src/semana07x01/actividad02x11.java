package semana07x01;
import java.util.Scanner;
public class actividad02x11 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Palabra? ");
        String palabra = sc.nextLine();
        while (palabra.contains(" ")) {
            System.out.println("La palabra no debe contener ningún espacio en blanco.");
            System.out.print("¿Palabra? ");
            palabra = sc.nextLine();
        }

        String invertida = "";
        for (int i = palabra.length() - 1; i >= 0; i--) {
            invertida = invertida + palabra.charAt(i);
        }

        System.out.println("Palabra Invertida: " + invertida);
        if (palabra.equals(invertida)) {
            System.out.println("La palabra " + palabra + " es palíndroma.");
        } else {
            System.out.println("La palabra " + palabra + " no es palíndroma.");
        }
    }
}