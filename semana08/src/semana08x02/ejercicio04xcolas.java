package semana08x02;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

public class ejercicio04xcolas {

    static class Cliente {
        int id;
        int carrito;
        int turnosCompra;
        Cliente(int id) { this.id = id; }
    }

    public static void main(String[] args) {
        Random rnd = new Random();
        final int TURNOS = 40;

        Queue<Integer> carritos = new LinkedList<>();            
        for (int i = 1; i <= 25; i++) carritos.add(i);

        Queue<Cliente> esperaCarrito = new LinkedList<>();      
        LinkedList<Cliente> comprando = new LinkedList<>();      
        Queue<Cliente>[] cajas = new Queue[3];
        for (int i = 0; i < 3; i++) cajas[i] = new LinkedList<>();

        int siguienteId = 1;

        for (int t = 1; t <= TURNOS; t++) {

            int llegan = rnd.nextInt(4);
            for (int i = 0; i < llegan; i++) esperaCarrito.add(new Cliente(siguienteId++));

            while (!esperaCarrito.isEmpty() && !carritos.isEmpty()) {
                Cliente c = esperaCarrito.poll();
                c.carrito = carritos.poll();
                c.turnosCompra = 1 + rnd.nextInt(5);
                comprando.add(c);
            }


            for (int i = comprando.size() - 1; i >= 0; i--) {
                Cliente c = comprando.get(i);
                c.turnosCompra--;
                if (c.turnosCompra == 0) {
                    comprando.remove(i);
                    int menor = 0;
                    for (int k = 1; k < 3; k++) {
                        if (cajas[k].size() < cajas[menor].size()) menor = k;
                    }
                    cajas[menor].add(c);
                }
            }

            for (int k = 0; k < 3; k++) {
                if (!cajas[k].isEmpty()) {
                    Cliente c = cajas[k].poll();
                    carritos.add(c.carrito);
                }
            }

           System.out.println("Turno " + t + " | llegan: " + llegan
                    + " | sin carrito: " + esperaCarrito.size()
                    + " | comprando: " + comprando.size()
                    + " | carritos libres: " + carritos.size()
                    + " | cajas: " + cajas[0].size() + "-" + cajas[1].size() + "-" + cajas[2].size());
        }
    }
}