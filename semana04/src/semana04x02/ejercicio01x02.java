package semana04x02;
public class ejercicio01x02 {
	 
    static boolean esPar(int n) {
        return n % 2 == 0;
    }
 
    static boolean esMultiplo(int dividendo, int divisor) {
        return dividendo % divisor == 0;
    }
 
    public static void main(String[] args) {
        System.out.println("Números Pares entre 1 y 20:");
        for (int i = 1; i <= 20; i++) {
            if (esPar(i)) System.out.print(i + " ");
        }
 
        System.out.println("\nNúmeros Múltiplos de 3 entre 1 y 20:");
        for (int i = 1; i <= 20; i++) {
            if (esMultiplo(i, 3)) System.out.print(i + " ");
        }
 
        System.out.println("\nNúmeros Múltiplos de 5 entre 1 y 20:");
        for (int i = 1; i <= 20; i++) {
            if (esMultiplo(i, 5)) System.out.print(i + " ");
        }
        System.out.println();
    }
}

