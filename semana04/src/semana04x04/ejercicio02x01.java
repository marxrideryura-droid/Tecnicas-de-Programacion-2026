package semana04x04;
public class ejercicio02x01 {

    public static boolean esDivisor(int a, int b) {
        if (a == 0 && b == 0) {
            return false;
        }
        if (a != 0 && b % a == 0) {
            return true;
        }
        if (b != 0 && a % b == 0) {
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println("3 y 9 -> " + esDivisor(3, 9));
        System.out.println("8 y 2 -> " + esDivisor(8, 2));
        System.out.println("4 y 7 -> " + esDivisor(4, 7));
    }
}