package semana05x01;
import java.util.Scanner;

public class ejercicio15 {

    static String diaSemana(char letra) {
        switch (Character.toUpperCase(letra)) {
            case 'L': return "Lunes";
            case 'M': return "Martes o Miercoles";
            case 'J': return "Jueves";
            case 'V': return "Viernes";
            case 'S': return "Sabado";
            case 'D': return "Domingo";
            default: return "Letra no valida";
        }
    }

    static boolean bisiesto(int anio) {
        return (anio % 4 == 0 && anio % 100 != 0) || anio % 400 == 0;
    }

    static int diasDelMes(int mes, int anio) {
        switch (mes) {
            case 2:
                if (bisiesto(anio))
                    return 29;
                else
                    return 28;
            case 4:
            case 6:
            case 9:
            case 11:
                return 30;
            default:
                return 31;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("a) Ingrese la letra inicial del dia: ");
        char letra = sc.next().charAt(0);
        System.out.println("Dia: " + diaSemana(letra));

        System.out.print("b) Ingrese el mes (1-12): ");
        int mes = sc.nextInt();
        System.out.print("   Ingrese el año: ");
        int anio = sc.nextInt();

        if (mes >= 1 && mes <= 12)
            System.out.println("Dias del mes: " + diasDelMes(mes, anio));
        else
            System.out.println("Mes no valido");
    }
}

