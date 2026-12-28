package examen01;
import java.util.Scanner;
public class programa01 {
	public static int facR(int n) {
	
		if(n==0)
			return 0;
		if(n==1)
			return 1;
		else
			return facR(n)/facR(n-1);
	}
	public static void main (String[]args ) {
		Scanner teclado=new Scanner(System.in);
	System.out.println("ingrese el valor de n ");
	int n=teclado.nextInt();
	System.out.println("el valor de n es" + facR(n));
	}
}




