package semana07x04;

public class Libro {
	 String isbn;
	    String titulo;
	    String escritor;
	    int anio;
	    int unidades;
	    double precio;

	    public Libro(String isbn, String titulo, String escritor,
	                 int anio, int unidades, double precio) {
	        this.isbn = isbn;
	        this.titulo = titulo;
	        this.escritor = escritor;
	        this.anio = anio;
	        this.unidades = unidades;
	        this.precio = precio;
	    }

	    public String toString() {
	        return "Libro [ISBN = " + isbn
	                + ", Titulo = " + titulo
	                + ", Escritor = " + escritor
	                + ", Anio = " + anio
	                + ", Unidades = " + unidades
	                + ", Precio = " + String.format("%.2f", precio)
	                + "]";
	    }
	}