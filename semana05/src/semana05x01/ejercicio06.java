package semana05x01;
import java.util.Scanner;

public class ejercicio06 {

    static String formatoFecha(int dia, int mes, int anio) {
        return dia + "/" + mes + "/" + String.format("%02d", anio % 100);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Dia: ");
        int dia = sc.nextInt();
        System.out.print("Mes: ");
        int mes = sc.nextInt();
        System.out.print("Anio: ");
        int anio = sc.nextInt();

        System.out.println("Fecha: " + formatoFecha(dia, mes, anio));
    }
}

