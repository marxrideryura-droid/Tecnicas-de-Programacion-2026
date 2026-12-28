package semana08x03;
import java.util.ArrayDeque;
import java.util.Deque;
public class ejercicio01xlibreria {
	public static void main(String[]args) {
	Deque<Integer>xPila=new ArrayDeque<>();
	xPila.push(1);
	xPila.push(2);
	xPila.push(3);
	xPila.push(4);
	System.out.print(xPila);
	xPila.pop();
	System.out.print(xPila);
	xPila.pop();
	System.out.print(xPila);
	}
}
//• RealizarunprogramaquepermitaemularlaTINKA
//• ImplementarcodigosenjavadePilasyColascon:ArrayDeque
//• RealizarunprogramaquepermitaemularlaColadelBancodela Nacion, donde cada Persona sale con un monto Ejm: Juan 100
//• Realizar un programa que permita emular la Pila de Trabajos, donde cada Estudiante sale con una nota Ejm: Pedro 12
