package Question11;

class Bike extends Vehicle {

    public Bike(String plateNumber) {
        super(plateNumber);
    }

    // Overriding the parent calculation rule for a budget-friendly flat rate
    @Override
    public double calculateRentalFee(int days) {
        return 10.0 * days;
    }
}
