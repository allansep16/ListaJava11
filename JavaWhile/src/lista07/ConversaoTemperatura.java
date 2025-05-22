package lista07;

public class ConversaoTemperatura {
    public static void main(String[] args) {
        int celsius = 10;
        while (celsius <= 100) {
            double fahrenheit = (celsius * 1.8) + 32;
            System.out.println(celsius + "°C = " + fahrenheit + "°F");
            celsius += 10;
        }
    }
}