package semana2x02;
import java.util.Scanner;
public class ejercicio05x01 {
	public static void main(String[]arg) {
		Scanner teclado=new Scanner (System.in);
		System.out.println("ingrese numero ");
		int n=teclado.nextInt();
		int f=1;
		for (int i=1;i<=n;i++)
			f=f*1;
		System.out.println("el factorial es"+f);
	}

}
