package semana2x02;
import java.util.Scanner;
public class ejercicio02x02 {
	public static void main(String []args) {
		Scanner teclado=new Scanner (System.in);
		System.out.println("ingrese cantidad <1-7>");
		int a;
		a =  teclado.nextInt();
		switch (a) {
		case '1': System.out.println("lunes ");break;
		case '2': System.out.println("martes");break;
		case '3': System.out.println("miercoles");break;
		case '4': System.out.println("jueves");break;
		case '5': System.out.println("viernes ");break;
		case '6': System.out.println("sabado");break;
		case '7': System.out.println("domingp");break;
		default:  System.out.println("cantidad no valida");
		}
	}
	

}
