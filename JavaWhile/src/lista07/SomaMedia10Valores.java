package lista07;

import java.util.Scanner;

public class SomaMedia10Valores {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int contador = 0;
        double soma = 0;

        while (contador < 10) {
            System.out.print("Digite o " + (contador + 1) + "º número: ");
            double numero = scanner.nextDouble();
            soma += numero;
            contador++;
        }

        double media = soma / 10;
        System.out.println("Soma dos valores: " + soma);
        System.out.println("Média dos valores: " + media);
        scanner.close();
    }
}
