package cap09_construtores_encapsulamento.aula087_getters_setters.application;

import cap09_construtores_encapsulamento.aula087_getters_setters.entities.Product;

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

        Product product = new Product(name, price);

        product.setName("Computer");
        System.out.println("Updated name: " + product.getName());
        product.setPrice(1200.00);
        System.out.println("Updated price: " + product.getPrice());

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
