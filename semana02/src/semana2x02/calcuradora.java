package semana2x02;
import java.util.Scanner;
public class calcuradora{
	public static void main (String []args) {
		Scanner sc=new Scanner(System.in);
	    System.out.println("EJEMPLO: 23 45");
		System.out.println("inbgrese los dos  numeros");
		System.out.print("ingrese: ");
		double a=sc.nextDouble();
		double b=sc.nextInt();
		
		System.out.println("la operacion sale "+(a*b)/2);
	}
}