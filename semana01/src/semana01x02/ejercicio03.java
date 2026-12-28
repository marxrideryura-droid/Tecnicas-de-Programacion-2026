package semana01x02;
import java.util.Scanner;
public class ejercicio03 {
	public static void main(String[]args) {
		Scanner teclado=new Scanner(System.in);
		System.out.println("ingrese montpo");
		double xMonto,xinteres;
		xMonto=teclado.nextDouble();
		xinteres=0.10*xMonto;
		System.out.println("El intere es"+xinteres );
		
	}

}
