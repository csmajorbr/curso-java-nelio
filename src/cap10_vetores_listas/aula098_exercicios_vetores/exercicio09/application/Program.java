package cap10_vetores_listas.aula098_exercicios_vetores.exercicio09.application;

import cap10_vetores_listas.aula098_exercicios_vetores.exercicio09.entities.Person;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantas pessoas voce vai digitar? ");
        int n = sc.nextInt();
        Person[] vect = new Person[n];

        for (int i = 0; i < vect.length; i++) {
            sc.nextLine();
            System.out.println("Dados da " + (i + 1) + "a pessoa:");
            System.out.print("Nome: ");
            String name = sc.nextLine();
            System.out.print("Idade: ");
            int age = sc.nextInt();
            vect[i] = new Person(name, age);
        }

        int olderAge = vect[0].getAge();
        String olderName = vect[0].getName();
        for (int i = 1; i < vect.length; i++) {
            if (vect[i].getAge() > olderAge) {
                olderAge = vect[i].getAge();
                olderName = vect[i].getName();
            }
        }

        System.out.printf("PESSOA MAIS VELHA: %s%n", olderName);

        sc.close();
    }
}
