package Question8;

public class Main {
    public static void main(String[] args) {
        // Create an inventory array using the Interface as the reference type
        Discountable[] inventory = {
                new Electronics("Laptop", 1200.00),
                new Electronics("Smartphone", 800.00),
                new Electronics("Wireless Headphones", 150.00)
        };

        System.out.println("=== Processing Weekly Inventory Markdowns ===");

        // Loop through the inventory and apply a 10% discount to everything
        for (Discountable item : inventory) {
            item.applyDiscount(10.0);
        }
    }
}
