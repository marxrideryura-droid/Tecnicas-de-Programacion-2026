package semana08x02;
import java.util.Stack;
public class ejercico07xpilas{

    static int ackermannRecursivo(int m, int n) {
        if (m == 0) return n + 1;
        if (n == 0) return ackermannRecursivo(m - 1, 1);
        return ackermannRecursivo(m - 1, ackermannRecursivo(m, n - 1));
    }

    static int ackermannIterativo(int m, int n) {
        Stack<Integer> pila = new Stack<>();
        pila.push(m);
        while (!pila.isEmpty()) {
            m = pila.pop();
            if (m == 0) {
                n = n + 1;
            } else if (n == 0) {
                pila.push(m - 1);
                n = 1;
            } else {
                pila.push(m - 1);   
                pila.push(m);       
                n = n - 1;
            }
        }
        return n;
    }

    public static void main(String[] args) {
        int m = 2, n = 3;
        System.out.println("A(" + m + "," + n + ") recursivo = " + ackermannRecursivo(m, n));
        System.out.println("A(" + m + "," + n + ") iterativo = " + ackermannIterativo(m, n));
    }
}

