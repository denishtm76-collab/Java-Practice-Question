package Question11;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Create an ArrayList capable of holding ANY kind of Vehicle
        ArrayList<Vehicle> fleet = new ArrayList<>();

        // Add different types of subclasses to the same list
        fleet.add(new Bike("BIKE-001"));
        fleet.add(new Bus("BUS-777", 40));
        fleet.add(new Bike("BIKE-002"));

        int rentalDays = 3;
        System.out.println("=== Generating Rental Estimates (" + rentalDays + " Days) ===");

        // Iterate through the heterogeneous list using a For-Each loop
        for (Vehicle v : fleet) {
            // Polymorphism guarantees Java calls the right calculation method at runtime
            double fee = v.calculateRentalFee(rentalDays);

            // Using getClass().getSimpleName() dynamically reads "Bike" or "Bus"
            System.out.printf("Type: %-5s | Plate: %-8s | Estimated Total: $%.2f%n",
                    v.getClass().getSimpleName(), v.getPlateNumber(), fee);
        }
    }
}
