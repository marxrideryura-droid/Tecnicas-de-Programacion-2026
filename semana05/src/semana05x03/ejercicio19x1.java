package semana05x03;

public class ejercicio19x1 {
    static double loge() { return loge(1.0, 1.0, 1.0, 1); }

    static double loge(double enl, double delta, double fact, int n) {
        enl += delta;
        n++;
        fact *= n;
        delta = 1.0 / fact;
        if (enl == enl + delta) return enl;   
        return loge(enl, delta, fact, n);
    }

    public static void main(String[] args) {
        System.out.println("e = " + loge());
    }
}

