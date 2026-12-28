package semana10x02;
import java.util.Arrays;
public class ejercicio02 {

	public static int busqBinaria(int[] xVector, int origen, boolean primero) {
	    int bajo = 0;
	    int alto = xVector.length - 1;
	    int resultado = -1;
	    while (bajo <= alto) {
	        int medio = (bajo + alto) / 2;
	        if (xVector[medio] == origen) {
	            resultado = medio;       
	            if (primero) {
	                alto = medio - 1;    
	            } else {
	                bajo = medio + 1;     
	            }
	        } else if (xVector[medio] < origen) {
	        	bajo = medio + 1;
	        } else {
	        	alto = medio - 1;
	        }
	    }
	    return resultado;
	}

	public static void main(String[] args) {
		int[] xA = {-5,-1,2,3,3,3,3,3,7,8,9,14};
		System.out.println(Arrays.toString(xA));
		int buscado = 3;

		int inicio = busqBinaria(xA, buscado, true);
		int fin = busqBinaria(xA, buscado, false);

		if (inicio != -1) {
			System.out.print("encontrados en: ");
			for (int i = inicio; i <= fin; i++) {
				System.out.print("xA[" + i + "] ");
			}
		} else {
			System.out.println("NO Encontrado");
		}
	}
}