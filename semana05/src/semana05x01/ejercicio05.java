package semana05x01;
import java.util.Scanner;

public class ejercicio05 {

    static boolean palindromo(String texto) {
        texto = texto.toLowerCase();
        int i = 0;
        int j = texto.length() - 1;
        while (i < j) {
            if (texto.charAt(i) != texto.charAt(j))
                return false;
            i++;
            j--;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese una palabra: ");
        String texto = sc.next();

        if (palindromo(texto))
            System.out.println("Es un palindromo");
        else
            System.out.println("No es un palindromo");
    }
}