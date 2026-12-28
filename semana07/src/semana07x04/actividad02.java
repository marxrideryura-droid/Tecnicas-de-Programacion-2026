package semana07x04;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Random;
import java.util.Scanner;
 
public class actividad02 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Random r = new Random();
		ArrayList<String> xA = new ArrayList<>();
		LinkedList<String> xB = new LinkedList<>();
		String[] palabras = { "secuencial", "aleatorio", "letra", "número", "frío", "calor",
				"alto", "bajo", "dibujo", "redacción", "grande", "pequeño", "montaña", "rio" };
 
		System.out.println("¿Cantidad de Cadenas de Caracteres? ");
		int n = sc.nextInt();
		System.out.println("Se van a generar " + n + " cadenas de caracteres.");
 
		System.out.println("Insertando:");
		for (int i = 0; i < n; i++) {
			String p = palabras[r.nextInt(palabras.length)];
			xA.add(p);
			xB.add(p);
			System.out.print(p + " * ");
		}
		System.out.println();
 
		System.out.println("Lista Vector (con Iterador):");
		Iterator<String> it = xA.iterator();
		while (it.hasNext()) {
			System.out.print(it.next() + " ");
		}
		System.out.println();
 
		System.out.println("Lista Vector (por Posición):");
		for (int i = 0; i < xA.size(); i++) {
			System.out.print(xA.get(i) + " ");
		}
		System.out.println();
 
		System.out.println("Lista Vector (toString):");
		System.out.println(xA);
 
		System.out.println("Lista Enlazada (con Iterador):");
		Iterator<String> it2 = xB.iterator();
		while (it2.hasNext()) {
			System.out.print(it2.next() + " ");
		}
		System.out.println();
 
		System.out.println("Lista Enlazada (por Posición):");
		for (int i = 0; i < xB.size(); i++) {
			System.out.print(xB.get(i) + " ");
		}
		System.out.println();
 
		System.out.println("Lista Enlazada (toString):");
		System.out.println(xB);
	}
}