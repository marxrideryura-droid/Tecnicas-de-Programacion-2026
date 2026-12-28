package semana09x02;
import java.util.HashSet;
import java.util.Set;
public class ejercicio01 {
	public static void main(String[] args) {    
        Set<String> numerosunicos = new HashSet<>();
        // 1. Agregar elementos
        numerosunicos.add("1");
        numerosunicos.add("3");
        numerosunicos.add("1"); // Se ignora silenciosamente por ser duplicado
        numerosunicos.add("5");
        numerosunicos.add("6");
        numerosunicos.add("1");
        numerosunicos.add("3");
        numerosunicos.add("1");
        numerosunicos.add("9");
        numerosunicos.add("10");
        numerosunicos.add("9");
        numerosunicos.add("11");
        numerosunicos.add("2");
        // 2. Verificar existencia en O(1)
        System.out.println("¿Contiene el numero 1 ?: " + numerosunicos.contains("1")); // true
        // 3. Imprimir (el orden no está garantizado)
        System.out.println("numeros registrados: " + numerosunicos);   
	}
}
