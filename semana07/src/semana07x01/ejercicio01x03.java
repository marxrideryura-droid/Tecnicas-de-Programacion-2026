package semana07x01;
import java.util.Scanner;
public class ejercicio01x03 {

	    static boolean esSignoPuntuacion(char c) {
	        return ".,;:-'\"()[]{}¿?¡!".indexOf(c) >= 0;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("¿Carácter? ");
	        char c = sc.nextLine().charAt(0);
	        if (esSignoPuntuacion(c)) {
	            System.out.println("El carácter " + c + " es un signo de puntuación.");
	        } else {
	            System.out.println("El carácter " + c + " no es un signo de puntuación.");
	        }
	    }
	}


