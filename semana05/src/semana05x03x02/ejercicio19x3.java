package semana05x03x02;
import java.util.Scanner;
public class ejercicio19x3 {

	    static int sumaDigitos(int n) {
	        if (n == 0) return 0;
	        return n % 10 + sumaDigitos(n / 10);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int mejor = 0, mejorSuma = -1, n;
	        System.out.println("Enteros positivos (0 para terminar):");
	        while ((n = sc.nextInt()) > 0) {
	            int s = sumaDigitos(n);
	            System.out.println("  suma = " + s);
	            if (s > mejorSuma) { mejorSuma = s; mejor = n; }
	        }
	        System.out.println("Mayor suma de digitos: " + mejor + " (" + mejorSuma + ")");
	    }
	}

