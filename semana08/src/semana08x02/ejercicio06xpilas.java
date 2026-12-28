package semana08x02;
import java.util.Scanner;
import java.util.Stack;

public class ejercicio06xpilas {

    static class Nodo {
        char dato;
        Nodo siguiente;
        Nodo(char dato) { this.dato = dato; }
    }

    static class ListaCircular {
        Nodo ultimo;

        void agregarAlFinal(char c) {
            Nodo nuevo = new Nodo(c);
            if (ultimo == null) {
                nuevo.siguiente = nuevo;
            } else {
                nuevo.siguiente = ultimo.siguiente;
                ultimo.siguiente = nuevo;
            }
            ultimo = nuevo;
        }

        char extraerPrimero() {
            Nodo primero = ultimo.siguiente;
            if (primero == ultimo) ultimo = null;
            else ultimo.siguiente = primero.siguiente;
            return primero.dato;
        }
    }

    static boolean esPalindromo(String frase) {
        Stack<Character> pila = new Stack<>();
        ListaCircular lista = new ListaCircular();
        int total = 0;

        for (int i = 0; i < frase.length(); i++) {
            char c = Character.toLowerCase(frase.charAt(i));
            if (Character.isLetterOrDigit(c)) {     
                pila.push(c);
                lista.agregarAlFinal(c);
                total++;
            }
        }

        for (int i = 0; i < total; i++) {
            if (pila.pop() != lista.extraerPrimero()) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese frases (linea vacia para terminar):");
        while (true) {
            String frase = sc.nextLine();
            if (frase.isEmpty()) break;
            System.out.println(esPalindromo(frase) ? "  -> Es palindromo" : "  -> NO es palindromo");
        }
    }
}