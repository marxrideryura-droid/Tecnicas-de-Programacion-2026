package semana07x05;
import java.util.Scanner;
import java.util.ArrayList;
public class semana07x02{
	public static void menu() {
		System.out.println("MENU DE INICIO");
		System.out.println("===============");
		System.out.println("1.Insertar elemento al inicio de la lista ");
		System.out.println("2.insertar elemento al final de la lista ");
		System.out.println("3.insertar elemento en una pocicion de la lista ");
		System.out.println("4. Salir");
		System.out.println("Elegir una opcion <1-4>");
	}
	public static void main(String[] args) {
		Scanner teclado=new Scanner(System.in);
		ArrayList<Integer> xA=new ArrayList<>();
		int opc,elem,pos;
		do {
			menu();
			opc=teclado.nextInt();
			switch(opc) {
			case 1:
				System.out.println("Ingrese Elemento entero ");
				elem=teclado.nextInt();
				xA.addFirst(elem);
				System.out.println(xA);			
				break;
			case 2:
				System.out.println("Ingrese Elemento entero ");
				elem=teclado.nextInt();
				xA.addLast(elem);
				System.out.println(xA);			
				break;
			case 3:
			    System.out.println("Ingrese Elemento entero ");
			    elem = teclado.nextInt();
			    System.out.println("Ingrese la posición donde insertar (0 a " + xA.size() + ")");
			    pos = teclado.nextInt();
			    if (pos >= 0 && pos <= xA.size()) {
			        xA.add(pos, elem);
			        System.out.println(xA);
			    } else {
			        System.out.println("Posición no válida");
			    }
			    break;
			default:
				System.out.println("Opcion no valilda");
				break;				
			}
		}while(opc!=4);
		teclado.close();
	}
}