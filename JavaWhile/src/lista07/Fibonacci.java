package lista07;

 public class Fibonacci {
 public static void main(String[] args) {
        int termo1 = 1, termo2 = 1, contador = 3;
        System.out.print(termo1 + ", " + termo2);
        while (contador <= 15) {
            int proximo = termo1 + termo2;
            System.out.print(", " + proximo);
            termo1 = termo2;
            termo2 = proximo;
            contador++;
        }
        System.out.println();
    }
}
