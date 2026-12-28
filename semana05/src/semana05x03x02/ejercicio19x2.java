package semana05x03x02;
import java.util.Scanner;
public class ejercicio19x2{ ;

    static boolean esPalindromo(String s, int i, int j) {
        if (i >= j) return true;
        if (s.charAt(i) != s.charAt(j)) return false;
        return esPalindromo(s, i + 1, j - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s;
        do {
            System.out.print("Palabra: ");
            s = sc.nextLine();
        } while (!esPalindromo(s, 0, s.length() - 1));
        System.out.println("\"" + s + "\" es palindromo");
    }
}


