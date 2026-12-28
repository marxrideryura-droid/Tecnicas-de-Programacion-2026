package semana10;

public class ejercicio02 {

    public static void busquedaLineal(int[] xVector, int origen) {
        int contador = 0;

        for (int i = 0; i < xVector.length; i++) {
            if (xVector[i] == origen) {
                System.out.print("xA["+i+"],");
                contador++;
            }
        }

        if (contador == 0)
            System.out.println("No encontrado");
    }

    public static void main(String[] args) {
        int[] xA = {8, -5, 8, 3, 8, 7, 4, 8, 1, 8, 9, 8};

        System.out.print("Indices Encontrados: ");
        busquedaLineal(xA, 8);
    }
}