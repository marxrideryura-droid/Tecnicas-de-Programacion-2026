package semana08x02;
import java.util.Stack;

public class ejercicio01xpilas {

    static void copiarPila(Stack<Integer> origen, Stack<Integer> destino) {
        Stack<Integer> aux = new Stack<>();
        while (!origen.isEmpty()) {
            aux.push(origen.pop());         
        }
        while (!aux.isEmpty()) {
            int dato = aux.pop();
            origen.push(dato);      
            destino.push(dato);          
        }
    }

    public static void main(String[] args) {
        Stack<Integer> origen = new Stack<>();
        Stack<Integer> destino = new Stack<>();
        for (int i = 1; i <= 5; i++) origen.push(i * 10);

        copiarPila(origen, destino);

        System.out.println("Pila origen : " + origen);
        System.out.println("Pila destino: " + destino);
    }
}
    