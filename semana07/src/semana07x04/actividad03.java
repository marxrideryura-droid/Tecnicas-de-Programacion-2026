package semana07x04;
 
import java.util.ArrayList;
import java.util.Scanner;
 
public class actividad03 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<Libro> lista = new ArrayList<>();
		int op;
 
		do {
			System.out.println();
			System.out.println("0) Salir del programa.");
			System.out.println("1) Insertar un libro en la lista.");
			System.out.println("2) Eliminar un libro, por ISBN, de la lista.");
			System.out.println("3) Consultar un libro, por ISBN, de la lista.");
			System.out.println("4) Consultar todos los libros de la lista.");
			System.out.println("5) Consultar todos los libros, por precio descendente.");
			System.out.println("6) Consultar varios libros, por escritor, de la lista.");
			System.out.print("Opción: ");
			op = Integer.parseInt(sc.nextLine().trim());
 
			if (op == 1) {
				System.out.print("ISBN: ");
				String isbn = sc.nextLine();
				System.out.print("Título: ");
				String titulo = sc.nextLine();
				System.out.print("Escritor: ");
				String escritor = sc.nextLine();
				System.out.print("Año de publicación: ");
				int anio = Integer.parseInt(sc.nextLine().trim());
				System.out.print("Número de unidades: ");
				int unidades = Integer.parseInt(sc.nextLine().trim());
				System.out.print("Precio: ");
				String textoPrecio = sc.nextLine().trim().replace(",", ".");
				double precio = Double.parseDouble(textoPrecio);
 
				boolean existe = false;
				for (int i = 0; i < lista.size(); i++) {
					if (lista.get(i).isbn.equals(isbn)) {
						existe = true;
					}
				}
				if (existe) {
					System.out.println("Ya existe otro libro con ese ISBN en la lista.");
				} else {
					lista.add(new Libro(isbn, titulo, escritor, anio, unidades, precio));
					System.out.println("Se ha insertado el libro en la lista.");
				}
 
			} else if (op == 2) {
				System.out.print("ISBN del libro a eliminar: ");
				String isbn = sc.nextLine();
				int pos = -1;
				for (int i = 0; i < lista.size(); i++) {
					if (lista.get(i).isbn.equals(isbn)) {
						pos = i;
					}
				}
				if (pos == -1) {
					System.out.println("No existe ningún libro con ese ISBN en la lista.");
				} else {
					lista.remove(pos);
					System.out.println("Se ha eliminado el libro de la lista.");
				}
 
			} else if (op == 3) {
				System.out.print("ISBN del libro a consultar: ");
				String isbn = sc.nextLine();
				int pos = -1;
				for (int i = 0; i < lista.size(); i++) {
					if (lista.get(i).isbn.equals(isbn)) {
						pos = i;
					}
				}
				if (pos == -1) {
					System.out.println("No existe ningún libro con ese ISBN en la lista.");
				} else {
					System.out.println(lista.get(pos));
				}
 
			} else if (op == 4) {
				if (lista.size() == 0) {
					System.out.println("La lista está vacía.");
				} else {
					for (int i = 0; i < lista.size(); i++) {
						System.out.println("(" + i + ") " + lista.get(i));
					}
					System.out.println("Se han consultado " + lista.size() + " libros de la lista.");
				}
 
			} else if (op == 5) {
				if (lista.size() == 0) {
					System.out.println("La lista está vacía.");
				} else {
					
					ArrayList<Libro> copia = new ArrayList<>(lista);
					for (int i = 0; i < copia.size() - 1; i++) {
						for (int j = 0; j < copia.size() - 1 - i; j++) {
							if (copia.get(j).precio < copia.get(j + 1).precio) {
								Libro aux = copia.get(j);
								copia.set(j, copia.get(j + 1));
								copia.set(j + 1, aux);
							}
						}
					}
					for (int i = 0; i < copia.size(); i++) {
						System.out.println("(" + i + ") " + copia.get(i));
					}
					System.out.println("Se han consultado " + copia.size() + " libros de la lista.");
				}
 
			} else if (op == 6) {
				System.out.print("Escritor: ");
				String escritor = sc.nextLine();
				int cont = 0;
				for (int i = 0; i < lista.size(); i++) {
					if (lista.get(i).escritor.equals(escritor)) {
						System.out.println(lista.get(i));
						cont++;
					}
				}
				if (cont == 0) {
					System.out.println("No existe ningún libro con ese escritor en la lista.");
				} else {
					System.out.println("Se han consultado " + cont + " libros de la lista.");
				}
 
			} else if (op != 0) {
				System.out.println("La opción de menú debe estar comprendida entre 0 y 6.");
			}
		} while (op != 0);
	}
}