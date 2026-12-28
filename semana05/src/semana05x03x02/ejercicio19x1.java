package semana05x03x02;
import java.util.Scanner;
public class ejercicio19x1 {

	    static long factorial(int n) {
	        if (n <= 1) return 1;
	        return n * factorial(n - 1);
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("m: "); int m = sc.nextInt();
	        System.out.print("n: "); int n = sc.nextInt();
	        System.out.println("C(" + m + "," + n + ") = " + factorial(m) / (factorial(n) * factorial(m - n)));
	    }
	}

