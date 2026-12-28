package semana05x03;

public class ejercicio19x10 {

	    static int max(int x, int y) { return x > y ? x : y; }

	    static int maxarray(int[] a, int n) {
	        if (n == 1) return a[0];
	        return max(maxarray(a, n - 1), a[n - 1]);
	    }

	    public static void main(String[] args) {
	        int[] a = { 12, 7, 45, -3, 28 };
	        System.out.println("Mayor = " + maxarray(a, a.length));   // 45
	    }
	}

