package semana05x03;

public class ejercicio19x11 {;
    static int product(int[] v, int b) { return product(v, b, 0); }

    static int product(int[] v, int b, int i) {
        if (i == v.length) return 1;
        return (v[i] > b ? v[i] : 1) * product(v, b, i + 1);
    }

    public static void main(String[] args) {
        int[] v = { 2, 8, 3, 10, 5, 1 };
        System.out.println(product(v, 2));   
    }
}

