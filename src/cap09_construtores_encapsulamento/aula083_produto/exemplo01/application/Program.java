package cap09_construtores_encapsulamento.aula083_produto.exemplo01.application;

import cap09_construtores_encapsulamento.aula083_produto.exemplo01.entities.Product;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter product data:");

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Price: ");
        double price = sc.nextDouble();

        System.out.print("Quantity in stock: ");
        int quantity = sc.nextInt();

        Product product = new Product(name, price, quantity);

        System.out.println("\nProduct data: " + product);

        System.out.print("\nEnter the number of products to be added in stock: ");
        int productsAdded = sc.nextInt();
        product.addProducts(productsAdded);
        System.out.println("\nUpdated data: " + product);

        System.out.print("\nEnter the number of products to be removed from stock: ");
        int productsRemoved = sc.nextInt();
        product.removeProducts(productsRemoved);
        System.out.println("\nUpdated data: " + product);

        sc.close();
    }
}
