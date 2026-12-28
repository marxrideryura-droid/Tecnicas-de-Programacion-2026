package semana08x02;
public class ejercicio02xcolas {

    static boolean sonIdenticas(ColaCircular a, ColaCircular b) {
        if (a.tamano() != b.tamano()) return false;

        boolean iguales = true;
        int n = a.tamano();

        for (int i = 0; i < n; i++) {
            int x = a.desencolar();
            int y = b.desencolar();
            if (x != y) iguales = false;
            a.encolar(x);
            b.encolar(y);
        }
        return iguales;
    }

    public static void main(String[] args) {
        ColaCircular c1 = new ColaCircular(10);
        ColaCircular c2 = new ColaCircular(10);
        ColaCircular c3 = new ColaCircular(10);
        for (int i = 1; i <= 5; i++) {
            c1.encolar(i);
            c2.encolar(i);
            c3.encolar(i == 4 ? 99 : i);
        }
        System.out.println("c1 = " + c1);
        System.out.println("c2 = " + c2);
        System.out.println("c3 = " + c3);
        System.out.println("c1 y c2 identicas? " + sonIdenticas(c1, c2));
        System.out.println("c1 y c3 identicas? " + sonIdenticas(c1, c3));
    }
}

