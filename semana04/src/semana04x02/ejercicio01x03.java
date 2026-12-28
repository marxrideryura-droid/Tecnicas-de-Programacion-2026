package semana04x02;
import java.util.Scanner;
public class ejercicio01x03 {
 
    static int invertir(int n) {
        int invertido = 0;
        while (n > 0) {
            int digito = n % 10;
            invertido = invertido * 10 + digito;
            n = n / 10;
        }
        return invertido;
    } 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("¿Número Inicial? ");
        int inicial = sc.nextInt();
        System.out.print("¿Número Final? ");
        int fin = sc.nextInt();
 
        if (inicial <= 0 || fin <= 0) {
            System.out.println("Los dos números deben ser positivos.");
        } else if (inicial > fin) {
            System.out.println("El número inicial debe ser menor o igual que el número final.");
        } else {
            int contador = 0;
            for (int i = inicial; i <= fin; i++) {
                if (i == invertir(i)) {
                    System.out.print(i + " ");
                    contador++;
                }
            }
            System.out.println("\nNúmero de Capicúas: " + contador);
        }
    }
}

