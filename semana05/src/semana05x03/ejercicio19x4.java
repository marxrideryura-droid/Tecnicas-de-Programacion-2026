package semana05x03;

public class ejercicio19x4 {
	
	    static int vocales(String cd) {
	        if (cd.isEmpty()) return 0;
	        int v = "aeiouAEIOU".indexOf(cd.charAt(0)) >= 0 ? 1 : 0;
	        return v + vocales(cd.substring(1));
	    }

	    public static void main(String[] args) {
	        System.out.println(vocales("Recursividad"));   // 5
	    }
	}

