package cap10_vetores_listas.aula098_exercicios_vetores.exercicio04.application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos numeros voce vai digitar? ");
        int n = sc.nextInt();

        int[] vect = new int[n];

        for (int i = 0; i < vect.length; i++) {
            System.out.print("Digite um numero: ");
            vect[i] = sc.nextInt();
        }

        int count = 0;
        System.out.println("\nNUMEROS PARES:");
        for (int i = 0; i < vect.length; i++) {
            if (vect[i] % 2 == 0) {
                System.out.printf("%d  ", vect[i]);
                count++;
            }
        }

        System.out.printf("%n%nQUANTIDADE DE PARES = %d%n", count);

        sc.close();
    }
}
