package application;

import entities.Product;

import java.util.Scanner;

public class Program {
    void main(){
        Scanner sc = new Scanner(System.in);

        IO.println(" - PROJECT - ");
        IO.println("Enter product data:");
        IO.print("Name: ");
        String name = sc.next();
        IO.print("Price: ");
        double price = sc.nextDouble();
        IO.print("Quantity in stock: ");
        int quantity = sc.nextInt();
        Product p = new Product(name, price, quantity);
        IO.println();

        IO.println(p.toString());
        IO.println();

        IO.print("Enter the number of products to be added in stock: ");
        int x = sc.nextInt();
        p.add(x);
        IO.println(p.toString());
        IO.println();

        IO.print("Enter the number of products to be removed in stock: ");
        x = sc.nextInt();
        p.remove(x);
        IO.println(p.toString());

    }
}
