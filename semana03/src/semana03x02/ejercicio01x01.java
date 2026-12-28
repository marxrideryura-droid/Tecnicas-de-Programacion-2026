package semana03x02;

public class ejercicio01x01 {
	public static int factorial (int n) {
		int f=1;
		for(int i=1;i<=n;i++)
			f=f*i;
		return f;
	}
	public static void main(String[]args) {
		int n=7;
		System.out.println(factorial(n));
		
	}

}
