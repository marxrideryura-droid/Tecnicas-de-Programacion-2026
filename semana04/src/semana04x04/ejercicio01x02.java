package semana04x04;
public class ejercicio01x02 {

    public static char positivoNegativo(int numero) {
        if (numero > 0) {
            return 'P';
        } else {
            return 'N';
        }
    }

    public static void main(String[] args) {
        System.out.println("5  -> " + positivoNegativo(5));
        System.out.println("0  -> " + positivoNegativo(0));
        System.out.println("-3 -> " + positivoNegativo(-3));
    }
}