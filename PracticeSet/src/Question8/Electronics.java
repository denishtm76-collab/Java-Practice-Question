package Question8;

class Electronics implements Discountable {
    private final String name;
    private double price;

    public Electronics(String name, double price) {
        this.name = name;
        this.price = price;
    }

    // Implementing the abstract method from the interface
    @Override
    public void applyDiscount(double percentage) {
        double discountAmount = this.price * (percentage / 100.0);
        this.price -= discountAmount;
        System.out.printf("%s: Applied %.0f%% discount. New price: $%.2f%n", name, percentage, price);
    }

    public double getPrice() {
        return price;
    }
}