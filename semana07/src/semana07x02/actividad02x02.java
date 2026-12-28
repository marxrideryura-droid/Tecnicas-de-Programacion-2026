package semana07x02;
import java.util.Random;

public class actividad02x02 {

    public static void main(String[] args) {
        Random aleatorio = new Random();
        int[][] matriz = new int[8][8];

        for (int fila = 0; fila < 8; fila++) {
            for (int col = 0; col < 8; col++) {
                matriz[fila][col] = aleatorio.nextInt(100) + 1;
            }
        }

        System.out.println("MATRIZ:");
        for (int fila = 0; fila < 8; fila++) {
            String linea = "[";
            for (int col = 0; col < 8; col++) {
                linea = linea + String.format("%3d", matriz[fila][col]);
                if (col < 7) {
                    linea = linea + ", ";
                }
            }
            System.out.println(linea + "]");
        }

        for (int fila = 0; fila < 8; fila++) {
            int suma = 0;
            for (int col = 0; col < 8; col++) {
                suma = suma + matriz[fila][col];
            }
            System.out.println("Suma de Fila " + fila + ": " + suma);
        }

        for (int col = 0; col < 8; col++) {
            int suma = 0;
            for (int fila = 0; fila < 8; fila++) {
                suma = suma + matriz[fila][col];
            }
            System.out.println("Suma de Columna " + col + ": " + suma);
        }
    }
}

