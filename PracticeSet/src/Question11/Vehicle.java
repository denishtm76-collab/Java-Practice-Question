package Question11;

import java.util.ArrayList;

// Parent Base Class
class Vehicle {
    private final String plateNumber;

    public Vehicle(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    /**
     * Base rental fee calculation.
     * Can be overridden by subclasses to provide specific pricing models.
     */
    public double calculateRentalFee(int days) {
        return 20.0 * days; // Default baseline rate
    }
}
