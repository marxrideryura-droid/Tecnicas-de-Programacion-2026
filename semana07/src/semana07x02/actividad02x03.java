package semana07x02;
import java.util.Random;
import java.util.Scanner;
public class actividad02x03{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random aleatorio = new Random();
        int[][] matriz = new int[8][8];

        for (int fila = 0; fila < 8; fila++) {
            for (int col = 0; col < 8; col++) {
                matriz[fila][col] = aleatorio.nextInt(100) + 1;
            }
        }
        System.out.println("MATRIZ ANTES DE INTERCAMBIAR DOS FILAS:");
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
        System.out.print("¿Fila 1? ");
        int fila1 = Integer.parseInt(sc.nextLine());
        while (fila1 < 0 || fila1 > 7) {
            System.out.println("La fila debe estar comprendida entre 0 y 7.");
            System.out.print("¿Fila 1? ");
            fila1 = Integer.parseInt(sc.nextLine());
        }
        System.out.print("¿Fila 2? ");
        int fila2 = Integer.parseInt(sc.nextLine());
        while (fila2 < 0 || fila2 > 7) {
            System.out.println("La fila debe estar comprendida entre 0 y 7.");
            System.out.print("¿Fila 2? ");
            fila2 = Integer.parseInt(sc.nextLine());
        }
        int[] auxiliar = matriz[fila1];
        matriz[fila1] = matriz[fila2];
        matriz[fila2] = auxiliar;

        System.out.println("MATRIZ DESPUÉS DE INTERCAMBIAR DOS FILAS:");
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
    }
}

