package semana05x03x02;
import java.util.Scanner;
public class ejercicio19x7 {

	    static String aBase(int n, int b) {
	        if (n < b) return "" + "0123456789ABCDEF".charAt(n);
	        return aBase(n / b, b) + "0123456789ABCDEF".charAt(n % b);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Entero (base 10): "); int n = sc.nextInt();
	        int b;
	        do { System.out.print("Base (8-16): "); b = sc.nextInt(); } while (b < 8 || b > 16);
	        System.out.println(n + " en base " + b + " = " + (n < 0 ? "-" + aBase(-n, b) : aBase(n, b)));
	    }
	}


