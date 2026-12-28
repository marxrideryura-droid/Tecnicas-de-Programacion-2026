package semana08x01;
import java.util.Scanner;
import java.util.ArrayList;
public class sem08_cola_ArrayList {
	public static void menu() {
		System.out.println("Menu de Opciones PILAS");
		System.out.println("==== == ======== =====");
		System.out.println("1. Agregar elemento a la cola");
		System.out.println("2. Eliminar elemento de la cola");
		System.out.println("3. Mostrar Elemento de la cola");
		System.out.println("4. Mostrar Toda la cola");		
		System.out.println("5. Salir");		
		System.out.println("Elija opcion <1-5> ");		
	}
	public static void main(String[] args) {
		Scanner teclado=new Scanner(System.in);
		ArrayList<Integer> xCola=new ArrayList<>();
		int opc,xelem;
		do {
			menu();
			opc=teclado.nextInt();
			switch(opc) {
			case 1:
				System.out.println("Ingrese elemento ");
				xelem=teclado.nextInt();
				xCola.add(xelem);
				System.out.println(xCola);
				break;
			case 2:
				if(!xCola.isEmpty()) {
					xCola.removeLast();
					System.out.println(xCola);
				} else {
					System.out.println("La Pila esta vacia");
				}
				break;
			case 3:
				if(!xCola.isEmpty())
					System.out.println(xCola.getLast());
				else
					System.out.println("La Pila esta vacia");
				break;
			case 4:
				System.out.println(xCola);
				break;
			default:
				System.out.println(xCola);
				System.out.println("Opción no permitida ");
			}
		}while (opc!=5);
	}
}