package semana05x03;

public class ejercicio19x2 {


    static long factorial(long n) {
        if (n == 0 || n == 1) {
            return 1;
        }

        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        System.out.println("Factorial de 5: " + factorial(5));
    }
}

