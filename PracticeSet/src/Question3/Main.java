package Question3;

public class Main {
    public static void main(String[] args) {
        VotingRegistrar registrar = new VotingRegistrar();

        // Test Case 1: An eligible applicant
        System.out.println("--- Processing Applicant 1 ---");
        try {
            registrar.checkEligibility(20);
        } catch (InvalidAgeException e) {
            System.out.println("Error caught: " + e.getMessage());
        }

        // Test Case 2: An ineligible applicant (This will trigger the catch block)
        System.out.println("\n--- Processing Applicant 2 ---");
        try {
            registrar.checkEligibility(16);
        } catch (InvalidAgeException e) {
            // Handle the custom exception gracefully
            System.err.println("Exception Handled: " + e.getMessage());
        }
    }
}