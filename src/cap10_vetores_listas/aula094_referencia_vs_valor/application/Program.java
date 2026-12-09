package cap10_vetores_listas.aula094_referencia_vs_valor.application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int p;
        p = 10;
        System.out.println(p);

        sc.close();
    }
}
