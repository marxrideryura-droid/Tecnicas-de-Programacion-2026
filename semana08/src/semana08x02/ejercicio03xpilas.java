package semana08x02;
import java.util.Scanner;
import java.util.Stack;

public class ejercicio03xpilas {

    static boolean estaEquilibrada(String expresion) {
        Stack<Character> pila = new Stack<>();
        for (int i = 0; i < expresion.length(); i++) {
            char c = expresion.charAt(i);
            if (c == '(' || c == '{' || c == '[') {
                pila.push(c);
            } else if (c == ')' || c == '}' || c == ']') {
                if (pila.isEmpty()) return false;
                char abre = pila.pop();
                if ((c == ')' && abre != '(') || (c == '}' && abre != '{') || (c == ']' && abre != '[')) {
                    return false;
                }
            }
        }
        return pila.isEmpty();   
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese una expresion: ");
        String expresion = sc.nextLine();

        if (estaEquilibrada(expresion)) System.out.println("La expresion esta equilibrada");
        else System.out.println("La expresion NO esta equilibrada");
    }
}
