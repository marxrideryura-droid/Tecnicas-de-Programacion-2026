package semana07x01;
import java.util.Scanner;
public class actividad03x02{
    static boolean esValido(String codigo) {
        if (codigo.length() != 8 || !codigo.substring(1, 5).matches("[0-9]{4}")) {
            return false;
        }
        char categoria = codigo.charAt(0);
        int anio = Integer.parseInt(codigo.substring(1, 5));
        char estado = codigo.charAt(5);
        return (categoria == 'A' || categoria == 'B' || categoria == 'C')
                && anio >= 1980 && anio <= 2020
                && (estado == '1' || estado == '0');
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int validos = 0;
        int activosA = 0, inactivosA = 0;
        int activosB = 0, inactivosB = 0;
        int activosC = 0, inactivosC = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.print("¿Código de Producto " + i + "? ");
            String codigo = sc.nextLine();

            if (esValido(codigo)) {
                System.out.println("El Código de Producto es válido.");
                validos++;
                char categoria = codigo.charAt(0);
                boolean activo = codigo.charAt(5) == '1';
                if (categoria == 'A' && activo) {
                    activosA++;
                } else if (categoria == 'A') {
                    inactivosA++;
                } else if (categoria == 'B' && activo) {
                    activosB++;
                } else if (categoria == 'B') {
                    inactivosB++;
                } else if (activo) {
                    activosC++;
                } else {
                    inactivosC++;
                }
            } else {
                System.out.println("El Código de Producto no es válido.");
            }
        }

        System.out.println("Códigos Válidos: " + validos);
        System.out.println("Productos Activos en Categoría A: " + activosA);
        System.out.println("Productos Inactivos en Categoría A: " + inactivosA);
        System.out.println("Productos Activos en Categoría B: " + activosB);
        System.out.println("Productos Inactivos en Categoría B: " + inactivosB);
        System.out.println("Productos Activos en Categoría C: " + activosC);
        System.out.println("Productos Inactivos en Categoría C: " + inactivosC);
    }
}

