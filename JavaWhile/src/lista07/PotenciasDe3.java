package lista07;

public class PotenciasDe3 {
    public static void main(String[] args) {
        int expoente = 0;
        int resultado = 1;
        while (expoente <= 15) {
            System.out.println("3^" + expoente + " = " + resultado);
            resultado *= 3;
            expoente++;
        }
    }
}