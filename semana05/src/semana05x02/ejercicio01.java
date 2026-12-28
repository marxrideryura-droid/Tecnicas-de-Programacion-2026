package semana05x02;
import java.util.Scanner; 
public class ejercicio01 {
	public static int fib(int n) {
		if (n==0)
			return 0;
		if (n==1)
			return 1;
		//else
		     return fib(n-1)+fib(n-2);
	}
	public static int factorialR(int n) {
		if(n==1)
			return 1;
		else
			return n*factorialR(n-1);
	}
	public static void main (String[]args ) {
		Scanner teclado=new Scanner(System.in);
		System.out.println ("ingrese valor de n");
		int n=teclado.nextInt();
		System.out.println ("factorial es " + factorialR(n));
		System.out.println("Fibonacci es "+fib(n));
	}
}
