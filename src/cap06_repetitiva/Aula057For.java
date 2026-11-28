package cap06_repetitiva;

import java.util.Locale;
import java.util.Scanner;

public class Aula057For {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        int soma = 0;
        for (int i = 0; i < N; i++) {
            int x = sc.nextInt();
            soma += x;
        }
        System.out.printf("Soma: %d%n", soma);

        sc.close();
    }
}
