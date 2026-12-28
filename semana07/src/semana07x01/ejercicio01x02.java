package semana07x01;
import java.util.Scanner;
public class ejercicio01x02 {

	    static boolean esLetraMayuscula(char c) {
	        return "ABCDEFGHIJKLMNÑOPQRSTUVWXYZÁÉÍÓÚ".indexOf(c) >= 0;
	    }

	    static boolean esLetraMinuscula(char c) {
	        return "abcdefghijklmnñopqrstuvwxyzáéíóú".indexOf(c) >= 0;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("¿Carácter? ");
	        char c = sc.nextLine().charAt(0);
	        if (esLetraMayuscula(c)) {
	            System.out.println("El carácter " + c + " es una letra mayúscula.");
	        } else if (esLetraMinuscula(c)) {
	            System.out.println("El carácter " + c + " es una letra minúscula.");
	        } else {
	            System.out.println("El carácter " + c + " no es una letra.");
	        }
	    }
	}



