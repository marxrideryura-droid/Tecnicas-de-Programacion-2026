package semana05x03;

public class ejercicio19x9 {

	    static int f(int n) {
	        if (n == 0) return 1;
	        else if (n == 1) return 2;
	        else return 2 * f(n - 2) + f(n - 1);
	    }

	    public static void main(String[] args) {
	        for (int n = 0; n <= 7; n++) System.out.print(f(n) + " ");   	   
	        }
	}




