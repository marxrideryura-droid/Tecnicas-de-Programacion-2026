package semana04x04;
public class ejercicio03x01 {

    public static double celsiusAFahrenheit(double celsius) {
        return (9.0 / 5.0) * celsius + 32;
    }

    public static void main(String[] args) {
        System.out.println("0 °C   -> " + celsiusAFahrenheit(0) + " °F");
        System.out.println("100 °C -> " + celsiusAFahrenheit(100) + " °F");
        System.out.println("37 °C  -> " + celsiusAFahrenheit(37) + " °F");
    }
}