package semana07x04;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Random;
import java.util.Scanner;

public class actividad01 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Random r = new Random();
		ArrayList<Integer> xA = new ArrayList<>();
		LinkedList<Integer> xB = new LinkedList<>();

		System.out.println("¿Cantidad de Números Enteros? ");
		int n = sc.nextInt();
		System.out.println("Se van a generar " + n + " números enteros.");

		System.out.println("Insertando:");
		for (int i = 0; i < n; i++) {
			int num = r.nextInt(11) + 10; // entre 10 y 20
			xA.add(num);
			xB.add(num);
			System.out.print(num + " * ");
		}
		System.out.println();

		System.out.println("Lista Vector (con Iterador):");
		Iterator<Integer> it = xA.iterator();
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
		Iterator<Integer> it2 = xB.iterator();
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
