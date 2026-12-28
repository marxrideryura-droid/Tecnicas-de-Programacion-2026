package semana09x02;
import java.util.Scanner;
import java.util.ArrayList;
public class examen01 {

    static class Busqueda {
        String texto, url, tipo;
        Busqueda(String texto, String url, String tipo) {
            this.texto = texto;
            this.url = url;
            this.tipo = tipo;
        }

        @Override
        public String toString() {
            return texto + ", " + url + ", " + tipo + ".";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Busqueda> pila = new ArrayList<>();
        int op = 0;

        do {
            System.out.println("1. Buscar");
            System.out.println("2. Ver historial");
            System.out.println("3. Salir");
            System.out.print("Opción: ");

            try {
                op = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número válido.");
                op = 0;
                continue;
            }

            if (op == 1) {
                System.out.print("URL: ");
                String url = sc.nextLine();
                System.out.print("Texto: ");
                String texto = sc.nextLine();
                System.out.print("Tipo: ");
                String tipo = sc.nextLine();
            
                pila.add(new Busqueda(texto, url, tipo));
                
            } else if (op == 2) {
                if (pila.isEmpty()) {
                    System.out.println("Historial vacío.");
                } else {
                   
                    for (int i = pila.size() - 1; i >= 0; i--) {
                        System.out.println(pila.get(i));
                    }
                }
            } else if (op != 3) {
                System.out.println("Opción no válida.");
            }
        } while (op != 3);
44tyfnb  
        System.out.println("Programa finalizado.");
        sc.close();
    }
}