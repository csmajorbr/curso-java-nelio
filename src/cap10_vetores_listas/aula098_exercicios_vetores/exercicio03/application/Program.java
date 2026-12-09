package cap10_vetores_listas.aula098_exercicios_vetores.exercicio03.application;

import cap10_vetores_listas.aula098_exercicios_vetores.exercicio03.entities.Person;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantas pessoas serao digitadas? ");
        int n = sc.nextInt();

        Person[] people = new Person[n];

        for (int i = 0; i < people.length; i++) {
            sc.nextLine();
            System.out.println("Dados da " + (i + 1) + "a pessoa:");
            System.out.print("Nome: ");
            String name = sc.nextLine();
            System.out.print("Idade: ");
            int age = sc.nextInt();
            System.out.print("Altura: ");
            double height = sc.nextDouble();
            people[i] = new Person(name, age, height);
        }

        double sum = 0.0;
        for (int i = 0; i < people.length; i++) {
            sum += people[i].getHeight();
        }

        double average = sum / n;
        System.out.printf("%nAltura media: %.2f%n", average);

        int count = 0;
        for (int i = 0; i < people.length; i++) {
            if (people[i].getAge() < 16) {
                count++;
            }
        }

        double underSixteen = (count * 100.0) / n;
        System.out.printf("Pessoas com menos de 16 anos: %.1f%%%n", underSixteen);

        for (int i = 0; i < people.length; i++) {
            if (people[i].getAge() < 16) {
                System.out.println(people[i].getName());
            }
        }

        sc.close();
    }
}
