package semana06x01;
import java.util.Scanner;
public class ejercicio03{
	public static void main(String []args) {
		Scanner cd  = new Scanner(System.in);
		int hombres; int mujeres; int total;
		double porcH; double porcM;
		
		System.out.println("agrega un numero de hombres: ");
		hombres = cd.nextInt();
		System.out.println("agrega un numero de mujeres");
		mujeres = cd.nextInt();
		
		total = hombres+mujeres;
		porcH = (hombres * 100.0)/total;
		porcM = (mujeres * 100.0)/total;
		
		System.out.println("REsultados de cida");
		System.out.println("resultado de cida total");
		System.out.printf("porcentaje de hombres con cida: %.2f %%\n ", porcH);
		System.out.printf("porcentaje de mujeres con cida: %.2f %%\n ", porcM);
	}
}