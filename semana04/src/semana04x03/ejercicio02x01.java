package semana04x03;
public class ejercicio02x01 {
	private static int[] poblarArreglo(int longitud) {
		int[]arreglo = new int[longitud];
		
		for (int i = 0; i < longitud; i++) {
			arreglo[i] = i;
		}
		return arreglo;
	}
	public static void ejecucionConstante(int longitud) {
		int []arreglo = poblarArreglo(longitud);
        long inicio = System.nanoTime();

        int primero = arreglo[0];

        double tiempoTranscurrido = (System.nanoTime() - inicio) / 1_000_000.0;

        System.out.printf("O(1) -> Tiempo: %.4f ms | Elementos: %d | Operaciones: 1%n",
                tiempoTranscurrido, longitud);
    }

    public static int ejecucionLogaritmica(int[] arreglo, int paso) {
        long inicio = System.nanoTime();
        int contador = 0;

        for (int i = 1; i < arreglo.length; i *= paso) {
            contador++;
        }

        double tiempoTranscurrido = (System.nanoTime() - inicio) / 1_000_000.0;

        System.out.printf("O(log n) -> Tiempo: %.4f ms | Elementos: %d | Operaciones: %d%n",
                tiempoTranscurrido, arreglo.length, contador);

        return contador;
    }

    public static int ejecucionLineal(int[] arreglo) {
        long inicio = System.nanoTime();
        int contador = 0;

        for (int i = 0; i < arreglo.length; i++) {
            contador++;
        }

        double tiempoTranscurrido = (System.nanoTime() - inicio) / 1_000_000.0;

        System.out.printf("O(n) -> Tiempo: %.4f ms | Elementos: %d | Operaciones: %d%n",
                tiempoTranscurrido, arreglo.length, contador);

        return contador;
    }

    public static int ejecucionCuadratica(int[] arreglo) {
        long inicio = System.nanoTime();
        int contador = 0;

        for (int i = 0; i < arreglo.length; i++) {
            for (int j = 0; j < arreglo.length; j++) {
                contador++;
            }
        }

        double tiempoTranscurrido = (System.nanoTime() - inicio) / 1_000_000.0;

        System.out.printf("O(n²) -> Tiempo: %.4f ms | Elementos: %d | Operaciones: %d%n",
                tiempoTranscurrido, arreglo.length, contador);

        return contador;
    }

    public static void main(String[] args) {

        System.out.println("PRUEBAS DE COMPLEJIDAD TEMPORAL");

        int n = 5000;

        int[] arreglo = poblarArreglo(n);

        ejecucionConstante(n);
        ejecucionLogaritmica(arreglo, 2);
        ejecucionLineal(arreglo);
        ejecucionCuadratica(arreglo);
    }
}
		