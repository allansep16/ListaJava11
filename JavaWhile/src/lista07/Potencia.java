package lista07;

import java.util.Scanner;

public class Potencia {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite a base: ");
        int base = scanner.nextInt();
        System.out.print("Digite o expoente: ");
        int expoente = scanner.nextInt();
        int resultado = 1;
        int i = 0;
        while (i < expoente) {
            resultado *= base;
            i++;
        }
        System.out.println(base + "^" + expoente + " = " + resultado);
        scanner.close();
    }
}
