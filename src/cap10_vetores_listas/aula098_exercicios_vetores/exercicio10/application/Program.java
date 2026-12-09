package cap10_vetores_listas.aula098_exercicios_vetores.exercicio10.application;

import cap10_vetores_listas.aula098_exercicios_vetores.exercicio10.entities.Student;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos alunos serao digitados? ");
        int n = sc.nextInt();

        Student[] students = new Student[n];
        for (int i = 0; i < students.length; i++) {
            sc.nextLine();
            System.out.println("Digite nome, primeira e segunda nota do " + (i + 1) + "o aluno:");
            String name = sc.nextLine();
            double firstGrade = sc.nextDouble();
            double secondGrade = sc.nextDouble();
            students[i] = new Student(name, firstGrade, secondGrade);
        }

        System.out.println("Alunos aprovados:");
        for (int i = 0; i < students.length; i++) {
            double average = students[i].getAverage();
            if (average >= 6.0) {
                System.out.println(students[i].getName());
            }
        }

        sc.close();
    }
}
