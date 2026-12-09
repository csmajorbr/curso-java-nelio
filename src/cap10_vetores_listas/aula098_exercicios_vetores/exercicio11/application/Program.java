package cap10_vetores_listas.aula098_exercicios_vetores.exercicio11.application;

import cap10_vetores_listas.aula098_exercicios_vetores.exercicio11.entities.Person;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantas pessoas serao digitadas? ");
        int n = sc.nextInt();
        Person[] persons = new Person[n];

        for (int i = 0; i < persons.length; i++) {
            System.out.print("Altura da " + (i + 1) + "a pessoa: ");
            double height = sc.nextDouble();
            System.out.print("Genero da " + (i + 1) + "a pessoa: ");
            char gender = sc.next().charAt(0);
            persons[i] = new Person(height, gender);
        }

        double minHeight = persons[0].getHeight();
        for (int i = 1; i < persons.length; i++) {
            if (persons[i].getHeight() < minHeight) {
                minHeight = persons[i].getHeight();
            }
        }
        System.out.printf("Menor altura = %.2f%n", minHeight);

        double maxHeight = persons[0].getHeight();
        for (int i = 1; i < persons.length; i++) {
            if (persons[i].getHeight() > maxHeight) {
                maxHeight = persons[i].getHeight();
            }
        }
        System.out.printf("Maior altura = %.2f%n", maxHeight);

        double sumWomenHeight = 0.0;
        int countWomen = 0;
        int countMen = 0;
        for (int i = 0; i < persons.length; i++) {
            if (persons[i].getGender() == 'F') {
                countWomen++;
                sumWomenHeight += persons[i].getHeight();
            } else {
                countMen++;
            }
        }

        if (countWomen != 0) {
            double averageWomenHeight = sumWomenHeight / countWomen;
            System.out.printf("Media das alturas das mulheres = %.2f%n", averageWomenHeight);
        } else {
            System.out.println("Nao ha mulheres");
        }

        System.out.printf("Numero de homens = %d%n", countMen);

        sc.close();
    }
}
