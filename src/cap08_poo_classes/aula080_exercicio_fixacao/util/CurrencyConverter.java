package cap08_poo_classes.aula080_exercicio_fixacao.util;

public class CurrencyConverter {

    public static final double IOF = 0.06;

    public static double dollarToReal(double amount, double dollarPrice) {
        return amount * dollarPrice * (1.0 + IOF);
    }

}
