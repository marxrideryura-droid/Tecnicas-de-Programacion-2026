package semana05x01;
import java.util.Scanner;
public class ejercicio02 {
 
    static boolean vocal(char c) {
        c = Character.toLowerCase(c);
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un caracter: ");
        char c = sc.next().charAt(0);
 
        if (vocal(c))
            System.out.println("Es una vocal");
        else
            System.out.println("No es una vocal");
    }
}



