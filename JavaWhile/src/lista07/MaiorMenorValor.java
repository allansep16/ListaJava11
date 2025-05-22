package lista07;

 import java.util.Scanner;
 public class MaiorMenorValor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numero, maior = Integer.MIN_VALUE, menor = Integer.MAX_VALUE;

        while (true) {
            System.out.print("Digite um número (negativo para sair): ");
            numero = scanner.nextInt();

            if (numero < 0) break;

            if (numero > maior) maior = numero;
            if (numero < menor) menor = numero;
        }

        System.out.println("Maior número informado: " + maior);
        System.out.println("Menor número informado: " + menor);
        scanner.close();
    }
}