package semana07x01;
import java.util.*;

public class actividad01x01 {
    // Devuelve n numeros distintos del 1 al 48 (sin repetir los de 'excluir')
    static ArrayList<Integer> sortear(int n, List<Integer> excluir) {
        ArrayList<Integer> l = new ArrayList<>();
        while (l.size() < n) {
            int x = new Random().nextInt(48) + 1;
            if (!l.contains(x) && !excluir.contains(x)) l.add(x);
        }
        Collections.sort(l);
        return l;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> jugada = new ArrayList<>();
        System.out.println("LA TINKA - Elija 6 numeros distintos del 1 al 48 (0 = al azar)");
        while (jugada.size() < 6) {
            System.out.print("Numero " + (jugada.size() + 1) + ": ");
            int n = sc.nextInt();
            if (n == 0) { jugada = sortear(6, new ArrayList<>()); break; }
            if (n < 1 || n > 48 || jugada.contains(n)) System.out.println("  Invalido o repetido");
            else jugada.add(n);
        }
        ArrayList<Integer> sorteo = sortear(6, new ArrayList<>());
        int boliyapa = sortear(1, sorteo).get(0);
        int aciertos = 0;
        for (int n : jugada) if (sorteo.contains(n)) aciertos++;

        System.out.println("Su jugada: " + jugada);
        System.out.println("Sorteo   : " + sorteo + "  Boliyapa: " + boliyapa);
        System.out.println("Aciertos : " + aciertos + (jugada.contains(boliyapa) ? " + Boliyapa" : ""));
        System.out.println(aciertos >= 3 ? "¡Ganaste un premio!" : "Sin premio, siga participando.");
    }
}