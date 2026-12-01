package cap08_poo_classes.aula080_exercicio_fixacao.application;

import cap08_poo_classes.aula080_exercicio_fixacao.util.CurrencyConverter;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("What is the dollar price? ");
        double dollarPrice = sc.nextDouble();

        System.out.print("\nHow many dollars will be bought? ");
        double amount = sc.nextDouble();
        double result = CurrencyConverter.dollarToReal(amount, dollarPrice);

        System.out.printf("\nAmount to be paid in reais = %.2f%n", result);

        sc.close();
    }
}
