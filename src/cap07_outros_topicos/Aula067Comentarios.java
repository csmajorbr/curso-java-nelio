package cap07_outros_topicos;

import java.util.Locale;
import java.util.Scanner;

/*
Este programa calcula as raízes de uma equação do segundo grau

Os valores dos coeficientes devem ser digitados um por linha
 */
public class Aula067Comentarios {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double a, b, c, delta;
        double x1, x2;

        System.out.println("Digite os valores dos coeficientes: ");
        a = sc.nextDouble();
        b = sc.nextDouble();
        c = sc.nextDouble();

        delta = b * b - 4 * a * c; // calculo do valor de delta

        if (a == 0 || delta < 0) {
            System.out.println("ERRO: Delta negativo ou divisão por zero!");
        } else {
            x1 = (-b - Math.sqrt(delta)) / (2 * a);
            x2 = (-b + Math.sqrt(delta)) / (2 * a);

            System.out.printf("x1: %.2f%n", x1);
            System.out.printf("x2: %.2f%n", x2);
        }

        sc.close();
    }
}
