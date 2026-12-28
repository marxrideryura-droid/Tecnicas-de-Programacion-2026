package semana09x02;
import java.util.HashMap;
import java.util.Map;
public class ejercicio02 {
	public static void main(String[] args) {
		Map<String, Integer> edades = new HashMap<>();
        
        edades.put("Juana", 17);
        edades.put("Carlos", 18);
        edades.put("Inez", 20);
        
        edades.put("Juana", 20);
        
        System.out.println("Edad de Ana: " + edades.get("Juana"));
        edades.put("Juana", 13);
        System.out.println(edades);
	}
}



