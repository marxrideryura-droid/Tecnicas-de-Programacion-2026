package semana04x02;
public class ejercicio01x08 {
	 
    static int sumarDivisores(int n) {
        int suma = 0;
        for (int i = 1; i < n; i++) {
            if (n % i == 0) suma = suma + i;
        }
        return suma;
    }
 
    static boolean sonAmigos(int a, int b) {
        return sumarDivisores(a) == b && sumarDivisores(b) == a;
    }
 
    public static void main(String[] args) {
        for (int a = 1; a <= 500; a++) {
            for (int b = 1; b <= 500; b++) {
                if (sonAmigos(a, b)) {
                    System.out.println("Los números " + a + " y " + b + " son amigos.");
                }
            }
        }
    }
}

