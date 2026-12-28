package semana04x01;

import java.util.Scanner;

public class ejercicio01x02 {

    
    public static int mayorvalor(int x, int z) {
        if (x > z)
            return x;
        else
            return z;
    }

    
    public static int valorabsoluto(int n) {
        if (n < 0)
            return n * (-1);
        else
            return n;
    }

    
    public static long factorial(int n) {
        if (n < 0) {
            return -1; 
        }
        
        long f = 1;
        for (int i = 1; i <= n; i++) {
            f = f * i;
        }
        return f;
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        int a, b, m;
        long f;

        System.out.print("Ingrese dos valores: ");
        a = teclado.nextInt();
        b = teclado.nextInt();

        
        m = mayorvalor(a, b);
        System.out.println("El mayor valor es: " + m);

        
        m = valorabsoluto(m);
        System.out.println("El valor absoluto del mayor es: " + m);

        
        f = factorial(m);

        if (f == -1) {
            System.out.println("No se puede calcular el factorial de un numero negativo.");
        } else {
            System.out.println("El factorial es: " + f);
        }

        teclado.close(); 
    }
}