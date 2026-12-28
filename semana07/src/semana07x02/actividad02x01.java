package semana07x02;
import java.util.Scanner;
public class actividad02x01 {
	
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[4][4];

        for (int fila = 0; fila < 4; fila++) {
            for (int col = 0; col < 4; col++) {
                System.out.print("¿Número Entero (" + fila + "," + col + ")? ");
                matriz[fila][col] = Integer.parseInt(sc.nextLine());
            }
        }

        System.out.println("MATRIZ:");
        for (int fila = 0; fila < 4; fila++) {
            String linea = "[";
            for (int col = 0; col < 4; col++) {
                linea = linea + matriz[fila][col];
                if (col < 3) {
                    linea = linea + ", ";
                }
            }
            System.out.println(linea + "]");
        }

        int minimo = matriz[0][0];
        int filaMin = 0;
        int colMin = 0;
        int maximo = matriz[0][0];
        int filaMax = 0;
        int colMax = 0;

        for (int fila = 0; fila < 4; fila++) {
            for (int col = 0; col < 4; col++) {
                if (matriz[fila][col] < minimo) {
                    minimo = matriz[fila][col];
                    filaMin = fila;
                    colMin = col;
                }
                if (matriz[fila][col] > maximo) {
                    maximo = matriz[fila][col];
                    filaMax = fila;
                    colMax = col;
                }
            }
        }

        System.out.println("Mínimo: " + minimo);
        System.out.println("Primera Posición del Mínimo: (" + filaMin + "," + colMin + ")");
        System.out.println("Máximo: " + maximo);
        System.out.println("Primera Posición del Máximo: (" + filaMax + "," + colMax + ")");
    }
}

