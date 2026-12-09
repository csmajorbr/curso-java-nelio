package cap10_vetores_listas.aula098_exercicios_vetores.exercicio08.application;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos elementos vai ter o vetor? ");
        int n = sc.nextInt();
        int[] vect = new int[n];

        for (int i = 0; i < vect.length; i++) {
            System.out.print("Digite um numero: ");
            vect[i] = sc.nextInt();
        }

        int count = 0;
        double sum = 0.0;
        for (int i = 0; i < vect.length; i++) {
            if (vect[i] % 2 == 0) {
                sum += vect[i];
                count++;
            }
        }

        if (count != 0) {
            double average = sum / count;
            System.out.printf("MEDIA DOS PARES = %.1f%n", average);
        } else {
            System.out.println("NENHUM NUMERO PAR");
        }

        sc.close();
    }
}
