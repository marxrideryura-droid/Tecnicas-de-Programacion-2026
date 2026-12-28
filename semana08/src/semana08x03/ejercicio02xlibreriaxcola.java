package semana08x03;
import java.util.LinkedList;
import java.util.Queue;
public class ejercicio02xlibreriaxcola {
	public static void main (String[]args) {
		Queue<Integer> xCola=new LinkedList<>();
		xCola.offer(1);
		xCola.offer(2);
		xCola.offer(3);
		xCola.offer(4);
		System.out.print(xCola);
		xCola.poll();
		System.out.print(xCola);
		xCola.poll();
		System.out.print(xCola);
	}
}
