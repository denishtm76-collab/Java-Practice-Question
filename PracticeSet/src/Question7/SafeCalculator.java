package Question7;

import java.util.InputMismatchException;
import java.util.Scanner;


class SafeCalculator {
    public void runDivisionTool() {
        // Using Try-with-resources ensures the Scanner closes automatically
        try (Scanner scanner = new Scanner(System.in)) {

            System.out.print("Enter the numerator (integer): ");
            int a = scanner.nextInt(); // Potential InputMismatchException

            System.out.print("Enter the denominator (integer): ");
            int b = scanner.nextInt(); // Potential InputMismatchException

            int result = a / b;        // Potential ArithmeticException

            System.out.println("Result: " + a + " / " + b + " = " + result);

        } catch (ArithmeticException e) {
            // Caught when the denominator 'b' is 0
            System.err.println("Math Error: Cannot divide an integer by zero.");

        } catch (InputMismatchException e) {
            // Caught when the user types something other than a whole number (e.g., "hello" or "5.5")
            System.err.println("Input Error: You must enter valid, whole integers.");

        } catch (Exception e) {
            // Catch-all block for any other unexpected runtime exceptions
            System.err.println("Unexpected Error: " + e.getMessage());
        }
    }
}
