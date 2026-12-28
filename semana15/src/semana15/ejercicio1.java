package semana15;
import java.util.Random;

public class ejercicio1 {

    
    public static boolean esPalindroma(String palabra) {
        String invertida = "";
        for (int i = palabra.length() - 1; i >= 0; i--) {
            invertida += palabra.charAt(i);
        }
        return palabra.equals(invertida);
    }
    public static void main(String[] args) {

        String[] palabras = {
            "oso", "casa", "radar", "perro", "ana",
            "java", "reconocer", "sol", "oro", "nivel",
            "mesa", "ala", "salas", "amor", "luz",
            
            "neuquen", "somos", "libro", "ojo", "gato",
            "kayak", "lapiz", "arenera", "flor", "civic",
            "pelota", "anilina", "mundo", "rotor", "computadora"
        };

        Random aleatorio = new Random();

        int palindromas = 0;
        int noPalindromas = 0;

        System.out.println("===== 30 PALABRAS ALEATORIAS =====");

        for (int i = 0; i < 30; i++) {

            String palabra = palabras[aleatorio.nextInt(palabras.length)];

            String invertida = new StringBuilder(palabra)
                    .reverse().toString();

            if (palabra.equals(invertida)) {
                System.out.println((i + 1) + ". " + palabra + " - PALINDROMA");
                palindromas++;
            } else {
                System.out.println((i + 1) + ". " + palabra + " - NO PALINDROMA");
                noPalindromas++;
            }
        }

        System.out.println("\n===== RESULTADOS =====");
        System.out.println("Palabras palindromas: " + palindromas);
        System.out.println("Palabras no palindromas: " + noPalindromas);
        System.out.println("Total de palabras: " + (palindromas + noPalindromas));
    }
}