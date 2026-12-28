package semana05x03;

public class ejercicio19x15 {;

	    static String enteroaCadena(int n) {
	        if (n < 0) return "-" + enteroaCadena(-(long) n);
	        return "+" + digitos(n);
	    }

	    static String enteroaCadena(long n) { return digitos(n); }   // para Integer.MIN_VALUE

	    static String digitos(long n) {
	        if (n < 10) return "" + (char) ('0' + n);
	        return digitos(n / 10) + (char) ('0' + n % 10);
	    }

	    public static void main(String[] args) {
	        System.out.println(enteroaCadena(-2086));   
	        System.out.println(enteroaCadena(345));    
	    }
	}

