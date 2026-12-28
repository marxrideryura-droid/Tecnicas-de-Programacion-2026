package semana05x03;

public class ejercicio19x12 {

	    static double G(int x, int y) {
	        int pasos = 0;
	        while (x >= y) { x = x - y + 1; pasos++; }   
	        double v = 2.0 * x - y;
	        for (int i = 0; i < pasos; i++) v = 1.0 / v;
	        return v;
	    }

	    public static void main(String[] args) {
	        System.out.println("G(8,6) = " + G(8, 6));         
	        System.out.println("G(100,10) = " + G(100, 10));   
	    }
	}

