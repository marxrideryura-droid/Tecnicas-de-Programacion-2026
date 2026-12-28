package semana08x02;
import java.util.Scanner;
import java.util.Stack;

public class ejercicio02xpilas {

    static boolean esXY(String cadena) {
        int pos = cadena.indexOf('&');
        if (pos == -1 || pos != cadena.lastIndexOf('&')) return false; 

        String x = cadena.substring(0, pos);
        String y = cadena.substring(pos + 1);
        if (x.length() != y.length()) return false;

        Stack<Character> pila = new Stack<>();
        for (int i = 0; i < x.length(); i++) pila.push(x.charAt(i));

        for (int i = 0; i < y.length(); i++) {
            if (pila.pop() != y.charAt(i)) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese una cadena (ej. abc&cba): ");
        String cadena = sc.nextLine();

        if (esXY(cadena)) System.out.println("Si es de la forma X&Y");
        else System.out.println("NO es de la forma X&Y");
    }
}

