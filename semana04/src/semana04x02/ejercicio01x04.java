package semana04x02;
public class ejercicio01x04 {

    public static int elevar(int base, int exponente) {
        int resultado = 1;
        for (int i = 1; i <= exponente; i++) {
            resultado *= base;
        }
        return resultado;
    }

    public static void main(String[] args) {
        for (int base = 1; base <= 9; base++) {
            for (int exp = 2; exp <= 6; exp++) {
                int pot = elevar(base, exp);
                System.out.print(base + "^" + exp + " = " + pot);
                if (exp < 6) {
                    System.out.print(", ");
                }
            }
            System.out.println();
        }
    }
}

