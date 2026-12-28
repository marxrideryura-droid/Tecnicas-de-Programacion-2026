package semana2x02;
import java.util.Scanner;
public class bucles{
	public static void main (String[]args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("ingrese el primer numero");
		double a=sc.nextDouble();
		System.out.println("ingresse el segundo numero");
		double b=sc.nextDouble();
		System.out.println("ingrese la operacion: (+;-;*;/;)");
		char op =sc.next().charAt(0);
		switch (op) {
		case '+':
			System.out.println("la suma es: "+(a+b));break;
		case '-':
			System.out.println("la resta es: "+(a-b));break;
		case '*':
			System.out.println("la multiplicacion es: "+(a*b));break;
		case '/':
			if (b==0) {
				System.out.println("error");break;
			}else {
				System.out.println("la divicion es: "+(a/b));break;
				
			}
			default :
				System.out.println("operacion no valida");break;
			
		}
		sc.close();
		
	}
}