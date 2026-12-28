package semana05x03;

public class ejercicio19x7 {
	
	    static int A(int m, int n) {
	        if (m == 0) return n + 1;
	        if (n == 0) return A(m - 1, 1);
	        return A(m - 1, A(m, n - 1));
	    }

	    public static void main(String[] args) {
	        System.out.println("A(2,3) = " + A(2, 3));   // 9
	        System.out.println("A(3,3) = " + A(3, 3));   // 61
	    }
	}

