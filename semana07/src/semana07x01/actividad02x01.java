package semana07x01;
import java.util.Scanner;
public class actividad02x01 {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        System.out.print("¿Frase? ");
	        String frase = sc.nextLine();
	        while (frase.length() > 60) {
	            System.out.println("La frase debe tener 60 caracteres como máximo.");
	            System.out.print("¿Frase? ");
	            frase = sc.nextLine();
	        }

	        String mayusculas = "";
	        String minusculas = "";
	        for (int i = 0; i < frase.length(); i++) {
	            char c = frase.charAt(i);
	            if ("ABCDEFGHIJKLMNÑOPQRSTUVWXYZ".indexOf(c) >= 0) {
	                mayusculas = mayusculas + c;
	            } else if ("abcdefghijklmnñopqrstuvwxyz".indexOf(c) >= 0) {
	                minusculas = minusculas + c;
	            }
	        }

	        System.out.println("La frase tiene " + mayusculas.length() + " letras mayúsculas.");
	        System.out.println("Letras Mayúsculas: " + mayusculas);
	        System.out.println("La frase tiene " + minusculas.length() + " letras minúsculas.");
	        System.out.println("Letras Minúsculas: " + minusculas);
	    }
	}
