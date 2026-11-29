package cap07_outros_topicos;

import java.util.Scanner;

public class Aula065Bitwise02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int mask = 0b100000;
        // int mask = 32;
        // para se representar números binários usa-se o 0b antes do número
        if ((n & mask) != 0) {
            System.out.println("6th bit is true!");
        } else {
            System.out.println("6th bit is false!");
        }

        sc.close();
    }
}
