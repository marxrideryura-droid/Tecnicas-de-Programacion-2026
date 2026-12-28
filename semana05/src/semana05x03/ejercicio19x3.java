package semana05x03;

public class ejercicio19x3 {
	    static long f(int n) {
	        if (n == 0 || n == 1) return 1;
	        else return 3 * f(n - 2) + 2 * f(n - 1);
	    }

	    public static void main(String[] args) {
	        for (int n = 0; n <= 5; n++) System.out.print(f(n) + " ");   // 1 1 5 13 41 121
	    }
	}

