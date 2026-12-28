package semana2x02;
import java.util.Scanner;
public class ejercicio01x02 {
	public static void main(String[]args) {
		Scanner sc =new Scanner (System.in);
		int a,b;
		System.out.println("ingrese dos cantidades");
		a = sc.nextInt();
		b = sc.nextInt();
		if(a>b)
		System.out.println("El mayor es " + a);
		else
			System.out.println("El mayor es " + b);
		
	}
}
