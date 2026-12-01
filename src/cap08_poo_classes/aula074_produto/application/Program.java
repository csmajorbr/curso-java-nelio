package cap08_poo_classes.aula074_produto.application;

import cap08_poo_classes.aula074_produto.entities.Product;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Product product = new Product();

        System.out.println("Enter product data:");

        System.out.print("Name: ");
        product.name = sc.nextLine();

        System.out.print("Price: ");
        product.price = sc.nextDouble();

        System.out.print("Quantity in stock: ");
        product.quantity = sc.nextInt();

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
