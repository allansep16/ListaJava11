package lista07;

import java.util.Scanner;

public class AreaResidencia {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String resposta;
        double areaTotal = 0;

        do {
            System.out.print("Nome do cômodo: ");
            String comodo = scanner.next();

            System.out.print("Largura do " + comodo + ": ");
            double largura = scanner.nextDouble();

            System.out.print("Comprimento do " + comodo + ": ");
            double comprimento = scanner.nextDouble();

            double area = largura * comprimento;
            areaTotal += area;

            System.out.println("Área do " + comodo + ": " + area + " m²");

            System.out.print("Deseja continuar (SIM/NAO)? ");
            resposta = scanner.next().toUpperCase();
        } while (!resposta.equals("NAO"));

        System.out.println("Área total da residência: " + areaTotal + " m²");
        scanner.close();
    }
}
