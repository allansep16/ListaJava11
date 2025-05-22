package lista07;

public class SomaMediaPares {
    public static void main(String[] args) {
        int numero = 50;
        int soma = 0, contador = 0;

        while (numero <= 70) {
            if (numero % 2 == 0) {
                soma += numero;
                contador++;
            }
            numero++;
        }

        double media = (double) soma / contador;
System.out.println("Soma dos pares de 50 a 70: " + soma);
        System.out.println("Média dos pares de 50 a 70: " + media);
    }
}
