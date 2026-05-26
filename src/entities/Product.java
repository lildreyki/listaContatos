package entities;

public class Product {
    private String name;
    private double price;
    private int quantity;

    public Product(){}

    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public double total() {
        return quantity * price;
    }

    public void add(int x) {
        quantity += x;
    }

    public void remove(int x) {
        quantity -= x;
    }

    @Override
    public String toString() {
        return "Product data: " +
                name +
                ", $ " +
                String.format("%.2f", price) +
                ", " + quantity +
                " units, Total: $ " +
                String.format("%.2f", total());
    }
}
