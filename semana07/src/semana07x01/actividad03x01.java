package semana07x01;
import java.util.Scanner;
public class actividad03x01 {
    static boolean esValido(String codigo) {
        if (codigo.length() != 6 || !codigo.substring(0, 4).matches("[0-9]{4}")) {
            return false;
        }
        int anio = Integer.parseInt(codigo.substring(0, 4));
        char curso = codigo.charAt(4);
        char sexo = codigo.charAt(5);
        return anio >= 1990 && anio <= 1995
                && (curso == '1' || curso == '2')
                && (sexo == 'H' || sexo == 'M');
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int validos = 0;
        int hombresPrimero = 0;
        int mujeresPrimero = 0;
        int hombresSegundo = 0;
        int mujeresSegundo = 0;

        System.out.print("¿Código de Alumno (000000 para salir)? ");
        String codigo = sc.nextLine();
        while (!codigo.equals("000000")) {
            if (esValido(codigo)) {
                System.out.println("El Código de Alumno es válido.");
                validos++;
                if (codigo.charAt(4) == '1' && codigo.charAt(5) == 'H') {
                    hombresPrimero++;
                } else if (codigo.charAt(4) == '1') {
                    mujeresPrimero++;
                } else if (codigo.charAt(5) == 'H') {
                    hombresSegundo++;
                } else {
                    mujeresSegundo++;
                }
            } else {
                System.out.println("El Código de Alumno no es válido.");
            }
            System.out.print("¿Código de Alumno (000000 para salir)? ");
            codigo = sc.nextLine();
        }

        System.out.println("Códigos Válidos: " + validos);
        System.out.println("Alumnos Hombres en Primero: " + hombresPrimero);
        System.out.println("Alumnas Mujeres en Primero: " + mujeresPrimero);
        System.out.println("Alumnos Hombres en Segundo: " + hombresSegundo);
        System.out.println("Alumnas Mujeres en Segundo: " + mujeresSegundo);
    }
}

