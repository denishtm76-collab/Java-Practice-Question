package Question11;

class Bus extends Vehicle {
    private final int passengerCapacity;

    public Bus(String plateNumber, int passengerCapacity) {
        super(plateNumber);
        this.passengerCapacity = passengerCapacity;
    }

    // Overriding the parent calculation rule to factor in the size/capacity of the bus
    @Override
    public double calculateRentalFee(int days) {
        // High base operating cost plus a premium per passenger seat
        return (50.0 * days) + (5.0 * passengerCapacity);
    }
}
