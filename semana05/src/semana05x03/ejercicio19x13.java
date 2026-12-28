package semana05x03;

public class ejercicio19x13 {

	    static void hanoi(int n, char origen, char aux, char destino) {
	        if (n <= 0) return;
	        do {
	            hanoi(n - 1, origen, destino, aux);   
	            System.out.println("Mover disco " + n + " de " + origen + " a " + destino);
	            n--;                                 
	            char t = origen; origen = aux; aux = t;  
	        } while (n > 0);
	    }

	    public static void main(String[] args) {
	        hanoi(3, 'A', 'B', 'C');
	    }
	}


