import calculadora.CurrencyConverter;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Qual a cotação do dólar?");
        double valorCotacao = input.nextDouble();

        System.out.println("Quantos dólares serão comprados?");
        double quantDolar = input.nextDouble();

        double total = CurrencyConverter.total(valorCotacao, quantDolar);
        System.out.println("Valor a ser pago em reais " + total);

        input.close();

    }

}