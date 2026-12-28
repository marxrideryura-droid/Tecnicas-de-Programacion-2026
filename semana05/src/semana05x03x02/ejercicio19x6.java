package semana05x03x02;
import java.util.Scanner;
public class ejercicio19x6 {
	
	    static double[][] menor(double[][] a, int c) {
	        int n = a.length;
	        double[][] m = new double[n - 1][n - 1];
	        for (int i = 1; i < n; i++)
	            for (int j = 0, k = 0; j < n; j++)
	                if (j != c) m[i - 1][k++] = a[i][j];
	        return m;
	    }

	    static double det(double[][] a) {
	        if (a.length == 1) return a[0][0];
	        double s = 0;
	        for (int j = 0; j < a.length; j++)
	            s += (j % 2 == 0 ? 1 : -1) * a[0][j] * det(menor(a, j));
	        return s;
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Orden n: ");
	        int n = sc.nextInt();
	        double[][] a = new double[n][n];
	        for (int i = 0; i < n; i++)
	            for (int j = 0; j < n; j++) {
	                System.out.print("A[" + (i + 1) + "][" + (j + 1) + "] = ");
	                a[i][j] = sc.nextDouble();
	            }
	        System.out.println("Matriz A:");
	        for (double[] f : a) {
	            for (double v : f) System.out.printf("%8.2f", v);
	            System.out.println();
	        }
	        System.out.println("Det(A) = " + det(a));
	    }
	}

