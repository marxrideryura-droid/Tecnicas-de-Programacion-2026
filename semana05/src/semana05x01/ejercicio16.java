package semana05x01;
import java.util.Scanner;

public class ejercicio16 {

    static int valorRomano(char c) {
        switch (c) {
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
            default: return 0;
        }
    }

    static int romanoAArabigo(String romano) {
        int total = 0;
        for (int i = 0; i < romano.length(); i++) {
            int actual = valorRomano(romano.charAt(i));
            
            if (i + 1 < romano.length() && actual < valorRomano(romano.charAt(i + 1)))
                total = total - actual;
            else
                total = total + actual;
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el numero romano (max. 10 caracteres): ");
        String romano = sc.next().toUpperCase();

        boolean valido = romano.length() <= 10;
        for (int i = 0; i < romano.length(); i++) {
            if (valorRomano(romano.charAt(i)) == 0)
                valido = false;
        }

        if (valido)
            System.out.println(romano + " (" + romanoAArabigo(romano) + ")");
        else
            System.out.println("Numero romano no valido");
    }
}

