package semana07x01;
import java.util.Scanner;
public class ejercicio01x04 {


	    static final String MAYUS = "ABCDEFGHIJKLMNÑOPQRSTUVWXYZÁÉÍÓÚ";
	    static final String MINUS = "abcdefghijklmnñopqrstuvwxyzáéíóú";

	    static boolean esLetra(char c) {
	        return MAYUS.indexOf(c) >= 0 || MINUS.indexOf(c) >= 0;
	    }

	    static char convertirALetraMayuscula(char c) {
	        int pos = MINUS.indexOf(c);
	        if (pos >= 0) {
	            return MAYUS.charAt(pos);
	        }
	        return c;
	    }

	    static char convertirALetraMinuscula(char c) {
	        int pos = MAYUS.indexOf(c);
	        if (pos >= 0) {
	            return MINUS.charAt(pos);
	        }
	        return c;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("¿Carácter? ");
	        char c = sc.nextLine().charAt(0);
	        if (!esLetra(c)) {
	            System.out.println("El carácter debe ser una letra.");
	        } else {
	            System.out.println("El carácter " + c + " convertido a letra mayúscula es " + convertirALetraMayuscula(c) + ".");
	            System.out.println("El carácter " + c + " convertido a letra minúscula es " + convertirALetraMinuscula(c) + ".");
	        }
	    }
	}




