package semana08x02;
public class ejercicio01xcolas {
    private int[] datos;
    private int frente = 0;
    private int fin = -1;
    private int cantidad = 0;

    public ColaCircular(int capacidad) {
        datos = new int[capacidad];
    }

    public boolean estaVacia() { return cantidad == 0; }
    public boolean estaLlena() { return cantidad == datos.length; }
    public int tamano()        { return cantidad; }

    public void encolar(int x) {
        if (estaLlena()) throw new RuntimeException("Cola llena");
        fin = (fin + 1) % datos.length;   
        datos[fin] = x;
        cantidad++;
    }

    public int desencolar() {
        if (estaVacia()) throw new RuntimeException("Cola vacia");
        int x = datos[frente];
        frente = (frente + 1) % datos.length;
        cantidad--;
        return x;
    }

    public int frente() {
        if (estaVacia()) throw new RuntimeException("Cola vacia");
        return datos[frente];
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < cantidad; i++) {
            sb.append(datos[(frente + i) % datos.length]);
            if (i < cantidad - 1) sb.append(", ");
        }
        return sb.append("]").toString();
    }
}