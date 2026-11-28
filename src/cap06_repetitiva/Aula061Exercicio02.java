package cap06_repetitiva;

import java.util.Locale;
import java.util.Scanner;

public class Aula061Exercicio02 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int in = 0;
        int out = 0;
        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            if (x >= 10 && x <= 20) {
                in++;
            } else {
                out++;
            }
        }
        System.out.printf("%d in%n", in);
        System.out.printf("%d out%n", out);

        sc.close();
    }
}
