package semana05x03;

public class ejercicio19x6 {

	    static double G(int x, int y) {
	        if (x >= y) return 1.0 / G(x - y + 1, y);
	        else return 2.0 * x - y;
	    }

	    public static void main(String[] args) {
	        System.out.println("G(8,6) = " + G(8, 6));
	        System.out.println("G(100,10) = " + G(100, 10));
	    }
	}

