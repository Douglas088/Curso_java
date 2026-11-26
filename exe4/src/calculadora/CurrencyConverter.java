package calculadora;

public class CurrencyConverter {
    public static final double IOF = 6;

    public static double total(double valorCotacao, double quantDolar) {
        return valorCotacao * quantDolar * (1 + IOF/100);
    }
}