package semana05x03x02;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;
public class ejercicio19x4 {

	    public static void main(String[] args) {
	        int n = new Scanner(System.in).nextInt();
	        char[] nom = { 'A', 'B', 'C' };
	        @SuppressWarnings("unchecked")
	        Deque<Integer>[] t = new Deque[3];
	        for (int i = 0; i < 3; i++) t[i] = new ArrayDeque<>();
	        for (int d = n; d >= 1; d--) t[0].push(d);

	        int aux = (n % 2 == 0) ? 2 : 1, dest = (n % 2 == 0) ? 1 : 2;  
	        for (int i = 1; i < (1 << n); i++) {
	            int p = 0, q = dest;                       
	            if (i % 3 == 2) q = aux;                   
	            if (i % 3 == 0) { p = aux; q = dest; }    
	            int de = t[p].isEmpty() ? q : t[q].isEmpty() ? p : (t[p].peek() < t[q].peek() ? p : q);
	            int a = (de == p) ? q : p;
	            System.out.println(i + ". Mover disco " + t[de].peek() + " de " + nom[de] + " a " + nom[a]);
	            t[a].push(t[de].pop());
	        }
	    }
	}